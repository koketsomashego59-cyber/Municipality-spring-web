#!/usr/bin/env bash
set -euo pipefail
cd "$(dirname "$0")"

PORT="${SERVER_PORT:-9124}"
if [ "${1:-}" = "h2" ]; then
  echo "Starting Municipality System with embedded H2 database on http://localhost:${PORT} ..."
  exec ./mvnw spring-boot:run -Dspring-boot.run.profiles=h2
else
  echo "Starting Municipality System on http://localhost:${PORT} ..."
  exec ./mvnw spring-boot:run "$@"
fi
