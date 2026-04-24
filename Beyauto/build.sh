#!/bin/bash

# Beyauto Build Script

echo "======================================"
echo "  Beyauto Android App Builder"
echo "======================================"
echo ""

# Check if Gradle wrapper exists
if [ ! -f "gradlew" ]; then
    echo "Error: gradlew file not found!"
    exit 1
fi

# Make gradlew executable
chmod +x gradlew

echo "Step 1: Cleaning project..."
./gradlew clean

echo ""
echo "Step 2: Building debug APK..."
./gradlew assembleDebug

echo ""
echo "Step 3: Building release APK..."
./gradlew assembleRelease

echo ""
echo "======================================"
echo "Build completed!"
echo "======================================"
echo ""
echo "Debug APK: app/build/outputs/apk/debug/app-debug.apk"
echo "Release APK: app/build/outputs/apk/release/app-release.apk"
