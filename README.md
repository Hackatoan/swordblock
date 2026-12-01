# SwordBlock

A cosmetic Fabric client mod for Minecraft 26.3 — hides shields and shows a blocking arm pose when right-clicking with a sword.

☕ **Support:** [Buy Me a Coffee](https://buymeacoffee.com/hackatoa)

## Overview

A purely cosmetic client-side mod that restores the old sword-blocking look: right-clicking with a sword shows a blocking arm pose, and shields are hidden. No gameplay effect.

## Features

- Sword right-click blocking pose (cosmetic)
- Hides shields
- Client-side only — works on any server
- Optional toggle key (Controls → Miscellaneous → "Toggle SwordBlock", unbound by default) to turn the mod on/off in-game
- Optional "Toggle Shield Hiding" key (also unbound by default) to show shields again while keeping the sword-blocking pose
- Toggle states are remembered across restarts (`config/swordblock.properties`, written only once you press a toggle key)

## Tech Stack

Java · Fabric · Gradle (Minecraft 26.3)

## Build

```bash
./gradlew build
# jar is written to build/libs/
```

## Install

Requires Fabric Loader + Fabric API. Drop the built jar into your `mods/` folder.

## Support

If this project is useful to you, consider supporting development:

☕ **[Buy Me a Coffee](https://buymeacoffee.com/hackatoa)**

---

Part of the **[Hackatoa](https://hackatoa.com)** ecosystem — self-hosted apps, browser games, and bots. · [All repositories »](https://github.com/Hackatoan)
