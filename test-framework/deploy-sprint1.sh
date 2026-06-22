#!/bin/bash

SCRIPT_DIR="$(cd "$(dirname "$0")" && pwd)"
source "$SCRIPT_DIR/../scripts/common.sh"

BUILD_DIR="build"
SRC_DIR="src"
WEBINF_DIR="WEB-INF"
FRAMEWORK_JAR="$WEBINF_DIR/lib/framework.jar"

clean_build "$BUILD_DIR"

echo "Création structure WAR..."
mkdir -p "$BUILD_DIR/WEB-INF/classes"

echo "Copie WEB-INF..."
cp -r "$WEBINF_DIR"/* "$BUILD_DIR/WEB-INF/"

echo "Compilation des classes du projet de test..."
compile_java "$SRC_DIR" "$FRAMEWORK_JAR:$SERVLET_API" "$BUILD_DIR/WEB-INF/classes"

create_war "$BUILD_DIR"
deploy_war "$BUILD_DIR"
