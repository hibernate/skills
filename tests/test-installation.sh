#!/usr/bin/env bash
set -euo pipefail

repository=$(cd -- "$(dirname -- "${BASH_SOURCE[0]}")/.." && pwd)
workspace=$(mktemp -d)
trap 'rm -rf -- "$workspace"' EXIT
cd "$workspace"

export DISABLE_TELEMETRY=1
npx --yes skills@1.10.0 add "$repository" \
    --skill hibernate-metadata hibernate-orm hibernate-tooling --agent claude-code --copy --yes

for skill in hibernate-metadata hibernate-orm; do
    diff -r "$repository/skills/contribute/$skill" ".claude/skills/$skill"
done

diff -r "$repository/skills/use/hibernate-tooling" ".claude/skills/hibernate-tooling"
