# Build Starlit for iOS

The existing iOS app, widget, native interop, shared Compose code and pinned
MPVKit dependency live in this repository. Building requires macOS, Xcode
with iOS SDK support, JDK 21, and an internet connection to resolve dependencies.

## Compile the Kotlin integration

From the repository root:

    ./gradlew :composeApp:compileKotlinIosSimulatorArm64 -Pnuvio.ios.distribution=appstore
    bash scripts/prepare-ios-dependencies.sh --engine-only
    ./gradlew :composeApp:compileKotlinIosSimulatorArm64 -Pnuvio.ios.distribution=full

The preparation script downloads and verifies the existing pinned Apple P2P
engine. It stores it under the repository build directory unless
NUVIO_ENGINE_ROOT is explicitly supplied.

## Build the Full IPA

From the repository root, on macOS:

    bash scripts/build-ios-ipa.sh

The script initializes the pinned MPVKit submodule and prepares the native
engine, builds the existing Xcode project for arm64, checks the version and
downloads widget, and creates a Starlit-iOS VERSION full-release IPA under
build/ios-ipa. The output is unsigned: signing with a valid Apple identity
or a compatible sideloading process is required before installation.

The App Store distribution uses Apple's signing and distribution process.
The Android APK updater is not supported on iOS. Use a valid distribution
channel rather than downloading another project's packages.

The iOS marketing version and build code are in
iosApp/Configuration/Version.xcconfig; keep them aligned with the Android
version properties file. The release policy verifies both.
