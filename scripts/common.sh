#!/bin/bash

# Shared build/deploy variables and functions used by
# deploy-sprint0.sh, deploy-sprint1.sh, and compile.sh.

APP_NAME="teste-framework"
TOMCAT_WEBAPPS="/opt/tomcat/apache-tomcat-10.0.16/webapps"
SERVLET_API="/opt/tomcat/apache-tomcat-10.0.16/lib/servlet-api.jar"

clean_build() {
    local build_dir="${1:-build}"
    echo "Nettoyage..."
    rm -rf "$build_dir"
    mkdir -p "$build_dir"
}

compile_java() {
    local src_dir="$1"
    local classpath="$2"
    local output_dir="$3"

    find "$src_dir" -name "*.java" > sources.txt

    if [ -s sources.txt ]; then
        javac \
            -cp "$classpath" \
            -d "$output_dir" \
            @sources.txt
    fi

    rm -f sources.txt
}

create_war() {
    local build_dir="$1"
    local app_name="${2:-$APP_NAME}"
    echo "Création WAR..."
    cd "$build_dir" || exit 1
    jar -cf "$app_name.war" *
    cd ..
}

deploy_war() {
    local build_dir="$1"
    local app_name="${2:-$APP_NAME}"
    local target="${3:-$TOMCAT_WEBAPPS}"
    echo "Déploiement..."
    cp -f "$build_dir/$app_name.war" "$target/"
    echo "Terminé."
}
