# Migration from the previous template (2021–2023)

| Area | Old | New (2.14.0) |
|---|---|---|
| Gradle / AGP / Kotlin | 7.x / 4.2.2 / 1.5.20 | 9.5.1 / 9.3.1 / 2.3.10 |
| Config | `ext` block in root `build.gradle` | `gradle/libs.versions.toml` |
| SDK | compile/target 31, minSdk 22 | 37 / 37 / 28 |
| Java | 8 | 17 |
| Modules | `app`, `Controller`, `mom` | `app`, controller AAR (`maven-local`), `modules/samplemodule` |
| Packages | `com.dewa.*`, `ae.database` | `com.so.*`, `com.so.controller.*`, `com.so.kpi` |
| UI | XML + Activities/Fragments, kotlin-android-extensions | Jetpack Compose + Material3 |
| Architecture | MVVM + LiveData | lean MVI, StateFlow, Koin |
| Async | coroutines/Rx mix | coroutines + Flow |
| KPI | `HWCLOG.addKPI(type, desc)` | `logScreenKpi / logActionKpi / logErrorKpi(moduleKey, operationKey, remarks)` |
| Sample | Full legacy MOM module | Blank sample module |

## Updating an existing vendor module
1. Move code into the new package/structure; convert layouts to Compose.
2. Replace `HWCLOG.addKPI` with the KPI helpers and add a module key.
3. Remove `kotlin-android-extensions`/`kapt`; use KSP where needed.
4. Replace LiveData with StateFlow; SharedPreferences with DataStore.
5. Rebuild against this template and fix deprecated API usage.
