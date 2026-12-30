#!/usr/bin/env bash
# Runs the demo and tests without Spring. Needs JDK 17+ and the SLF4J/Logback jars.
# Ubuntu: sudo apt install libslf4j-java liblogback-java
set -e
cd "$(dirname "$0")"
LIB=${LIB_DIR:-/usr/share/java}
CP="$LIB/slf4j-api.jar:$LIB/logback-classic.jar:$LIB/logback-core.jar"
rm -rf build && mkdir -p build output
P=src/main/java/com/example/orders
javac -d build -cp "$CP" $P/{CorrelationId,OrderRequest,OrderResult,PaymentGateway,SimulatedPaymentGateway,OrderProcessor,LoggingDemo}.java src/test/java/LoggingTests.java
cp src/main/resources/logback.xml build/
java -cp "build:$CP" com.example.orders.LoggingDemo > output/sample-log.txt
java -cp "build:$CP" LoggingTests | grep '^PASS' > output/test-output.txt
rm -rf build
