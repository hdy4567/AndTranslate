package com.viitor.pipeline.core

import android.util.Log

/**
 * [GlobalSubtitleRelay] (Data Bridge Singleton)
 * 
 * "Adhesive Bonding": Connects Browser/ViewModel data to the Foreground Overlay Service.
 */
object GlobalSubtitleRelay {
    private const val TAG = "GlobalSubtitleRelay"
    
    // Callback for SubtitleCaptureService
    var onNewData: ((SubtitleData) -> Unit)? = null
    var onRepairRequested: (() -> Unit)? = null
    var onTogglePlayback: (() -> Unit)? = null // ⏯ [PLAY-PAUSE] 외부 제어 콜백
    
    // [ID-REGISTRY] 문맥 버퍼용 ID(시간) 기반 레지스트리 (무한 생성 방지 및 자동 정리)
    private val bufferRegistry = LinkedHashMap<Long, SubtitleData>()
    private const val MAX_BUFFER_SIZE = 10 

    /** [PRON3LAYER-STATE] T 버튼의 활성화 상태 동기화 */
    var isPron3LayerEnabled: Boolean = true

    /** [AUTO-SCROLL-STATE] 2탭 스크롤 동기화 추적 토글 (스크롤 끌려감 방지) */
    var isScriptAutoScrollEnabled: Boolean = true

    /** [VOCAB-HIGHLIGHT-STATE] 내 단어 하이라이트 활성화 여부 */
    var isVocabHighlightEnabled: Boolean = true

    /** [VOCAB-HIGHLIGHT-STATE] 저장된 단어 목록 및 실시간 하이라이트 동기화 */
    var savedVocabWords: Set<String> = emptySet()
    var savedVocabList: List<com.viitor.data.local.VocabularyEntity> = emptyList()
    var onVocabUpdated: (() -> Unit)? = null

    fun updateSavedVocab(list: List<com.viitor.data.local.VocabularyEntity>) {
        savedVocabList = list
        // [PERF] 소문자 정규화 Set: 토큰 단위 O(1) 조회용
        savedVocabWords = list.map { it.word.trim().lowercase() }.filter { it.isNotBlank() }.toHashSet()
        onVocabUpdated?.invoke()
    }

    /** [SHADOWING-AB-LOOP] 구간 반복 및 섀도잉 일시정지 설정 */
    data class LoopConfig(
        val enabled: Boolean = false,
        val startMs: Long = 0L,
        val endMs: Long = 0L,
        val shadowPauseEnabled: Boolean = false,
        val shadowPauseMs: Long = 1500L
    )

    private val _loopConfig = kotlinx.coroutines.flow.MutableStateFlow(LoopConfig())
    val loopConfig: kotlinx.coroutines.flow.StateFlow<LoopConfig> = _loopConfig

    fun setAbLoop(startMs: Long, endMs: Long, shadowPause: Boolean = _loopConfig.value.shadowPauseEnabled) {
        val safeStart = minOf(startMs, endMs).coerceAtLeast(0L)
        val safeEnd = maxOf(startMs, endMs).coerceAtLeast(safeStart + 1000L)
        _loopConfig.value = _loopConfig.value.copy(
            enabled = true,
            startMs = safeStart,
            endMs = safeEnd,
            shadowPauseEnabled = shadowPause
        )
        Log.i(TAG, "[AB-LOOP] Enabled: $safeStart ms -> $safeEnd ms (shadowPause=$shadowPause)")
    }

    fun toggleShadowPause() {
        val cur = _loopConfig.value
        _loopConfig.value = cur.copy(shadowPauseEnabled = !cur.shadowPauseEnabled)
    }

    fun clearAbLoop() {
        _loopConfig.value = LoopConfig(shadowPauseEnabled = _loopConfig.value.shadowPauseEnabled)
        Log.i(TAG, "[AB-LOOP] Cleared.")
    }

