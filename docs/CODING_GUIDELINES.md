# DEWA Coding Guidelines (updated for SmartOffice 2.14.0)

## General
1. Use descriptive names; one purpose per function; no dead code; comment only what needs clarification.
2. Handle cache and process death (state survives rotation and process recreation; use `SavedStateHandle`/persisted state where needed).
3. Support portrait and landscape on phones and tablets; English and Arabic (RTL); light and dark theme using `SmartOfficeTheme`.
4. Show a progress indicator while loading, a "no data available" message for empty results, informative errors with retry.
5. Lists support pull to refresh; screens support swipe/back navigation.
6. Accessibility: large font scaling, TalkBack content descriptions.
7. Log KPIs for every screen view, action and error (see `SampleModuleKpi`).

## Security
- No hardcoded sensitive data; sensitive data encrypted at rest; avoid the keywords "username"/"password" in identifiers and payloads.
- Sensitive fields in API calls are RSA-2048 encrypted via the shared layer; session via token.
- Never commit keystores, `google-services.json`, tokens or `local.properties`.

## Third-party libraries
Avoid them. Prior DEWA approval is required; use the version in `gradle/libs.versions.toml`.

## Exceptions
Handle every exception and null case; never crash; rethrow `CancellationException`.

## Android
- Kotlin only; Jetpack Compose + Material3; use `SO*` components from `:controller` before creating new ones.
- Architecture: lean MVI (Contract/ViewModel/Screen) with clean layers `data/domain/presentation/di`; MVVM acceptable only when matching existing legacy code.
- Async: Kotlin coroutines + Flow only (no RxJava). Retrofit with `suspend`/Flow for service calls; Room + SQLCipher with `suspend`/Flow DAOs for local storage; DataStore instead of SharedPreferences.
- DI: Koin; module loaded from the entry activity.
- Compose: hoist state, unidirectional data flow, `@Immutable` state, keyed lazy lists, each composable accepts a `Modifier`.
- Resources: separate string files per module, resource names prefixed with the module name; provide `values-ar`.
- SDK/tooling: use the template as provided (compile/target 37, minSdk 28, Java 17); do not change versions.
- Tests: unit tests for ViewModels and mappers (`:<module>:testDebugUnitTest`).

## iOS (reference; maintained by the iOS team)
- Swift Package, Swift, SwiftUI, iOS 17+, MVVM, Apple-silicon support, Realm (SPM) for local storage, SF Symbols.
- Use `SWCPackage` for network calls, UserDefaults, Keychain and theme colours (`Color.SWCTheme.primary`).
- Post `KPINotificationEvent` for every KPI with: `logType`, `moduleKey`, `operationKey`, `requestId`, `remarks` (all `String`).
- Share the package together with one Xcode project that references it.

## Testing checklist
Phone/tablet, portrait/landscape, light/dark, English/Arabic, large font, offline/error paths, matches approved design.
