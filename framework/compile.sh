#!/bin/bash

SCRIPT_DIR="$(cd "$(dirname "$0")" && pwd)"
source "$SCRIPT_DIR/../scripts/common.sh"

compile_java "src" "lib/servlet-api.jar" "build"
