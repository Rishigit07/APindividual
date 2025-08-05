#!/bin/bash

echo "Testing JavaFX GUI..."
echo

echo "Compiling test GUI..."
mvn clean compile

if [ $? -ne 0 ]; then
    echo "Build failed!"
    exit 1
fi

echo "Running test GUI..."
mvn exec:java -Dexec.mainClass="com.studentregistration.TestGUI"
