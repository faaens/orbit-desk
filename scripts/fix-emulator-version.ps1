# Works around the PICO Emulator 6.3.1 Windows bundle that ships source.properties saying 6.3.0,
# which makes `pico-cli emulator create/start` fail with "No installed version matches '6.3.0'".
# Run in the user's own PowerShell: this app's sandbox sees a private copy of %LOCALAPPDATA%.
$props = Join-Path $env:LOCALAPPDATA 'PICO\sdk\6.3\emulator\source.properties'
if (-not (Test-Path $props)) { Write-Error "Not found: $props. Run pico-cli emulator install first."; exit 1 }
$text = Get-Content $props -Raw
if ($text -match 'Pkg\.Revision=6\.3\.0') {
    Copy-Item $props "$props.orig" -Force
    Set-Content -Path $props -Value ($text -replace 'Pkg\.Revision=6\.3\.0', 'Pkg.Revision=6.3.1') -NoNewline -Encoding ascii
    Write-Output 'Patched Pkg.Revision to 6.3.1 (original kept as source.properties.orig).'
} else {
    Write-Output 'Already patched or a different bundle; nothing changed.'
}
