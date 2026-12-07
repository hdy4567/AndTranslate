package com.viitor.hijack;

import androidx.constraintlayout.widget.ConstraintLayout;
import kotlin.Metadata;
import kotlin.text.Regex;

/* compiled from: YoutubeLiveHijackEngine.kt */
@Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\bÆ\u0002\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002R\u0014\u0010\u0003\u001a\u00020\u0004X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0005\u0010\u0006R\u0014\u0010\u0007\u001a\u00020\u0004X\u0096D¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\u0006R\u0014\u0010\t\u001a\u00020\nX\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\f¨\u0006\r"}, d2 = {"Lcom/viitor/hijack/YoutubeLiveHijackEngine;", "Lcom/viitor/hijack/IHijackEngine;", "()V", "injectScript", "", "getInjectScript", "()Ljava/lang/String;", "shutdownScript", "getShutdownScript", "urlPattern", "Lkotlin/text/Regex;", "getUrlPattern", "()Lkotlin/text/Regex;", "android_debug"}, k = 1, mv = {1, 9, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
/* loaded from: classes3.dex */
public final class YoutubeLiveHijackEngine implements IHijackEngine {
    public static final YoutubeLiveHijackEngine INSTANCE = new YoutubeLiveHijackEngine();
    private static final Regex urlPattern = new Regex(".*youtube\\.com/watch.*");
    private static final String shutdownScript = "if(window.LiveRadar) window.LiveRadar.active = false;";
    private static final String injectScript = "(function() {\n    const VER = 'STABLE-V7-DEEP';\n    const TAG = '🔱 [SONAR-V7]';\n    \n    const log = (m) => {\n        if (window.AndTransBridge) window.AndTransBridge.onLog(TAG + ' ' + m);\n    };\n    \n    if (window.andTransV7Active) {\n        log('Status: Sonar-V7 already diving.');\n        return;\n    }\n    window.andTransV7Active = true;\n\n    const DeepSonar = {\n        seen: new Set(),\n        \n        isNoise(t) {\n            if (!t || t.length < 2) return true;\n            // 한글이 포함되어 있으면 노이즈 게이트 무조건 통과 (최우선순위)\n            if (/[\\uAC00-\\uD7AF]/.test(t)) return false; \n            if (/^[0-9:\\s,.]+$/.test(t)) return true;\n            return false;\n        },\n\n        analyze(raw, source) {\n            if (!raw || raw.length < 5) return;\n\n            // 1. JSON-LIKE 캡처\n            const patterns = [\n                /\"text\"\\s*:\\s*\"(.*?)\"/g,\n                /\"captionText\"\\s*:\\s*\"(.*?)\"/g,\n                /\"utf8\"\\s*:\\s*\"(.*?)\"/g,\n                /\"simpleText\"\\s*:\\s*\"(.*?)\"/g\n            ];\n\n            patterns.forEach(p => {\n                let m;\n                while ((m = p.exec(raw)) !== null) {\n                    this.dispatch(m[1], source + '-JSON');\n                }\n            });\n\n            // 2. 바이너리/Protobuf 내 한글 강제 인양 (Deep Dive)\n            // 한글 단어(2자 이상)가 포함된 연속된 문자열 뭉치 추출\n            const koreanChunks = raw.match(/[\\uAC00-\\uD7AF\\s\\w,.!?]{2,100}/g);\n            if (koreanChunks) {\n                koreanChunks.forEach(chunk => {\n                    if ([\\uAC00-\\uD7AF].test(chunk)) {\n                        this.dispatch(chunk, source + '-RAW');\n                    }\n                });\n            }\n        },\n\n        dispatch(txt, src) {\n            if (!txt) return;\n            let clean = txt;\n            try {\n                // 유니코드 이스케이프 복구 (\\uXXXX)\n                clean = txt.replace(/\\\\u([0-9a-fA-F]{4})/g, (m, grp) => String.fromCharCode(parseInt(grp, 16))).trim();\n            } catch(e) {}\n            \n            if (!this.isNoise(clean) && !this.seen.has(clean)) {\n                this.seen.add(clean);\n                log('🌊 [HIT][' + src + '] ' + clean);\n                if (window.AndTransBridge && window.AndTransBridge.onSubtitleCaptured) {\n                    window.AndTransBridge.onSubtitleCaptured(clean);\n                }\n            }\n        },\n\n        hookNetwork() {\n            const self = this;\n            const decoder = new TextDecoder('utf-8');\n\n            // A. FETCH Hook\n            const of = window.fetch;\n            window.fetch = async function(...args) {\n                const res = await of.apply(this, args);\n                const url = args[0]?.toString() || '';\n                \n                if (url.includes('youtubei/v1/') || url.includes('videoplayback')) {\n                    res.clone().arrayBuffer().then(b => {\n                        // 바이너리 데이터를 텍스트로 일단 강제 변환 (utf-8)\n                        self.analyze(decoder.decode(b), 'FETCH');\n                    }).catch(() => {});\n                }\n                return res;\n            };\n\n            // B. XHR Hook\n            const ox = XMLHttpRequest.prototype.open;\n            XMLHttpRequest.prototype.open = function(m, u) {\n                this.addEventListener('load', function() {\n                    if (u.includes('v1/') || u.includes('googlevideo')) {\n                        try {\n                            const r = this.responseText || decoder.decode(this.response);\n                            self.analyze(r, 'XHR');\n                        } catch(e) {}\n                    }\n                });\n                return ox.apply(this, arguments);\n            };\n        }\n    };\n\n    DeepSonar.hookNetwork();\n    log('🚀 SONAR-V7-DEEP IGNITED: Target Korean Live Capture.');\n})();";

    private YoutubeLiveHijackEngine() {
    }

    @Override // com.viitor.hijack.IHijackEngine
    public Regex getUrlPattern() {
        return urlPattern;
    }

    @Override // com.viitor.hijack.IHijackEngine
    public String getShutdownScript() {
        return shutdownScript;
    }

    @Override // com.viitor.hijack.IHijackEngine
    public String getInjectScript() {
        return injectScript;
    }
}
