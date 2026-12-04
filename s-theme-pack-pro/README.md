# S Theme Pack Pro · Version 1.0.1 (Crash Fix)

**Fixed the startup crash in v1.0.0:** the earlier Android manifest referenced `.MainActivity` and `.HomeActivity` relative to a namespace that did not match the real Java packages. Both entry points now use the fully qualified class names, and the Gradle namespace matches the Java classes. The app's applicationId is unchanged.

Includes 12 original offline colourful wallpaper designs, wallpaper application for home and lock screens, PNG saving (on Android 10+), and an optional launcher with themed icon backgrounds and searchable installed apps. Android 8.0+; no ads, no internet permission or personal-data collection.

**Install note:** Versions v1.0.0 and v1.0.1 are built on separate GitHub Actions hosts with ephemeral debug signing certificates. Android may show `App not installed` when installing over v1.0.0. Switch to your original launcher (Settings > Apps > Default apps > Home app) before uninstalling v1.0.0, then install the new APK. This deletes theme selection settings from the old version; wallpapers already set are unaffected.

Ordinary apps cannot change the OEM status bar, control center, Always-On Display, lock screen widgets, or icons used by other launchers. Those capabilities are not advertised as working features.

The GitHub workflow builds the APK, verifies its Android signature, and compares compiled Activity classes against the Activity names in the manifest. The verification does not replace physical-device testing.
