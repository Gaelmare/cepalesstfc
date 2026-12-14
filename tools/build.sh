#!/usr/bin/env bash
# Builds build/libs/cepalesstfc-<version>.jar (NeoForge mod)
# Version comes from mod_version in gradle.properties.
set -euo pipefail

cd "$(dirname "$0")/.."
./gradlew build
ls build/libs/*.jar
