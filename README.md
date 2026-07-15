# Science Geek Android App

A complete Android Studio project for the first working Science Geek prototype.

## Included features

- Atom application icon
- Animated oxygen-atom loading screen
- Galaxy background
- Matte-gold periodic table with engraved-style lettering
- All 118 elements are tappable
- Pinch zoom, drag, two-finger twist, and double-tap reset
- Animated and zoomable atomic detail page for every element
- Atomic number, mass, estimated neutron count, category, period, group, electrons, and shell layout
- No advertisements and no internet permission
- GitHub Actions workflow that builds an installable debug APK

## Build through GitHub

Upload every file and folder in this directory to the root of an empty GitHub repository. The hidden `.github` folder is required.

Then open **Actions > Build Science Geek APK**. When the run finishes successfully, download the `ScienceGeek-debug-apk` artifact, extract it, and install `app-debug.apk`.

## Android Studio

The project uses Java, Android Gradle Plugin 8.7.3, Gradle 8.9, Java 17, compile SDK 35, target SDK 35, and minimum SDK 26. Android Studio can import the folder directly. GitHub Actions installs Gradle automatically, so a Gradle wrapper is not required for the cloud build.

## Current rendering approach

This version uses custom Android Canvas drawing to provide responsive pseudo-3D depth, lighting, zoom, movement, and rotation without a large game-engine dependency. A later version can migrate the visuals to OpenGL ES, Filament, or another full 3D engine.
