# controller-core AAR – Contents

The controller (`com.so:controller-core`) is a compiled, **R8-shrunk and obfuscated** AAR (no sources). Drop-in via `maven-local`.

## Included (reusable, public API)
- Theme and `ae.compose` components (button, input field, bottom sheet, alerts, chips, date picker, tiles, search, list items, ...)
- Dialogs (`com.so.dialogs`), views (`com.so.views`), base activities (`com.so.base`)
- KPI logging (`com.so.kpi`)
- Network engine: `RetrofitInstance`, `NetworkBoundResource`, request/response wrappers, token handling, OkHttp builder
- DataStore and preferences, common utils/extensions/logger
- Navigation contracts (`ae.controller.navigation`)
- Shared string/drawable/dimen/colour resources
- `AppStatusApplication`, `AppBuildConfig` / `AppBuildConfigProvider`
- Sample components (in `modules/samplemodule`)

## Where to find usage examples
Run the demo, open the sample module and tap **Components** (top bar). The gallery source is
`modules/samplemodule/.../presentation/gallery/ComponentGalleryScreen.kt` and shows working usage of:
buttons, text input, search box, check box, toggle, radio group, chips, progress, badges, rating, empty state,
cards, headers/labels, list items, dividers/block separators, date and time pickers, bottom sheets and alerts, and KPI logging.

Other samples:
- Network engine: `data/SampleNetworkFactory.kt` (`RetrofitInstance`) with `SampleApi` + `SampleRepositoryImpl` (Flow).
- DataStore: `data/SamplePreferences.kt`.
- Theme: `SmartOfficeTheme` in `SampleModuleActivity`.
- Navigation/Koin/MVI: `SampleModuleActivity`, `di/SampleModule.kt`, `presentation/samplelist/`.

## Screen conventions (use these, not raw Scaffold/TopAppBar)
- `BaseScreenContainer` (themed toolbar, insets, pull-to-refresh) wraps every Compose screen.
- `ObserveAsEvents` collects one-off ViewModel events lifecycle-safely.
- `UiState` (Idle/Loading/Success/Error/Empty) is available for screen state.
- `SOCenterScreenProgress`, `EmptyDataView`, `SimpleListItem` for loading, empty and list rows.
- `SmartOfficeTheme` (light/dark) is applied by the container.

## Additional samples (gallery, bottom sections)
`UiState`, tabs, menu, lookup bottom sheet, attachments, snack bar (`GeneralSnackBar`),
`DialogUtils`, `SPUtils`, and `SampleRemoteRepository` (`networkResources` from the network engine) in `data/SampleNetworkFactory.kt`.
Note: components such as `SORejectButton`/`SOCancelButton` fill the width by default; use `Modifier.weight(1f)` in a Row.
