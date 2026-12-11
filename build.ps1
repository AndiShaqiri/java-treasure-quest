$ErrorActionPreference = 'Stop'
Push-Location $PSScriptRoot
try {
    New-Item -ItemType Directory -Force 'build/classes' | Out-Null
    $javaFiles = @(Get-ChildItem -Path src -Recurse -Filter *.java -File | Sort-Object FullName | ForEach-Object FullName)
    & javac -encoding UTF-8 -d build/classes @javaFiles
    if ($LASTEXITCODE -ne 0) { throw 'Java compilation failed.' }
    & jar --create --file build/java-treasure-quest.jar --main-class main.Main -C build/classes . -C res .
    if ($LASTEXITCODE -ne 0) { throw 'JAR packaging failed.' }
    Write-Output 'Built build/java-treasure-quest.jar'
} finally {
    Pop-Location
}