    /** [TRANSLATION-MODE] 지원 번역 모드: 일본어 -> 한국어, 영어 -> 한국어 */
    enum class TranslationMode(
        val sourceLang: String,
        val targetLang: String,
        val code: String,
        val title: String,
        val shortLabel: String
    ) {
        JA_TO_KO("ja", "ko", "JA_KO", "🇯🇵 일본어 ➔ 🇰🇷 한국어", "JA ➔ KO"),
        EN_TO_KO("en", "ko", "EN_KO", "🇺🇸 영어 ➔ 🇰🇷 한국어", "EN ➔ KO");

        companion object {
            fun fromCode(code: String): TranslationMode {
                return values().find { it.code == code } ?: JA_TO_KO
            }
        }
    }

    var translationMode: TranslationMode = TranslationMode.JA_TO_KO
        set(value) {
            field = value
            sourceLanguage = value.sourceLang
            targetLanguage = value.targetLang
            onLanguageChanged?.invoke(value.targetLang)
        }

    var sourceLanguage: String = "ja"
    var targetLanguage: String = "ko"
    var onLanguageChanged: ((String) -> Unit)? = null

    private val JP_REGEX = Regex("[\u3040-\u309F\u30A0-\u30FF\u4E00-\u9FFF]")
    private val EN_REGEX = Regex("[a-zA-Z]")

    fun isValidSourceText(text: String): Boolean {
        if (text.isBlank()) return false
        return when (sourceLanguage) {
            "ja" -> JP_REGEX.containsMatchIn(text) || text.any { it.isLetter() }
            "en" -> EN_REGEX.containsMatchIn(text)
            else -> text.any { it.isLetter() }
        }
    }

    /** [TRANSCRIPT-REGISTRY-SSOT] 하이재킹한 대본 전체 보관소 (Reactive Stream) */
    private var _transcriptRegistry = kotlinx.coroutines.flow.MutableStateFlow<List<SubtitleData>>(emptyList())
    val transcriptFlow: kotlinx.coroutines.flow.StateFlow<List<SubtitleData>> = _transcriptRegistry

    private val transcriptRegistry: List<SubtitleData> get() = _transcriptRegistry.value

    private val WHITESPACE_REGEX = Regex("\\s+")
    private val NON_WORD_REGEX = Regex("[^\\p{L}\\p{N}]")

    /** [PERF] 자막 조각(롤링 자막)은 시간상 인접해서만 발생하므로, 직전 N개 문장과만 비교 */
    private const val DEDUPE_WINDOW = 6

    /** [PERF] anchorTimeMs 기준 정렬된 리스트에서 anchorTimeMs >= timeMs 인 첫 인덱스 (이진 탐색) */
    fun lowerBound(list: List<SubtitleData>, timeMs: Long): Int {
        var lo = 0
        var hi = list.size
        while (lo < hi) {
            val mid = (lo + hi) ushr 1
            if (list[mid].anchorTimeMs < timeMs) lo = mid + 1 else hi = mid
        }
        return lo
    }

    /** [V5-PATCH-LOGIC] 전체 대본을 레지스트리에 일괄 업데이트 (Windowed Dedupe, O(n)) */
    @Synchronized
    fun updateTranscript(newList: List<SubtitleData>) {
        val deduped = ArrayList<SubtitleData>(newList.size)
        val sortedInput = newList.sortedBy { it.anchorTimeMs }

        for (item in sortedInput) {
            val text = item.origin1layer.trim().replace(WHITESPACE_REGEX, " ")
            if (text.isEmpty()) continue

            var isRedundant = false
            var i = deduped.size - 1
            val stop = (deduped.size - DEDUPE_WINDOW).coerceAtLeast(0)
            while (i >= stop) {
                val existingNorm = deduped[i].origin1layer // 이미 정규화되어 저장됨
                if (text.contains(existingNorm) || existingNorm.contains(text)) {
                    if (text.length > existingNorm.length) {
                        deduped.removeAt(i) // 기존 조각 제거
                    } else {
                        isRedundant = true // 더 긴 게 이미 있음
                        break
                    }
                }
                i--
            }
            if (!isRedundant) {
                deduped.add(item.copy(origin1layer = text))
            }
        }
        _transcriptRegistry.value = deduped
        Log.i(TAG, "[REGISTRY-SSOT] Global Atomic Clean completed: ${deduped.size} lines.")
    }

