#!/usr/bin/env bash
set -euo pipefail

repo=$(cd -- "$(dirname -- "$0")/../../.." && pwd)
run=${2:?Pass the run directory created with mktemp in SKILL.md}
[[ $(dirname -- "$run") == /tmp && $(basename -- "$run") == trekr-verify.* && -O $run && -d $run && ! -L $run ]] || {
  echo 'Expected an owned /tmp/trekr-verify.* directory' >&2
  exit 1
}
cd -- "$repo"

mux() { tmux -S "$run/tmux.sock" "$@"; }
# Ignore any host PG* settings, including service definitions and remote credentials.
db() {
  env -i PATH="$PATH" LD_LIBRARY_PATH="${LD_LIBRARY_PATH:-}" \
    PGPASSWORD="$(<"$run/db-password")" PGOPTIONS="${read_only:-}" \
    psql -X -h "$run" -p 15432 -U trekr -d "$@" -v ON_ERROR_STOP=1
}

listening() { ss -H -ltnp "sport = :$1"; }
owned_listener() {
  [[ -n $2 && $(listening "$1") == *"pid=$2,"* ]] || {
    echo "Port $1 does not belong to this run" >&2
    return 1
  }
}

doctor() {
  owned_listener 5173 "$(mux display-message -p -t frontend '#{pane_pid}' 2>/dev/null)" &&
    owned_listener 18080 "$(mux display-message -p -t backend '#{pane_pid}' 2>/dev/null)" &&
    owned_listener 15432 "$(head -n1 "$run/db/postmaster.pid")" &&
    curl --noproxy '*' -fsS --max-time 3 -o /dev/null http://127.0.0.1:5173/register &&
    curl --noproxy '*' -fsS --max-time 3 -o /dev/null http://127.0.0.1:18080/api/auth/ping &&
    [[ $(read_only='-c default_transaction_read_only=on' db trekr -Atc 'SELECT count(*) FROM trekr.users') -ge 30 ]] &&
    echo 'Trekr ready: run-owned Vite, Spring Boot and seeded PostgreSQL'
}

cleanup() {
  # The socket and cluster belong to this run only. Never stop by port or process name.
  local status=0
  if [[ -S $run/tmux.sock ]]; then mux kill-server || status=1; fi
  if [[ -f $run/db/postmaster.pid ]]; then pg_ctl -D "$run/db" -m fast -w stop || status=1; fi
  return "$status"
}

case ${1:-} in
  launch)
    for port in 5173 18080 15432; do
      [[ -z $(listening "$port") ]] || { echo "Port $port is occupied; refusing to launch" >&2; exit 1; }
    done
    mkdir -- "$run/started" # Do not reuse a run directory or database.
    trap 'cleanup' EXIT
    trap 'exit 130' INT
    trap 'exit 143' TERM
    umask 077
    openssl rand -hex 24 > "$run/db-password"
    initdb -D "$run/db" -U trekr --pwfile="$run/db-password" --auth=scram-sha-256 --no-instructions > "$run/init.log"
    pg_ctl -D "$run/db" -l "$run/postgres.log" -o "-h 127.0.0.1 -p 15432 -k $run" -w start
    db postgres -c 'CREATE DATABASE trekr' > "$run/seed.log"
    db trekr -f db-scripts/ddl.sql -f db-scripts/dml.sql >> "$run/seed.log" 2>&1

    JWT_SECRET=$(openssl rand -hex 32)
    export TREKR_RUN="$run" TREKR_REPO="$repo" JWT_SECRET
    export SPRING_DATASOURCE_PASSWORD
    SPRING_DATASOURCE_PASSWORD=$(<"$run/db-password")
    export VITE_API_BASE_URL=http://127.0.0.1:18080/api

    # Start outside the checkout so the app can't discover a developer's .env.
    # Dedicated tmux server; don't load personal config or attach to a user's sessions.
    mux -f /dev/null new-session -d -s backend -c "$run/started" \
      'exec env -i PATH="$PATH" JWT_SECRET="$JWT_SECRET" SPRING_DATASOURCE_PASSWORD="$SPRING_DATASOURCE_PASSWORD" SPRING_DATASOURCE_USERNAME=trekr SPRING_DATASOURCE_URL=jdbc:postgresql://127.0.0.1:15432/trekr java -jar "$TREKR_REPO/backend/target/backend-0.0.1-SNAPSHOT.jar" --server.address=127.0.0.1 --server.port=18080 > "$TREKR_RUN/backend.log" 2>&1' \
      </dev/null
    mux new-session -d -s frontend -c "$repo/frontend" \
      'exec node node_modules/vite/bin/vite.js --host 127.0.0.1 --port 5173 --strictPort > "$TREKR_RUN/frontend.log" 2>&1' \
      </dev/null
    for ((i=0; i<60; i++)); do
      if doctor >/dev/null 2>&1; then doctor; trap - EXIT; exit 0; fi
      sleep 1
    done
    echo "Trekr not ready; see logs in $run" >&2
    exit 1
    ;;
  doctor) doctor ;;
  read-db) read_only='-c default_transaction_read_only=on' db trekr -c "${3:?Pass a SELECT query}" ;;
  cleanup) cleanup ;;
  *) echo "Usage: $0 {launch|doctor|read-db|cleanup} RUN [SELECT]" >&2; exit 2 ;;
esac
