#!/usr/bin/env bash
# Needs JDK 17+
set -e
cd "$(dirname "$0")"
mkdir -p output
javac -d build src/*.java
java -cp build Main > output/output.txt
java -cp build Tests > output/test-output.txt
rm -rf build