    /** [V5-PROACTIVE-SYNC] 번역이 완료된 데이터를 레지스트리에 통합 및 전파 */
    fun upsertTranscriptFull(data: SubtitleData) = upsertTranscriptFullBatch(listOf(data))

    /** [PERF] 번역 배치 결과를 한 번에 반영 (줄마다 전체 리스트 복사/정렬/방출하던 것을 배치당 1회로) */
    @Synchronized
    fun upsertTranscriptFullBatch(batch: List<SubtitleData>) {
        if (batch.isEmpty()) return
        val currentList = ArrayList(transcriptRegistry)
        for (data in batch) {
            val idx = lowerBound(currentList, data.anchorTimeMs)
            if (idx < currentList.size && currentList[idx].anchorTimeMs == data.anchorTimeMs) {
                currentList[idx] = data
            } else {
                currentList.add(idx, data)
            }
        }
        _transcriptRegistry.value = currentList
    }

    /** [V5-PATCH-LOGIC] 실시간 추출 원문을 레지스트리에 병합 (Global Atomic Dedupe) */
    @Synchronized
    fun upsertTranscriptWithDedupe(data: SubtitleData) {
        val rawInput = data.origin1layer.trim()
        if (rawInput.isEmpty()) return
        val newText = rawInput.replace(WHITESPACE_REGEX, " ")

        // [V5-GLOBAL-ATOMIC-DEDUPE] 병합 조건이 "시간 차이 500ms 이내"이므로 그 구간만 이진 탐색으로 검사
        val currentList = ArrayList(transcriptRegistry)
        var i = lowerBound(currentList, data.anchorTimeMs - 499)
        while (i < currentList.size && currentList[i].anchorTimeMs < data.anchorTimeMs + 500) {
            val existing = currentList[i]
            val existingNorm = existing.origin1layer.trim().replace(WHITESPACE_REGEX, " ")
            if (newText.contains(existingNorm) || existingNorm.contains(newText)) {
                if (newText.length >= existing.origin1layer.length) {
                    currentList.removeAt(i)
                    continue
                } else {
                    return
                }
            }
            i++
        }

        val insertAt = lowerBound(currentList, data.anchorTimeMs)
        currentList.add(insertAt, data.copy(origin1layer = newText))
        _transcriptRegistry.value = currentList
    }

    /** [V5-BATCH-SOURCE] 미번역 구간 문장을 추출 */
    fun getUntranslatedSegment(currentTimeMs: Long, targetSentenceParity: Int): List<SubtitleData> {
        val safeSegmentCount = targetSentenceParity * 3
        val reg = transcriptRegistry
        val result = ArrayList<SubtitleData>(safeSegmentCount)
        var i = lowerBound(reg, currentTimeMs)
        while (i < reg.size && result.size < safeSegmentCount) {
            if (reg[i].tras2layer.isNullOrBlank()) result.add(reg[i])
            i++
        }
        return result
    }

    /** [GLOBAL-FLUSH] 전체 시스템 자막 상태 초기화 (영상 변경 시 필수) */
    @Synchronized
    fun flush() {
        bufferRegistry.clear()
        _transcriptRegistry.value = emptyList()
        clearAbLoop()
        onNewData?.invoke(SubtitleData.empty())
        Log.i(TAG, "[FLUSH-SSOT] Global Subtitle State Reset.")
    }

    /** 시간대(ms)를 기준으로 대본에서 가장 근접한 문장을 찾아냄 */
    fun findTranscriptMatch(timeMs: Long): SubtitleData? {
        // [V5-MATCH-STABILIZER] 1000ms로 윈도우를 확장하여 싱크 유실 방지
        // [PERF] 정렬된 레지스트리에서 이진 탐색 (기존 find와 동일하게 윈도우 내 가장 이른 문장 반환)
        val reg = transcriptRegistry
        val idx = lowerBound(reg, timeMs - 999)
        return if (idx < reg.size && reg[idx].anchorTimeMs < timeMs + 1000) reg[idx] else null
    }

    /** 텍스트 내용이 완전히 일치하는 대본을 찾아냄 */
    fun findTranscriptMatchByText(text: String): SubtitleData {
        if (transcriptRegistry.isEmpty()) return SubtitleData.empty()
        return transcriptRegistry.find { it.origin1layer.trim() == text.trim() } ?: SubtitleData.empty()
    }

