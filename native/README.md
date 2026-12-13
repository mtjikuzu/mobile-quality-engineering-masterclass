# Native lab (source supplied; build and run not verified)
The credentials student/demo are deliberately public local fixtures, not real accounts. The offline toggle is an injected condition, not network emulation. Load is a delayed local operation, not a network request. Save writes a local boolean. No backend, physical device, rotation, carrier simulation or performance claims. Native suites require actual execution before narration.

## Android
Install JDK 17, Android SDK command-line tools and Gradle 8.9 (official distribution), set JAVA_HOME and ANDROID_HOME, put SDK platform-tools and cmdline-tools/latest/bin on PATH. Accept sdkmanager --licenses. Install `sdkmanager "platforms;android-35" "build-tools;35.0.0" "platform-tools" "emulator" "system-images;android-35;google_apis;x86_64"` (ARM hosts select arm64-v8a instead). Create and boot an AVD with Android Studio Device Manager. Verify `adb devices` lists one online test device. From native/android run `gradle --version` then `gradle :app:connectedDebugAndroidTest --console=plain`. Gradle builds and installs the app and instrumentation package; test XML is under app/build/outputs/androidTest-results/connected/. Record command, exit, XML and device API. No wrapper binary included; use installed Gradle 8.9. SDK downloads and emulator compute require disk and time. If no device, dependency resolution fails, or test exit nonzero, preserve log and investigate; no passing claim.

## iOS
Use a Mac with Xcode 16.2 and iOS 18.2 simulator runtime as proposed baseline; install via Apple Developer downloads and Xcode Settings. Install XcodeGen 2.42.0 from its tagged release. Run `xcodebuild -version`, `xcodegen --version`, `xcrun simctl list devices available`. From native/ios run `xcodegen generate`, then `xcodebuild -project QELab.xcodeproj -scheme QELab -destination 'platform=iOS Simulator,id=SIMULATOR_UUID' -resultBundlePath evidence.xcresult test` replacing SIMULATOR_UUID with the listed UUID. Use a new result path on each run. Record result bundle, exit status and test counts. Simulator testing needs no paid developer membership; physical-device signing may require additional setup. Do not display signed-in accounts or personal paths.

## References
https://developer.android.com/build/releases/agp-8-7-0-release-notes
https://developer.android.com/training/testing/espresso/setup
https://developer.apple.com/documentation/xcode/adding-tests-to-your-xcode-project
https://developer.apple.com/documentation/xcode/running-tests-and-interpreting-results
https://github.com/yonaskolb/XcodeGen

All version combinations are proposed, not claimed build-verified. No native SDK or Apple runner was available during authoring. Use these tests as a starting lab; for unsupported scenarios follow the per-lesson native evidence plan, not invented outputs.
