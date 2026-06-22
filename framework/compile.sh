#!/bin/bash
set -euo pipefail

find src -name "*.java" > sources.txt

if [ ! -s sources.txt ]; then
    echo "ERROR: No Java source files found in src/" >&2
    rm -f sources.txt
    exit 1
fi

javac \
    -cp lib/servlet-api.jar \
    -d build \
    @sources.txt

rm sources.txt