    /** [LOOK-AHEAD] 특정 시간 이후의 미래 문장들을 가져옴 (번역 문맥용) */
    fun findFutureTranscripts(startTimeMs: Long, count: Int): List<String> {
        val reg = transcriptRegistry
        val from = lowerBound(reg, startTimeMs + 1)
        return reg.subList(from, minOf(reg.size, from + count)).map { it.origin1layer }
    }

    /** [HISTORY-LOOKUP] 특정 시간 이전의 과거 문장들을 가져옴 (번역 문맥용) */
    fun findPastOriginals(currentTimeMs: Long, count: Int): List<String> {
        return findPastSubtitleData(currentTimeMs, count).map { it.origin1layer }
    }

    /** [LIVE-CONTEXT-ENGINE] 대본 레지스트리 또는 실시간 버퍼에서 유동적으로 과거 데이터 추출 */
    private fun findPastSubtitleData(currentTimeMs: Long, count: Int): List<SubtitleData> {
        // 1순위: 대본 레지스트리 (수동 자막이 있을 때 우선권)
        val reg = transcriptRegistry
        val end = lowerBound(reg, currentTimeMs)
        if (end > 0) return reg.subList((end - count).coerceAtLeast(0), end).toList()
        
        // 2순위: 실시간 버퍼 (라이브 추출 시 사용)
        return bufferRegistry.values
            .filter { it.anchorTimeMs < currentTimeMs }
            .sortedBy { it.anchorTimeMs }
            .takeLast(count)
    }

    /** [COLOR-SYNC] 2번 레이어(tras2layer) 색상 전역 동기화 */
    var onColorChanged: ((Int) -> Unit)? = null
    var currentTras2LayerColor: Int = android.graphics.Color.WHITE
        set(value) {
            field = value
            onColorChanged?.invoke(value)
        }

    /** [V5-EMISSION-ENGINE] 통합 사출 통제소 (파일 통합 버전) */
    object Emitter {
        private val _overlayState = kotlinx.coroutines.flow.MutableStateFlow(com.viitor.ui.tab1_browser.domain.OverlayModel.empty())
        val overlayState: kotlinx.coroutines.flow.StateFlow<com.viitor.ui.tab1_browser.domain.OverlayModel> = _overlayState

        private var lastRelayedText: String = ""
        private var lastRelayedTimeMs: Long = -1L

        /** [CORE-EMISSION-GATE] 모든 상태 변화를 감지하여 최종 결과물을 사격함 */
        fun emit(timeMs: Long, registry: List<SubtitleData>) {
            val matchL1 = findTranscriptMatch(timeMs)
            
            if (matchL1 == null) {
                // [V5-DIAG] 매칭 실패 시 5초 이상 공백이면 화면 클리어 (VOD 점프 대응)
                if (Math.abs(timeMs - lastRelayedTimeMs) > 5000) {
                    _overlayState.value = com.viitor.ui.tab1_browser.domain.OverlayModel.empty()
                }
                return
            }
            
            // [V5-PRELOAD] 2~3번째 레이어는 400ms 빠르게 나타나도록 시간 오프셋 적용
            val matchL2L3 = findTranscriptMatch(timeMs + 400) ?: matchL1
            
            // 1. 조립 (1+2, 1+6 파리티 집합)
            val combinedData = assembleContextVOD(matchL1, matchL2L3, registry)

            // 2. 가드 (시각적 변화가 없으면 사출 차단)
            val currentL2Text = combinedData.tras2layer.orEmpty()
            if (currentL2Text == lastRelayedText && Math.abs(combinedData.anchorTimeMs - lastRelayedTimeMs) < 1200) {
                return
            }

            // 3. 상태 갱신 및 사출
            lastRelayedText = currentL2Text
            lastRelayedTimeMs = combinedData.anchorTimeMs

            Log.i("GlobalSubtitleRelay", "[EMISSION-GATE] Target Pulse: $timeMs, Match: ${matchL1.anchorTimeMs}, L2: ${currentL2Text.take(20)}...")

            // [V5-RECONNECT-UI] 오버레이 서비스로 콜백 전송 (UI 갱신 트리거)
            onNewData?.invoke(combinedData)

            _overlayState.value = com.viitor.ui.tab1_browser.domain.OverlayModel(
                payload = com.viitor.ui.tab1_browser.domain.SubtitlePayload(combinedData.anchorTimeMs, combinedData.origin1layer),
                tras2layer = combinedData.tras2layer ?: "",
                pron3layer = combinedData.pron3layer ?: ""
            )
        }

