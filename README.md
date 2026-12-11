# Thomians Score Demo

A small offline Android UI demo built with Kotlin and Jetpack Compose. The buttons change separate local counters; this is not a real cricket scoring engine, does not connect to the website, and does not sync between devices.

## Build an APK in GitHub Actions

1. Upload all project files (including `.github/workflows/android.yml`) to the repository's default branch.
2. Open **Actions → Build Android demo** and select the latest run. If needed, enable Actions or run the workflow manually.
3. When the run succeeds, download **thomians-score-demo-apk** from its Artifacts section. Unzip it to get `app-debug.apk`.
4. Transfer the APK to an Android 7.0+ device and install it. This is a debug build for testing, not a Play Store release.

No secrets or Supabase keys are needed. The workflow uses Gradle 8.9 and JDK 17. Actions minutes and artifact availability depend on GitHub account/repository settings.
