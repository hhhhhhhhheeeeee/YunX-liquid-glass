# Liquid glass adaptation

YunX uses a native Jetpack Compose implementation inspired by the interaction and visual language in [bilalgursen/liquid-glass](https://github.com/bilalgursen/liquid-glass).

That project is a React/WebGL component library, so its runtime cannot be embedded in an Android Compose APK. The Android implementation in `app/src/main/kotlin/com/yunx/app/ui/theme/LiquidGlass.kt` recreates the key cues with Compose primitives: layered translucency, a soft rim, a sheen highlight, rounded clipping, and ambient color blooms.

The referenced project is released under the MIT License. No source code from its React/WebGL implementation is bundled in YunX.
