#!/usr/bin/env pwsh
# Builds dist/grafosfx.jar (a runnable fat jar with JavaFX bundled).
$ErrorActionPreference = "Stop"
if (-not (Get-Command mvn -ErrorAction SilentlyContinue)) {
    Write-Error "Maven (mvn) nao encontrado no PATH. Instale: https://maven.apache.org/install.html"
}
mvn -q clean package
New-Item -ItemType Directory -Force dist | Out-Null
Copy-Item target/grafosfx.jar dist/grafosfx.jar -Force
Write-Host "OK -> dist/grafosfx.jar"