        private fun assembleContextVOD(dataL1: SubtitleData, dataL2L3: SubtitleData, registry: List<SubtitleData>): SubtitleData {
            // [PERF] 전체 filter 복사 대신 이진 탐색 + subList 뷰 (getUniqueFuture는 앞쪽 몇 개만 소비)
            val futureRegistryL1 = registry.subList(lowerBound(registry, dataL1.anchorTimeMs + 1), registry.size)
            val futureRegistryL2L3 = registry.subList(lowerBound(registry, dataL2L3.anchorTimeMs + 1), registry.size)

            fun getUniqueFuture(count: Int, startData: SubtitleData, futureReg: List<SubtitleData>, layerSelector: (SubtitleData) -> String?): List<String> {
                val uniqueList = mutableListOf<String>()
                val uniqueNorms = mutableSetOf<String>()
                val currentText = layerSelector(startData).orEmpty()
                val currentNorm = currentText.replace(NON_WORD_REGEX, "").trim()
                if (currentNorm.isNotBlank()) uniqueNorms.add(currentNorm)

                for (entry in futureReg) {
                    val rawText = layerSelector(entry).orEmpty()
                    // [V5-SENTENCE-INTEGRITY] 불필요한 분절 없이 문장 흐름 보존
                    val segments = rawText.split("\n").filter { it.isNotBlank() }
                    for (s in segments) {
                        val norm = s.replace(NON_WORD_REGEX, "").trim()
                        if (norm.isNotBlank() && !uniqueNorms.contains(norm)) {
                            uniqueList.add(s.trim())
                            uniqueNorms.add(norm)
                            if (uniqueList.size >= count) return uniqueList
                        }
                    }
                }
                return uniqueList
            }

            // [L1-Parity] 원문 문맥 보존
            val currentL1 = dataL1.origin1layer.split("\n").filter { it.isNotBlank() }
            val nextL1 = getUniqueFuture(2, dataL1, futureRegistryL1) { it.origin1layer }
            val finalL1 = (currentL1 + nextL1).joinToString("\n")

            // [L2-Parity] 번역 문맥 보존 (문장 단위, 최대 4줄 제한)
            val currentL2 = (dataL2L3.tras2layer ?: "").split("\n").filter { it.isNotBlank() }
            val nextL2 = getUniqueFuture(3, dataL2L3, futureRegistryL2L3) { it.tras2layer ?: "" }
            val finalL2 = if (currentL2.isEmpty() && nextL2.isEmpty()) {
                if (dataL1.origin1layer.isNotBlank()) "[번역 대기 중...]" else ""
            } else {
                (currentL2 + nextL2).take(4).joinToString("\n")
            }

            // [L3-Parity] 발음 문맥 보존 (현재 발음 + 0.4초 먼저 노출되는 미래 발음, 최대 2줄 제한)
            val currentL3 = (dataL2L3.pron3layer ?: "").trim()
            val nextL3 = getUniqueFuture(1, dataL2L3, futureRegistryL2L3) { it.pron3layer ?: "" }
            val finalL3 = (listOf(currentL3).filter { it.isNotBlank() } + nextL3).joinToString(" ")

            return dataL1.copy(
                origin1layer = finalL1,
                tras2layer = finalL2,
                pron3layer = finalL3
            )
        }

        fun clear() {
            _overlayState.value = com.viitor.ui.tab1_browser.domain.OverlayModel.empty()
            lastRelayedText = ""
            lastRelayedTimeMs = -1L
        }
    }

    fun togglePlayback() {
        onTogglePlayback?.invoke()
    }

    fun requestRepair() {
        onRepairRequested?.invoke()
    }
}
