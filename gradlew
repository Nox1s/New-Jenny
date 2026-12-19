#!/bin/sh
# Work around flaky DNS for maven.fabricmc.net in this environment.
if [ ! -f /tmp/fabric-hosts ]; then
  printf '127.0.0.1 localhost\n188.114.96.0 maven.fabricmc.net\n' > /tmp/fabric-hosts 2>/dev/null || true
fi
exec '.gradle-wrapper/gradle-9.9.4/bin/gradle' "$@"
