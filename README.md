# WAIFU SLAYER

**WAIFU SLAYER** is a personalized, native Android music player built in Kotlin and Jetpack Compose, customized by **Chandan Nayak**.

- **Application Name:** WAIFU SLAYER
- **Application ID:** `com.chandannayak.waifuslayer`
- **Developer:** Chandan Nayak
- **Primary Target Device:** Motorola Edge 60 Fusion (`arm64-v8a`, Android)
- **License:** GPL-3.0 (see `LICENSE`)

## Visual Design System

WAIFU SLAYER uses a dark AMOLED + purple neon theme:
- Primary Background: `#08070D`
- Secondary Background: `#110D1A`
- Surface: `#171321`
- Primary Accent: `#A855F7`
- Secondary Accent: `#7C3AED`
- Highlight: `#D8B4FE`
- Primary Text: `#FFFFFF`
- Secondary Text: `#A5A0B2`

## Official Logo Setup

Because the build environment cannot directly read chat-attached image binaries, a buildable placeholder icon set is included so the project compiles out of the box. To apply your exact `IMG_20261211_113736_616.jpg` logo losslessly to all launcher icon densities (`mdpi`–`xxxhdpi`), adaptive icon foreground/monochrome layers, splash screen, welcome popup, and About page:

```bash
python3 scripts/apply_logo.py /path/to/IMG_20261211_113736_616.jpg
```

Requires Python 3 with Pillow (`pip install pillow`).

## Features Preserved

- YouTube Music & Spotify catalogue integration (user sign-in / OAuth where required)
- Music search, Home discovery, Quick Picks, Speed Dial, Playlists, Albums, Artist pages
- Media3 background playback, lock-screen controls, notification controls, and Android Auto
- Queue management, shuffle, repeat, crossfade, and AudioDSP equalizer
- Synchronized lyrics (LRCLib, KuGou, SimpMusic, BetterLyrics, Unison, YouLyPlus)
- Sleep timer, playback history, downloads, local audio playback, and Glance home-screen widgets
- Personalized **WAIFU SLAYER** welcome popup on launch (non-interruptive to active playback)

## Building Locally (Android Studio / Gradle)

1. Open the `WaifuSlayer` directory in Android Studio (JDK 21, Android SDK `compileSdk 37`).
2. Sync Gradle and run:
   ```bash
   ./gradlew assembleGmsMobileArm64Release
   ```
   If no release keystore is configured, Gradle automatically signs the release build with the debug key for personal testing.

### Optional API / Integration Configuration (`local.properties`)

Do **not** commit `local.properties` or keystores to GitHub. To enable optional integrations locally or via GitHub Secrets:
- `LASTFM_API_KEY`, `LASTFM_SECRET` — Last.fm scrobbling
- `DISCORD_CLIENT_ID` — Discord Rich Presence
- `STORE_PASSWORD`, `ALIAS`, `KEY_PASSWORD` + `app/keystore/release.keystore` — Signed release builds

## Building via GitHub Actions

1. Push this repository to GitHub (`main` or `master`).
2. Open **Actions → Build WAIFU SLAYER APK** and click **Run workflow** (or push a commit to trigger automatically).
3. Download the `waifu-slayer-apks` artifact containing the `arm64` (ideal for Motorola Edge 60 Fusion) and `universal` APKs.

## Acknowledgements & License

WAIFU SLAYER is a personal customization built upon open-source foundations:
- **YumaPlayer** (MuwMix & contributors)
- **ArchiveTune** (Rukamori)
- **Metrolist** (MO AGAMY)
- **InnerTune** (Zion Huang)

All original copyright notices, third-party licenses, and GPL-3.0 terms in `LICENSE` are preserved.
