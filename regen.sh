#!/usr/bin/env bash
# Force regeneration from the five Java definitions and the Spring XML definition.
# Sign in to the compiler with the Maven plugin first; unchanged ordinary builds reuse committed output.
set -euo pipefail
cd "$(dirname "${BASH_SOURCE[0]}")"
./mvnw -B -Pregen package
