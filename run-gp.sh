#!/usr/bin/env bash

set -euo pipefail

SCRIPT_DIR="$(cd "$(dirname "$0")" && pwd)"
PROVIDER_JAR="${PROVIDER_JAR:-${SCRIPT_DIR}/build/smartcardio-tcp-provider-1.0.0.jar}"
GP_JAR="${GP_JAR:-gp.jar}"
HOST="${SMARTCARDIO_TCP_HOST:-127.0.0.1}"
PORT="${SMARTCARDIO_TCP_PORT:-10000}"

java \
  -Djava.security.properties="${SCRIPT_DIR}/virtual.security" \
  -Dsmartcardio.tcp.host="${HOST}" \
  -Dsmartcardio.tcp.port="${PORT}" \
  -cp "${PROVIDER_JAR}:${GP_JAR}" \
  pro.javacard.gptool.GPTool \
  -r TcpTerminal \
  "$@"
