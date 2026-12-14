# Installs and launches OrbitDesk on the running PICO emulator and saves a screenshot.
# Run in your own PowerShell after `pico-cli emulator start` and `./gradlew assembleDebug`.
$env:PICO_HOME = Join-Path $env:LOCALAPPDATA 'PICO\sdk'
$root = Split-Path $PSScriptRoot -Parent
$apk = Join-Path $root 'app\build\outputs\apk\debug\app-debug.apk'
$out = Join-Path $root 'build\evidence'
New-Item -ItemType Directory -Force $out | Out-Null
pico-cli emulator status
pico-cli app install $apk
pico-cli app launch com.fogvale.orbitdesk --activity .platform.LaunchActivity
Start-Sleep -Seconds 10
pico-cli capture screenshot -o (Join-Path $out 'launch.png') --replace
