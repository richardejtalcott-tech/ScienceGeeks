# Science Geek v1.0.3 — Android 15 foundation

A GitHub-buildable Android prototype targeted at Android 15 and tested structurally for the Samsung Galaxy S21 Ultra use case.

## Included

- Animated oxygen atom introduction
- Galaxy-themed custom-drawn periodic table
- All 118 element tiles and detail screens
- Pinch zoom, drag, rotation gestures, and double-tap reset
- Android 15-safe activity startup without legacy immersive-mode calls
- GitHub Actions workflow that builds and verifies `app-debug.apk`

## Build

Push the extracted project contents to the root of a GitHub repository. Open **Actions → Build Science Geek APK**. Download the `ScienceGeek-v1.0.3-debug-apk` artifact after a successful run, extract it, and install `app-debug.apk`.

This is the stable prototype foundation. The graphics use custom Android Canvas pseudo-3D rendering; true GPU 3D can be added in later versions after launch stability is confirmed.
