# OrbitDesk

A multi-window spatial workspace for PICO OS 6, built for the PICO Space Program with Claude Code and `@picoxr/pico-cli`. Kotlin, PICO Spatial SDK 6.3.4. Runs in the PICO OS 6 Emulator; no headset needed.

**What works now**

- A launch window, Desk, that opens and closes tool windows around the user. Each tool is its own PICO window container that can be moved and resized independently.
- Notes window, placed to the right of the desk: a text note shared with the rest of the app and saved on the device, so it survives closing the window and restarting the app.
- Focus timer window, placed to the left of the desk: a 25-minute countdown with start, pause and reset. The countdown follows the clock, so it keeps running and the desk keeps showing the remaining time after the timer window is closed. Its state is saved on the device, so a running countdown carries on after the app restarts. Timer logic has unit tests (`./gradlew testDebugUnitTest`, also run before every push).

**Planned:** more tool windows and hand and eye input.

## Build

Requirements: JDK 21, Android SDK 35, Node 20+ and `npm install -g @picoxr/pico-cli`.

```shell
pico-cli setup --agent-tool claude-code --region row --yes
./gradlew assembleDebug
```

The APK is written to `app/build/outputs/apk/debug/`. CI builds it by hand or on a release tag (see Actions artifacts). Unit tests run locally before every push through `.githooks/pre-push`; enable it once with `git config core.hooksPath .githooks`.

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
2. Launch OrbitDesk from the app library. The Desk window opens.
3. Press **Open** next to Notes: a Notes window opens to the right of the desk. Type a note.
4. Press **Open** next to Focus timer: a timer window opens to the left. Press **Start**; the countdown runs and the desk shows the same time. Press **Close** next to Focus timer: the desk time keeps counting down.
5. Press **Close** next to either tool on the desk: that window closes.
6. Close OrbitDesk and launch it again, then open Notes: the note typed in step 3 is still there.
7. Start the focus timer, close OrbitDesk and launch it again: the desk shows the countdown still running, minus the time the app was closed.

## AI agents used

Claude Code (Claude Opus 5.5) with the PICO Spatial agentic tools plugin installed by `pico-cli setup`.

## License

Apache 2.0, see [LICENSE](LICENSE).
