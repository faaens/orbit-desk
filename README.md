# OrbitDesk

A multi-window spatial workspace for PICO OS 6, built for the PICO Space Program with Claude Code and `@picoxr/pico-cli`. Kotlin, PICO Spatial SDK 6.3.4. Runs in the PICO OS 6 Emulator; no headset needed.

**Status:** started from the pico-cli `planar` template. Not functional yet beyond the template window.

## Build

Requirements: JDK 21, Android SDK 35, Node 20+ and `npm install -g @picoxr/pico-cli`.

```shell
pico-cli setup --agent-tool claude-code --region row --yes
./gradlew assembleDebug
```

The APK is written to `app/build/outputs/apk/debug/`. CI builds it on every push (see Actions artifacts).

## Run in the emulator

```shell
pico-cli emulator install
pico-cli emulator start
pico-cli app install app/build/outputs/apk/debug/app-debug.apk
pico-cli app launch com.fogvale.orbitdesk
```

`scripts/smoke-emulator.ps1` runs the install, launch and screenshot steps in one go on Windows. If `pico-cli emulator start` fails with "No installed version matches '6.3.0'", run `scripts/fix-emulator-version.ps1` first: the 6.3.1 Windows bundle ships a `source.properties` that says 6.3.0.

## Test steps

1. Start the emulator and install the APK as above.
2. Launch OrbitDesk from the app library.
3. Expected now: the template home window opens in front of the user.

## AI agents used

Claude Code (Claude Opus 5.5) with the PICO Spatial agentic tools plugin installed by `pico-cli setup`.

## License

Apache 2.0, see [LICENSE](LICENSE).
