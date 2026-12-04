# Landscape and notification implementation plan

> **For agentic workers:** REQUIRED SUB-SKILL: Use superpowers:executing-plans to implement this plan task-by-task. Steps use checkbox (`- [ ]`) syntax for tracking.

**Goal:** Adapt every Voltík screen to landscape and open the current player from the media notification.

**Architecture:** Compose uses available width/height to choose compact or wide arrangements while preserving the same saved navigation state. The Media3 session supplies an explicit Activity pending intent; the Activity delivers a one-shot player-navigation request after the media controller reconnects.

**Tech Stack:** Android Kotlin, Jetpack Compose, Media3, instrumented UI tests.

**Spec:** `docs/superpowers/specs/2026-12-02-landscape-and-notification-design.md`

## Global Constraints

- Keep the existing library cache, folder access, playback service and visualization behavior.
- Rotate automatically and preserve selected tab, search, album, artist, and preset.
- A notification tap opens the existing task where possible without starting playback.

## Review Focus

- Rotation during an album or search keeps navigation.
- Short landscape screens can scroll to all controls.
- A media notification tap while the Activity is already alive opens the player.
- A cold start connects the session before navigating to the player.
- A notification tap without an available media item remains in the library.

---

### Task 1: Wide Compose layouts

**Files:** `app/src/main/java/com/voltik/player/VoltikUi.kt`; `app/src/androidTest/java/com/voltik/player/VoltikLandscapeTest.kt`.

- [ ] Write UI tests for a wide, short viewport covering album tracks, settings, library and player controls.
- [ ] Run the emulator test and confirm the existing layout fails a wide-layout assertion.
- [ ] Implement responsive library, album, artist, settings and player layouts with constrained columns and scrolling.
- [ ] Run focused and full UI test suites and commit.

### Task 2: Notification navigation

**Files:** `app/src/main/java/com/voltik/player/PlaybackService.kt`; `app/src/main/java/com/voltik/player/MainActivity.kt`; `app/src/main/java/com/voltik/player/VoltikUi.kt`; `app/src/androidTest/java/com/voltik/player/NotificationNavigationTest.kt`.

- [ ] Write a failing test that taps a playing media notification and observes the player screen.
- [ ] Attach immutable/update-current Activity pending intent to MediaSession.
- [ ] Deliver one-shot navigation for cold and warm Activity intents, after controller connection, without playing a new song.
- [ ] Run focused and full test suites, commit and build the signed debug APK in CI.
