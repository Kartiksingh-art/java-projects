#!/bin/bash
set -u

REPO="/Users/kartiksinghrajput/Documents/java"
FSWATCH="/opt/homebrew/bin/fswatch"

cd "$REPO" || exit 1

while true; do
  "$FSWATCH" -0 -r --exclude='(^|/)\.git(/|$)' "$REPO" |
    while IFS= read -r -d '' _; do
      sleep 2
      while IFS= read -r -t 0.2 -d '' _; do :; done

      git add -A
      if git diff --cached --quiet; then
        continue
      fi

      if ! git commit -m "Auto-sync files"; then
        printf '%s Auto-sync commit failed\n' "$(date)"
        continue
      fi

      until git push origin HEAD; do
        printf '%s Auto-sync push failed; retrying in 30 seconds\n' "$(date)"
        sleep 30
      done
    done

  printf '%s File watcher stopped; restarting in 5 seconds\n' "$(date)"
  sleep 5
done
