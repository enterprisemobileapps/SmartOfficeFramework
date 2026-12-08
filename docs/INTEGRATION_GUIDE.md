# Integration Guide

### Prepare the module
1. Copy `modules/samplemodule` to `modules/<yourmodule>` (lower case, no spaces).
2. Change the Gradle `namespace`, the package (`com.so.samplemodule` -> `com.so.<yourmodule>`), the Koin `val`, the entry activity and the `include` in `settings.gradle`; update `:app/build.gradle` and the activity class name used by the host.
3. Prefix all string/drawable/layout resources with `<yourmodule>_` (e.g. `yourmodule_title`).
4. Request your KPI module key from DEWA and define it as a constant in your module's KPI helper (see `SampleModuleKpi.MODULE_KEY`); DEWA registers it in `KPIGeneralConstants.KPIModuleKey` when merging.

### Structure (lean MVI, one folder per screen)
```
com.so.<module>/
  <Module>Activity.kt            # extends SmartOfficeTileBaseActivity, loads Koin module, sets SmartOfficeTheme
  di/                            # Koin module
  data/                          # Retrofit API + repository implementations
  domain/                        # models + repository interfaces
  presentation/<screen>/         # <Screen>Contract.kt (State, Action, Event), ViewModel, Screen (Route + stateless Screen)
  kpi/                           # KPI helper
```
`presentation/samplelist` is the reference implementation: loading, empty, error + retry, pull to refresh, KPI logging, null-safe mapping, ViewModel unit test.

### Rules for using the controller AAR
- The controller is a compiled AAR (`com.so:controller-core`, from `maven-local`). Its packages and signatures match the real SmartOffice controller, so your module merges without edits. Use it for the theme (`SmartOfficeTheme`), `ae.compose.*` components, dialogs, `RetrofitInstance`/network engine, storage helpers and KPI.
- Do not decompile, repackage or copy it. Missing a component or constant? Ask DEWA; it ships in the next AAR.
- Host app requirements (see `app/`): extend `AppStatusApplication`, set `AppBuildConfigProvider.instance` before `super.onCreate()`, start Koin, keep `android.enableJetifier=true` and the `xpp3` exclusion.
- Backend endpoints are placeholders (`api.example.invalid`); real hosts, keys and pinning are supplied by DEWA at integration.
- Do not add third-party libraries without DEWA approval. Versions come from `gradle/libs.versions.toml`.
- Never hardcode URLs, keys, tokens, credentials; DEWA supplies them at integration. Sensitive API fields are RSA-2048 encrypted by the shared network layer.

### What to deliver
Only the `modules/<yourmodule>` folder (source, resources, unit tests) plus a short note listing: entry activity class, required Android permissions, new KPI keys, API endpoints used, any requested library. Do not deliver `app`, `maven-local`, build outputs or `local.properties`.
