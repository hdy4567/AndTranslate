package com.viitor.ui.tab2_script

import android.graphics.Color
import android.graphics.Typeface
import android.util.Log
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.TextView
import androidx.lifecycle.LifecycleOwner
import androidx.lifecycle.lifecycleScope
import androidx.recyclerview.widget.DiffUtil
import androidx.recyclerview.widget.RecyclerView
import com.viitor.R
import com.viitor.data.local.VocabularyEntity
import com.viitor.pipeline.core.GlobalSubtitleRelay
import com.viitor.pipeline.core.JapanesePronunciationAgent
import com.viitor.pipeline.core.MorphemeAgent
import com.viitor.pipeline.core.SubtitleData
import com.viitor.ui.tab1_browser.domain.GoogleTranslationAgent
import com.viitor.util.DictActionUtil
import kotlinx.coroutines.launch

class ScriptAdapter(
    private val onLineClicked: (Long) -> Unit,
    private val onLineLongClicked: ((SubtitleData) -> Unit)? = null,
    private val onWarpToVocabContext: ((String?, Long) -> Unit)? = null
) : RecyclerView.Adapter<ScriptAdapter.ScriptViewHolder>() {

    var currentVideoId: String? = null
    private var items = listOf<SubtitleData>()
    private val translationAgent = GoogleTranslationAgent()
    private val inFlightTranslations = mutableSetOf<String>()

    private var savedVocabList = listOf<VocabularyEntity>()
    private var savedVocabWords = setOf<String>()

    fun getItems(): List<SubtitleData> = items

    private var currentActiveIndex = -1

    /** [PERF] 전체 재렌더(notifyDataSetChanged) 대신 DiffUtil로 실제 바뀐 줄만 갱신 */
    fun submitList(newList: List<SubtitleData>) {
        if (newList === items) return
        val oldList = items
        val activeAnchor = oldList.getOrNull(currentActiveIndex)?.anchorTimeMs

        val diff = DiffUtil.calculateDiff(object : DiffUtil.Callback() {
            override fun getOldListSize() = oldList.size
            override fun getNewListSize() = newList.size
            override fun areItemsTheSame(o: Int, n: Int) = oldList[o].anchorTimeMs == newList[n].anchorTimeMs
            override fun areContentsTheSame(o: Int, n: Int) = oldList[o] == newList[n]
        }, false)

        items = newList
        currentActiveIndex = if (activeAnchor != null) {
            val idx = GlobalSubtitleRelay.lowerBound(newList, activeAnchor)
            if (idx < newList.size && newList[idx].anchorTimeMs == activeAnchor) idx else -1
        } else -1
        diff.dispatchUpdatesTo(this)
    }

    /** [PERF] 단어장 변경 시: 추가/삭제된 단어가 등장하는 줄만 갱신 */
    fun setSavedWords(list: List<VocabularyEntity>) {
        val newWords = list.map { it.word.trim().lowercase() }.filter { it.isNotBlank() }.toHashSet()
        val changed = (newWords - savedVocabWords) + (savedVocabWords - newWords)
        savedVocabList = list
        savedVocabWords = newWords
        if (changed.isEmpty()) return
        items.forEachIndexed { i, line ->
            val text = line.origin1layer.lowercase()
            if (changed.any { text.contains(it) }) notifyItemChanged(i)
        }
    }

    /** [PERF] A-B 루프 변경 시: 이전/새 루프 구간에 걸친 줄만 갱신 */
    fun notifyLoopRangeChanged(old: GlobalSubtitleRelay.LoopConfig, new: GlobalSubtitleRelay.LoopConfig) {
        fun range(c: GlobalSubtitleRelay.LoopConfig) {
            if (!c.enabled || items.isEmpty()) return
            val from = GlobalSubtitleRelay.lowerBound(items, c.startMs)
            val to = GlobalSubtitleRelay.lowerBound(items, c.endMs + 1)
            if (to > from) notifyItemRangeChanged(from, to - from)
        }
        range(old)
        range(new)
    }

    fun updateSyncTime(timeMs: Long, layoutManager: androidx.recyclerview.widget.LinearLayoutManager? = null) {
        if (items.isEmpty()) return

        // [PERF] 이진 탐색: anchorTimeMs <= timeMs 인 마지막 줄 (기존 선형 스캔과 동일 결과)
        val newIndex = GlobalSubtitleRelay.lowerBound(items, timeMs + 1) - 1

        if (newIndex != -1 && newIndex != currentActiveIndex) {
            val oldIndex = currentActiveIndex
            currentActiveIndex = newIndex

            if (oldIndex != -1) notifyItemChanged(oldIndex)
            notifyItemChanged(currentActiveIndex)

            if (GlobalSubtitleRelay.isScriptAutoScrollEnabled) {
                layoutManager?.scrollToPositionWithOffset(currentActiveIndex, 200)
            }
        }
    }

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): ScriptViewHolder {
        val view = LayoutInflater.from(parent.context).inflate(R.layout.item_script_line, parent, false)
        return ScriptViewHolder(view)
    }

    override fun onBindViewHolder(holder: ScriptViewHolder, position: Int) {
        val line = items[position]
        val isCurrentLine = (position == currentActiveIndex)
        holder.bind(line, isCurrentLine)
    }

    override fun getItemCount(): Int = items.size

    inner class ScriptViewHolder(view: View) : RecyclerView.ViewHolder(view) {
        private val flexJp: com.google.android.flexbox.FlexboxLayout = view.findViewById(R.id.flex_item_jp)
        private val tvKo: TextView = view.findViewById(R.id.tv_item_ko)
        private val tvPron: TextView = view.findViewById(R.id.tv_item_pronunciation)
        private val tvTime: TextView = view.findViewById(R.id.tv_item_time)

        private fun formatTime(ms: Long): String {
            val totalSec = ms / 1000
            val min = totalSec / 60
            val sec = totalSec % 60
            return String.format("%02d:%02d", min, sec)
        }

        fun bind(line: SubtitleData, isCurrent: Boolean) {
            flexJp.removeAllViews()
            val tokens = MorphemeAgent.tokenize(line.origin1layer)
            
            tokens.forEach { token ->
                // [PERF] 저장 단어 전체 순회(any/contains) 대신 Set O(1) 조회
                val isSavedVocab = GlobalSubtitleRelay.isVocabHighlightEnabled &&
                        savedVocabWords.contains(token.trim().lowercase())

                val chip = TextView(itemView.context).apply {
                    text = token
                    textSize = 16f
                    setPadding(12, 6, 12, 6)
                    
                    if (isSavedVocab) {
                        // [VOCAB-HIGHLIGHT] 내가 저장한 단어는 형광 하이라이트 (노랑 배경 + 블랙 텍스트 볼드)
                        setBackgroundColor(Color.parseColor("#FFE57F"))
                        setTextColor(Color.parseColor("#1B1B1B"))
                        typeface = Typeface.DEFAULT_BOLD
                    } else {
                        setBackgroundColor(Color.TRANSPARENT)
                        setTextColor(if (isCurrent) Color.parseColor("#FF4081") else Color.WHITE)
                        typeface = Typeface.DEFAULT
                    }
                    
                    // [INTERACTION-GATEWAY] 단어 클릭 시 프리미엄 팝업 노출 (저장 당시 문맥 포함)
                    setOnClickListener { 
                        showWordActionDialog(token, line.origin1layer, line.tras2layer, line.anchorTimeMs)
                    }
                }
                flexJp.addView(chip)
            }
            
            tvTime.text = formatTime(line.anchorTimeMs)
            
            // [OPTIMIZATION] 이미 번역/발음 정보가 있다면 즉시 표시
            if (line.tras2layer != null) {
                tvKo.text = line.tras2layer
                tvKo.setTextColor(GlobalSubtitleRelay.currentTras2LayerColor)
            } else {
                val originKey = line.origin1layer
                if (!inFlightTranslations.contains(originKey)) {
                    inFlightTranslations.add(originKey)
                    tvKo.text = "번역 불러오는 중..."
                    (itemView.context as? LifecycleOwner)?.lifecycleScope?.launch {
                        try {
                            val res = translationAgent.fetchFullTranslation(originKey)
                            if (res.first.isNotBlank()) {
                                tvKo.text = res.first
                                line.tras2layer = res.first
                                val hangulPron = if (res.second.isNotBlank()) {
                                    JapanesePronunciationAgent.convertRomajiToHangul(res.second)
                                } else ""
                                line.pron3layer = hangulPron
                                if (hangulPron.isNotBlank()) {
                                    tvPron.visibility = View.VISIBLE
                                    tvPron.text = hangulPron
                                }
                            } else {
                                tvKo.text = ""
                            }
                        } catch (e: Exception) {
                            tvKo.text = ""
                        } finally {
                            inFlightTranslations.remove(originKey)
                        }
                    }
                }
            }

            // 3번째 줄: 발음 표시 (한국식 발음)
            val pronText = line.pron3layer.orEmpty()
            if (pronText.isNotBlank()) {
                tvPron.visibility = View.VISIBLE
                tvPron.text = pronText
            } else {
                tvPron.visibility = View.GONE
            }

            val loop = GlobalSubtitleRelay.loopConfig.value
            val isInLoop = loop.enabled && line.anchorTimeMs >= loop.startMs && line.anchorTimeMs <= loop.endMs

            if (isCurrent) {
                itemView.setBackgroundColor(Color.parseColor("#33FF4081"))
            } else if (isInLoop) {
                itemView.setBackgroundColor(Color.parseColor("#2664B5F6"))
            } else {
                itemView.setBackgroundColor(Color.TRANSPARENT)
            }

            itemView.setOnClickListener {
                onLineClicked(line.anchorTimeMs)
            }

            itemView.setOnLongClickListener {
                onLineLongClicked?.invoke(line)
                true
            }
        }

        /** [PREMIUM-ACTION] 단어별 사전/저장/문맥 복원 팝업 UI */
        private fun showWordActionDialog(token: String, origin1layer: String, tras2layer: String?, anchorTimeMs: Long) {
            val ctx = itemView.context
            val builder = androidx.appcompat.app.AlertDialog.Builder(ctx, com.google.android.material.R.style.Theme_Material3_Dark_Dialog_Alert)
            
            val trimmed = token.trim()
            val matchedEntity = savedVocabList.find { 
                it.word.equals(trimmed, ignoreCase = true) || trimmed.contains(it.word, ignoreCase = true) 
            }

            if (matchedEntity != null) {
                builder.setTitle("★ [보관된 단어] $token")
                builder.setMessage(
                    "현재 번역: ${tras2layer ?: "번역 없음"}\n\n" +
                    "📌 [단어장 저장 당시 문맥]\n${matchedEntity.origin1layer ?: "저장된 문맥이 없습니다."}\n\n" +
                    "📌 [단어장 저장 당시 번역]\n${matchedEntity.tras2layer ?: "해석 없음"}"
                )
                if (matchedEntity.anchorTimeMs > 0L) {
                    builder.setNeutralButton("저장 문맥으로 이동 (${formatTime(matchedEntity.anchorTimeMs)})") { _, _ ->
                        onWarpToVocabContext?.invoke(matchedEntity.videoId, matchedEntity.anchorTimeMs)
                    }
                } else {
                    builder.setNeutralButton("닫기", null)
                }
            } else {
                builder.setTitle(token)
                builder.setMessage("문맥: ${tras2layer ?: "번역 없음"}\n\n이 단어를 단어장에 보관하시겠습니까?")
                builder.setNeutralButton("닫기", null)
            }
            
            builder.setPositiveButton("네이버 사전") { _, _ ->
                DictActionUtil.openNaverDict(ctx, token)
            }
            builder.setNegativeButton(if (matchedEntity != null) "단어장 갱신" else "단어장에 저장") { _, _ ->
                DictActionUtil.saveToVault(
                    ctx, 
                    token, 
                    tras2layer,
                    origin1layer, 
                    anchorTimeMs,
                    "Tab2_Script",
                    currentVideoId
                )
                android.widget.Toast.makeText(ctx, "단어장에 저장되었습니다.", android.widget.Toast.LENGTH_SHORT).show()
            }
            
            val dialog = builder.create()
            dialog.show()
            
            dialog.getButton(androidx.appcompat.app.AlertDialog.BUTTON_POSITIVE).setTextColor(Color.parseColor("#64B5F6"))
            dialog.getButton(androidx.appcompat.app.AlertDialog.BUTTON_NEGATIVE).setTextColor(Color.parseColor("#FF4081"))
            dialog.getButton(androidx.appcompat.app.AlertDialog.BUTTON_NEUTRAL).setTextColor(Color.parseColor("#FFD54F"))
        }
    }
}
