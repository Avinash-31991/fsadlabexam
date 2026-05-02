#!/usr/bin/env bash
set -e

BASEDIR=$(dirname "$0")
if [ -z "$BASEDIR" ]; then
  BASEDIR="."
fi

WRAPPER_JAR="$BASEDIR/.mvn/wrapper/maven-wrapper.jar"

if [ ! -f "$WRAPPER_JAR" ]; then
  echo "Maven Wrapper JAR not found in $WRAPPER_JAR"
  exit 1
fi

exec java -cp "$WRAPPER_JAR" -Dmaven.multiModuleProjectDirectory="$BASEDIR" org.apache.maven.wrapper.MavenWrapperMain "$@"
