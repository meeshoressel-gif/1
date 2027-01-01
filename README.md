# FakeFPS — Minecraft 26.3 / Fabric

A client-side HUD overlay that displays a simulated FPS value. It does not alter game performance or the real FPS counter.

## Target environment
- Minecraft Java Edition 26.3
- Fabric Loader 0.19.5+
- Fabric API 0.170.0+26.3
- Java 25
- Mod Menu 21.0.3 (optional, for the settings screen)
- Fabric Loom 1.17 / Gradle 9.6

## Build
1. Install a Java 25 JDK.
2. Install Gradle 9.6 (or generate a wrapper with Gradle 9.6).
3. From this folder run `gradle build`.
4. The mod jar should be in `build/libs/fakefps-1.0.0.jar`.

## Install
Put the built `fakefps-1.0.0.jar` into your Minecraft instance's `mods` folder. Install Fabric API and Mod Menu too.

## Settings
Open Mods → FakeFPS → Configure. The screen offers:
- Display ON/OFF
- Four screen corners
- Minimum and maximum displayed FPS
- Horizontal and vertical offsets

The settings are saved to `.minecraft/config/fakefps.json`.

## Important
This is a source project, not a precompiled jar. The Minecraft 26.3 rendering and screen APIs changed substantially; run the build against the exact 26.3 dependencies and fix any compile-time API differences before distributing the jar.
