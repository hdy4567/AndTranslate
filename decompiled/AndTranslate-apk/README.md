# AndTranslate APK 디컴파일 결과

- 원본: Google Drive `Moble/AndTranslate` (APK, 2026-12-06 23:19, 56,013,513 bytes)
- 도구: jadx 1.5.1 (기본 옵션)
- 포함 범위
  - `sources/com/viitor/` — 앱 패키지 Java 디컴파일 코드 (Kotlin → Java 변환본, 라이브러리 제외)
  - `AndroidManifest.xml` — 디코딩된 매니페스트
  - `res/layout/` — `apps/android/src/main/res/layout`에 존재하는 앱 레이아웃만

## 주의
- Kotlin 원본이 아닌 바이트코드 역변환이므로 그대로 빌드되지 않습니다. 원본 Kotlin 코드 복원 시 참고용입니다.
- 코루틴 람다(`$1`, `$2` 클래스) 등 일부 파일에 `JADX WARN` 주석이 있습니다 (47개 파일).
