#!/bin/bash

echo "Starting Student Course Registration System..."
echo

# Check if Maven is installed
if ! command -v mvn &> /dev/null; then
    echo "Maven is not installed or not in PATH"
    echo "Please install Maven first"
    exit 1
fi

echo "Cleaning and compiling project..."
mvn clean compile

if [ $? -ne 0 ]; then
    echo "Build failed!"
    exit 1
fi

echo "Running application..."
mvn javafx:run
