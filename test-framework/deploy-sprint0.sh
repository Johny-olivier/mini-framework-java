#!/bin/bash

SCRIPT_DIR="$(cd "$(dirname "$0")" && pwd)"
source "$SCRIPT_DIR/../scripts/common.sh"

BUILD_DIR="build"

clean_build "$BUILD_DIR"

# Copie du contenu web
cp -r WEB-INF "$BUILD_DIR"

create_war "$BUILD_DIR"
deploy_war "$BUILD_DIR"
