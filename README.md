# Starlit for Android

Independent Android phone and tablet client for Starlit, based on
[Nuvio](https://github.com/NuvioMedia/NuvioDesktop). Starlit is not an official
Nuvio release.

- [Android releases](https://github.com/starlit-tv/starlit-android/releases)
- [Release notes](docs/RELEASE-NOTES.md)
- [Tracking provider configuration](docs/TRACKING-PROVIDERS.md)
- [Localization](docs/LOCALIZATION.md)

## Install and update

Choose the APK for your device architecture from the latest verified Android
release (most current phones use arm64-v8a). Existing GitHub-distributed
Starlit 1.x installations use the same package ID, com.starlit.app. Install
the matching signed APK over the existing app to migrate to the independent
2.x release channel; do not uninstall or clear your data. The Full variant
checks this repository for subsequent updates. Store builds continue to use
their distribution channel.

## Build from source

Use JDK 21, Android SDK platform 37.0 and build-tools 36.0.0. From the repository
root, build either distribution individually:

    ./gradlew :androidApp:assembleFullDebug :composeApp:testAndroidHostTest -Pnuvio.android.distribution=full
    ./gradlew :androidApp:assemblePlaystoreDebug :composeApp:testAndroidHostTest -Pnuvio.android.distribution=playstore

The Compose module contains the shared source needed by Android. This snapshot
does not build desktop, iOS, Android TV, Samsung Tizen or LG webOS. Their
independent release migration is separate. Shared logic should be synchronized
until it is moved to an explicitly versioned shared module.

## Maintainers

The version file is androidApp/Configuration/Version.properties. The release
workflow validates the version and change notes, builds all four APK
architectures, signs with the existing Android release key, verifies the
signing certificate against the previously published APK, checks the package
identity and version, and publishes SHA-256 checksums.

Configure the existing protected signing and account-server release
credentials in the repository's Actions secrets. Never commit credentials
or generate a replacement key for an existing installation.

The initial source snapshot derives from [Starlit 2a031634](https://github.com/Beelzebub2/starlit/commit/2a031634d8ff351bb85d0c9a7c3282a0e8518ec3).
Earlier Git history remains available there. See [LICENSE](LICENSE).
