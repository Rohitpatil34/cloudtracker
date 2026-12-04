#!/usr/bin/env bash
# Build and start CloudTracker with Docker Compose, then wait until it responds.
set -euo pipefail

URL="http://localhost:3000/api/instances"

echo "Building and starting containers..."
docker compose up --build -d

echo "Waiting for the app to become ready..."
for i in $(seq 1 40); do
  if curl -fs "$URL" > /dev/null; then
    echo "CloudTracker is up: http://localhost:3000"
    docker compose ps
    exit 0
  fi
  sleep 3
done

echo "App did not become ready in time. Recent logs:"
docker compose logs --tail=50 backend
exit 1
