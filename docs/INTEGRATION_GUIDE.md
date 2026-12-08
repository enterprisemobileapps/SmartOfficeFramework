# Integration Guide

## 1. For the vendor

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
- The controller is a compiled AAR (`com.so:controller-core:2.14.0`, from `maven-local`). Its packages and signatures match the real SmartOffice controller, so your module merges without edits. Use it for the theme (`SmartOfficeTheme`), `ae.compose.*` components, dialogs, `RetrofitInstance`/network engine, storage helpers and KPI.
- Do not decompile, repackage or copy it. Missing a component or constant? Ask DEWA; it ships in the next AAR.
- Host app requirements (see `app/`): extend `AppStatusApplication`, set `AppBuildConfigProvider.instance` before `super.onCreate()`, start Koin, keep `android.enableJetifier=true` and the `xpp3` exclusion.
- Backend endpoints are placeholders (`api.example.invalid`); real hosts, keys and pinning are supplied by DEWA at integration.
- Do not add third-party libraries without DEWA approval. Versions come from `gradle/libs.versions.toml`.
- Never hardcode URLs, keys, tokens, credentials; DEWA supplies them at integration. Sensitive API fields are RSA-2048 encrypted by the shared network layer.

### What to deliver
Only the `modules/<yourmodule>` folder (source, resources, unit tests) plus a short note listing: entry activity class, required Android permissions, new KPI keys, API endpoints used, any requested library. Do not deliver `app`, `maven-local`, build outputs or `local.properties`.

## 2. For the SmartOffice team (merging a delivery)
In the main project (`develop/<version>`):
1. Copy the module to `modules/<yourmodule>`.
2. `settings.gradle`: `include ':<yourmodule>'` with `projectDir = new File('modules/<yourmodule>')`; optionally behind an `enable<Name>` flag in `gradle.properties` using `isModuleEnabled(...)`.
3. `app/build.gradle`: `implementation project(path: ':<yourmodule>')` (or behind the flag, like `enableMOM`).
4. `real `:controller`: add the activity class to `ModuleClassNames.Activities`, KPI module key to `KPIGeneralConstants.KPIModuleKey`, and a `Navigator` entry in `NavigatorImpl` if launched from a tile/deep link.
5. Replace `FakeSampleApi` binding with the real Retrofit service from the controller network layer; provide the real base URL/encryption.
6. Remove the module's own `Theme.*`/duplicate resources if clashing; check merged manifest and R8/consumer rules.
7. Build `:app:assembleArm64DevelopmentDebug`, run `:<yourmodule>:testDebugUnitTest`, verify KPI logs, EN/AR, dark/light, tablet.

## 3. AAR vs real controller
| Controller AAR (vendor) | Real controller |
|---|---|
| Same packages/signatures: `ae.compose.*`, `com.so.dialogs`, `com.reusable.network`, `com.so.kpi`, `com.so.base`, `com.so.storagehandler` | Same |
| Hosts replaced by `api.example.invalid`; crypto keys/IVs are placeholders | Real endpoints, keys, pinning |
| No telephony, HID/Origo, PDF viewer (Radaee), podcast/data-table, user/contact selection fragments, graph viewers (stubs) | Full features |
| `AppStatusApplication` is slim (no DB warm-up/call/HID) | Full application class |
| `navigatePDFViewActivity` opens the system PDF viewer | Radaee viewer |
