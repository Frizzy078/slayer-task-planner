#!/bin/bash
# Start RuneLite (developer mode) met de Slayer Task Planner plugin.
# Inloggen met een Jagex account: zie LEESMIJ.md.
set -e
cd "$(dirname "$0")"

# Gebruik de meegeleverde Java 11 (hier of in de Farm Run Planner map).
JDK="$(ls -d .tools/jdk-11*/Contents/Home ../farm-run-planner/.tools/jdk-11*/Contents/Home 2>/dev/null | head -1)"
if [ -n "$JDK" ]; then
	export JAVA_HOME="$(cd "$JDK" && pwd)"
fi

# Gradle-cache buiten OneDrive houden.
exec ./gradlew run --no-daemon --project-cache-dir "$HOME/.cache/slayer-planner-gradle" "$@"
