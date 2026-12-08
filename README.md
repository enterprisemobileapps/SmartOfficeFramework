# SmartOffice Module Template (Android)

Starter project for building **one module** that DEWA integrates into the SmartOffice Android app.
Repository: https://github.com/enterprisemobileapps/SmartOfficeFramework

## What is in this repository
| Folder | Purpose |
|---|---|
| `modules/samplemodule` | Sample module. **Rename it and build your feature here.** This is the only folder you deliver. |
| `maven-local` | Compiled SmartOffice controller (`com.so:controller-core`): theme, SO components, network engine, dialogs, storage, KPI. Binary only: do not modify, decompile or deliver. |
| `app` | Demo host app used to run your module. Not delivered. |
| `docs` | Guides listed below. |

## Getting started
1. Install JDK 17+ and the Android SDK (platform 37). Copy `local.properties.example` to `local.properties` and set `sdk.dir`.
2. Build and run: `./gradlew :app:assembleDebug`, then install the demo app and open the sample module.
3. Unit tests: `./gradlew :samplemodule:testDebugUnitTest`.
4. Open the sample module and tap **Components** to see a working example of every available SmartOffice component and service. Copy from `presentation/gallery`.
5. Copy `modules/samplemodule` to `modules/<yourmodule>`, rename package/namespace and follow the integration guide.

## Documentation
- [Integration guide](docs/INTEGRATION_GUIDE.md): module structure, rules and what to deliver.
- [Controller contents](docs/CONTROLLER_CONTENTS.md): what the controller provides, what is not available, usage samples.
- [Coding guidelines](docs/CODING_GUIDELINES.md) ([Word version](docs/Coding_Guidelines.docx)): mandatory standards (Android and iOS).

## Delivery
Share only your `modules/<yourmodule>` folder (source, resources, unit tests) with a short note: entry activity, permissions, KPI keys, APIs used and any library requested.
