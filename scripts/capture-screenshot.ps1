param([Parameter(Mandatory=$true)][ValidatePattern('^[a-z0-9-]+$')][string]$Name)
$ErrorActionPreference = 'Stop'
$adb = Join-Path $env:LOCALAPPDATA 'Android\Sdk\platform-tools\adb.exe'
if (!(Test-Path $adb)) { throw 'ADB not found; update SDK path in script.' }
$folder = Join-Path $PSScriptRoot '..\docs\screenshots'
New-Item -ItemType Directory -Force $folder | Out-Null
$remote = '/sdcard/novashop-capture.png'
& $adb shell screencap -p $remote
if ($LASTEXITCODE -ne 0) { throw 'Capture failed' }
& $adb pull $remote (Join-Path $folder "$Name.png")
if ($LASTEXITCODE -ne 0) { throw 'Pull failed' }
& $adb shell rm $remote
