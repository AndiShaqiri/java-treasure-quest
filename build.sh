#!/usr/bin/env sh
set -eu
cd "$(dirname "$0")"
mkdir -p build/classes
find src -name '*.java' | sort > build/sources.txt
javac -encoding UTF-8 -d build/classes @build/sources.txt
jar --create --file build/java-treasure-quest.jar --main-class main.Main -C build/classes . -C res .
printf '%s\n' 'Built build/java-treasure-quest.jar'
