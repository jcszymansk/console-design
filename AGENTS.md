# AGENTS.md

This file provides guidance to coding agents working in this repository.

## Project

console-design is an Android library of Jetpack Compose code: the Console theme (`ConsoleTheme`,
`Console.colors`, `Console.type`, shapes and dimensions) and its components. Three apps consume it
as a git submodule through Gradle `includeBuild`: FreeNetRadio, msgsched and ntrecv. It has no app
of its own.

- `design/`: the library module, package `com.github.jcszymansk.console.design`.
- `design/src/main/res/font/`: the bundled fonts. Android resource directories accept only font
  files, so their licences live in `fonts/`.
- `DESIGN.md`: the rules every screen built with this library follows. Changes to components must
  keep to them.
- `design-reference/`: reference renders. `png/` holds one image per screen and theme at 2x of a
  360 dp phone; the `console-*.html` files give exact sizes, 1 CSS px = 1 dp. The PNGs use Work
  Sans in place of Archivo, so compare layout, spacing and colour, not glyph shapes.
- `doc/handoff.md`: the designer's original notes, kept as history. Where it disagrees with this
  file, this file wins.

## Toolchain

An included build runs in the same Gradle invocation as the app that includes it, and two
different Android Gradle Plugin or Kotlin versions in one invocation break the build. Keep the
versions here equal to the consuming apps': Gradle 9.7.1, AGP 9.5.1 with built-in Kotlin, Kotlin
2.4.21, compileSdk 37, JDK 17. minSdk is 23, the minimum current Compose supports; apps may set
a higher one.

The build needs `ANDROID_HOME` pointing at an Android SDK with the platform for compileSdk.

## Build

Run the commands from the repository root through the wrapper:

```sh
./gradlew :design:check              # compiles, runs lint, the unit tests and the screenshot check
./gradlew :design:recordRoborazziDebug # rewrites the screenshot baselines
./gradlew :design:assembleRelease    # builds the release AAR
./gradlew help --warning-mode=all    # shows deprecation warnings; none may point at this repository
```

Every preview has a 720 x 1600 baseline in `design/src/test/screenshots/`: `examples_*.png` for
the example screens, to compare with `design-reference/png/` for layout, spacing and colour, and
`components_*.png` for the component previews, which have no reference renders. `check` runs
`verifyRoborazziDebug`, which fails on any pixel difference and writes the comparison images
under `design/build/outputs/roborazzi/`. When a change is meant to look different, run
`recordRoborazziDebug`, look at every changed baseline, and commit them with the change. The tests
run on Robolectric SDK 34, because Robolectric needs Java 21 for newer SDKs.

There are no device tests, so there is nothing to run on an emulator.

## Rules

- No hard-coded colours or text sizes outside `Color.kt`, `Type.kt` and `Theme.kt`.
- Every public composable has a preview, and every preview has a screenshot test in both themes.
- Icons are outlined, have a content description, and sit in a touch target of at least 48 dp.
- Public API changes reach three apps: keep names stable, and say in the commit message when one
  changes.
- Lint warnings fail the build: the apps lint this library's sources and treat warnings as
  errors, so a warning here breaks their builds.
