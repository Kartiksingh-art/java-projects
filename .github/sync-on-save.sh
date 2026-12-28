#!/bin/bash
set -u

REPO="$(cd "$(dirname "$0")/.." && pwd)"
FSWATCH="$(command -v fswatch || true)"

if [ -z "$FSWATCH" ]; then
  printf '%s fswatch is required; install it with Homebrew (brew install fswatch)\n' "$(date)" >&2
  exit 1
fi

cd "$REPO" || exit 1

push_to_origin() {
  local branch
  local push_output

  branch="$(git symbolic-ref --quiet --short HEAD)" || {
    printf '%s Cannot auto-sync while HEAD is detached\n' "$(date)" >&2
    return 1
  }

  while true; do
    if push_output="$(git push origin "HEAD:$branch" 2>&1)"; then
      printf '%s\n' "$push_output"
      return 0
    fi

    printf '%s %s\n' "$(date)" "$push_output" >&2
    if printf '%s\n' "$push_output" |
      grep -Eiq 'HTTP 403|Permission to .* denied|Authentication failed|could not read Username|Repository not found'; then
      printf '%s GitHub rejected the push; authenticate with an account that has write access to origin\n' "$(date)" >&2
      return 1
    fi

    printf '%s Push failed; fetching and rebasing before retry\n' "$(date)" >&2
    if ! git fetch origin "$branch"; then
      printf '%s Fetch failed; retrying in 30 seconds\n' "$(date)" >&2
      sleep 30
      continue
    fi

    if ! git rebase --autostash FETCH_HEAD; then
      printf '%s Rebase failed; resolve it manually before auto-sync can continue\n' "$(date)" >&2
      return 1
    fi
  done
}

sync_changed_paths() {
  local file relative_path
  local -a changed_paths=()

  for file in "$@"; do
    case "$file" in
      "$REPO"/*) relative_path="${file#"$REPO"/}" ;;
      *) continue ;;
    esac

    case "$relative_path" in
      .git|.git/*) continue ;;
    esac

    if ! git add -A -- "$relative_path"; then
      printf '%s Failed to stage %s\n' "$(date)" "$relative_path" >&2
      continue
    fi

    if ! git diff --cached --quiet -- "$relative_path"; then
      changed_paths+=("$relative_path")
    fi
  done

  [ "${#changed_paths[@]}" -gt 0 ] || return 0

  if ! git commit --only -m "Auto-sync project files" -- "${changed_paths[@]}"; then
    printf '%s Auto-sync commit failed\n' "$(date)" >&2
    return 1
  fi

  push_to_origin
}

pending_paths=()
while IFS= read -r -d '' relative_path; do
  pending_paths+=("$REPO/$relative_path")
done < <(git diff --name-only -z HEAD -- '*.java')
while IFS= read -r -d '' relative_path; do
  pending_paths+=("$REPO/$relative_path")
done < <(git ls-files --others --exclude-standard -z -- '*.java')
if [ "${#pending_paths[@]}" -gt 0 ]; then
  sync_changed_paths "${pending_paths[@]}"
fi

while true; do
  "$FSWATCH" -0 -r --exclude='(^|/)\.git(/|$)' "$REPO" |
    while IFS= read -r -d '' path; do
      pending_paths=("$path")
      sleep 2
      while IFS= read -r -t 1 -d '' changed_path; do
        pending_paths+=("$changed_path")
      done

      sync_changed_paths "${pending_paths[@]}"
    done

  printf '%s File watcher stopped; restarting in 5 seconds\n' "$(date)" >&2
  sleep 5
done
