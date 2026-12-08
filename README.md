# SmartOffice Framework Template (2.14.0)

Starter project for external companies building **one module** that DEWA integrates into the SmartOffice Android app.

| Folder | Purpose |
|---|---|
| `modules/samplemodule` | Blank sample module. **Rename and build your feature here.** This is what you deliver. |
| `maven-local` | `com.so:controller-core:2.14.0` — compiled SmartOffice controller (Theme, `ae.compose` components, network engine, dialogs, storage, KPI). Binary AAR only; do not modify or deliver. |
| `app` | Demo host (extends `AppStatusApplication`, supplies `AppBuildConfig`). Not delivered. |
| `docs` | Integration guide, coding guidelines, migration notes, sharing checklist. |

## Quick start
1. JDK 17+ and Android SDK (platform 37). Copy `local.properties.example` to `local.properties`.
2. `./gradlew :app:assembleDebug` to build, `./gradlew :samplemodule:testDebugUnitTest` for unit tests.
3. Read `docs/INTEGRATION_GUIDE.md` and `docs/CODING_GUIDELINES.md` before coding.

Toolchain matches SmartOffice 2.14.0: Gradle 9.5.1, AGP 9.3.1, Kotlin 2.3.10, compile/target SDK 37, minSdk 28, Java 17, Jetpack Compose, Koin 4.1.0, Retrofit 3.0.0.

See [docs/CONTROLLER_CONTENTS.md](docs/CONTROLLER_CONTENTS.md) for what the controller AAR includes and excludes.
