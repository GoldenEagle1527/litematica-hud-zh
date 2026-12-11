#!/bin/sh
# Minimal wrapper: download Gradle 8.8 if needed, then run the build.
set -e
GRADLE_VERSION=8.8
USER_HOME="${HOME:-/tmp}"
DIST_DIR="$USER_HOME/.gradle/wrapper/dists/gradle-${GRADLE_VERSION}-bin"
mkdir -p "$DIST_DIR"
if [ ! -x "$DIST_DIR/gradle-${GRADLE_VERSION}/bin/gradle" ]; then
  echo "Downloading Gradle ${GRADLE_VERSION}..."
  curl -fsSL "https://services.gradle.org/distributions/gradle-${GRADLE_VERSION}-bin.zip" -o "$DIST_DIR/gradle.zip"
  unzip -qo "$DIST_DIR/gradle.zip" -d "$DIST_DIR"
fi
exec "$DIST_DIR/gradle-${GRADLE_VERSION}/bin/gradle" "$@"
