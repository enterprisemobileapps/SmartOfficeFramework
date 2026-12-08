# Sharing Checklist (DEWA internal)

Before sending the template to an external entity:

- [ ] Send only this folder; no build outputs (`build/`, `.gradle/`), no `local.properties`.
- [ ] No keystores (`*.jks`), `google-services.json`, tokens, GitHub Packages credentials, API keys.
- [ ] No internal hosts/URLs (`*.dewa.gov.ae`, SharePoint, SAP), no real endpoints or encryption keys.
- [ ] Controller is shared as the sanitized AAR only (`maven-local`); no controller source, no `_controller-core-build` workspace.
- [ ] No internal docs (`AGENTS.md`, `docs/plans`, `.github`), proprietary SDKs (`maven-local`, `tapandpay_sdk`, Origo, myPORT).
- [ ] Author names/emails removed from file headers.
- [ ] Template builds: `./gradlew :app:assembleDebug :samplemodule:testDebugUnitTest`.
- [ ] Assign the vendor a KPI module key and entry class name.
- [ ] AAR scan is clean (no `*.dewa.gov.ae`, real keys/IVs, pins, native `.so`, Radaee/Origo/Samsung/tapandpay); hosts are `api.example.invalid`, crypto keys are placeholders.
- [ ] Re-generate the AAR each SmartOffice release (publish `controller-core` with the matching `appVersionName`) and refresh `libs.versions.toml`.
- [ ] Remember the AAR contains the Room entity models of `com.so.storagehandler` and the network engine classes; confirm that exposure is acceptable.
