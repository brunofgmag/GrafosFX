#!/usr/bin/env bash
# Builds dist/grafosfx.jar (a runnable fat jar with JavaFX bundled).
set -euo pipefail
command -v mvn >/dev/null || { echo "Maven (mvn) nao encontrado no PATH. Instale: https://maven.apache.org/install.html" >&2; exit 1; }
mvn -q clean package
mkdir -p dist
cp target/grafosfx.jar dist/grafosfx.jar
echo "OK -> dist/grafosfx.jar"
