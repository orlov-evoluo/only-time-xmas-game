#!/usr/bin/env bash
set -euo pipefail

cd "$(dirname "$0")"

docker build -t game:latest .
docker rm -f game >/dev/null 2>&1 || true
docker compose up -d --force-recreate

for _ in $(seq 1 30); do
  if curl -fsS -o /dev/null http://localhost:12345/; then
    echo "Game is up: http://localhost:12345"
    exit 0
  fi
  sleep 1
done

echo "Game did not become ready on port 12345" >&2
docker compose logs --tail=80
exit 1
