#!/usr/bin/env bash
set -euo pipefail
cd "$(dirname "$0")/.."
port=18080
log=target/smoke.log
java -jar target/fleet-api-*.jar --server.address=127.0.0.1 --server.port="$port" >"$log" 2>&1 &
pid=$!
cleanup() {
  kill "$pid" 2>/dev/null || true
  wait "$pid" || true
}
trap cleanup EXIT
for attempt in {1..60}; do
  kill -0 "$pid" 2>/dev/null || break
  if curl -fs --max-time 2 "http://127.0.0.1:$port/actuator/health" >target/health.json &&
     python3 -c 'import json,sys; sys.exit(json.load(sys.stdin).get("status") != "UP")' <target/health.json; then
    cat target/health.json
    echo
    exit 0
  fi
  sleep 1
done
tail -60 "$log" >&2
exit 1
