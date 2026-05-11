#!/usr/bin/env bash

set -euo pipefail

ARTIFACT_ID="smartcardio-tcp-provider"
VERSION="1.0.0"

SRC_DIR="src"
BUILD_DIR="build"
CLASSES_DIR="${BUILD_DIR}/classes"
RESOURCES_DIR="resources"
JAR_FILE="${BUILD_DIR}/${ARTIFACT_ID}-${VERSION}.jar"

JAVA_RELEASE="${JAVA_RELEASE:-17}"
JAVA_HOME="${JAVA_HOME:-}"

if [ -n "${JAVA_HOME}" ]; then
    JAVAC="${JAVA_HOME}/bin/javac"
    JAR="${JAVA_HOME}/bin/jar"
else
    JAVAC="javac"
    JAR="jar"
fi

rm -rf "${BUILD_DIR}"
mkdir -p "${CLASSES_DIR}"

JAVA_FILES=$(find "${SRC_DIR}" -type f -name "*.java")

if [ -z "${JAVA_FILES}" ]; then
    echo "ERROR: no Java source files found in ${SRC_DIR}" >&2
    exit 1
fi

"${JAVAC}" \
    -g \
    --release "${JAVA_RELEASE}" \
    -d "${CLASSES_DIR}" \
    ${JAVA_FILES}

if [ -d "${RESOURCES_DIR}" ]; then
    cp -R "${RESOURCES_DIR}/"* "${CLASSES_DIR}/"
fi

"${JAR}" \
    --create \
    --file "${JAR_FILE}" \
    -C "${CLASSES_DIR}" .

echo
echo "Built:"
echo "  ${JAR_FILE}"
