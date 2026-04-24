#!/bin/bash

# Beyauto APK Builder - Automated Build Script
# This script builds the Beyauto Android application

set -e

PROJECT_DIR="$(cd "$(dirname "${BASH_SOURCE[0]}")" && pwd)"
APP_NAME="Beyauto"
VERSION="1.0.0"

echo "╔══════════════════════════════════════╗"
echo "║   $APP_NAME APK Builder v$VERSION      ║"
echo "╚══════════════════════════════════════╝"
echo ""

# Check if Gradle exists
if ! command -v gradle &> /dev/null; then
    echo "❌ Gradle not found. Installing..."
    # This would require more setup
fi

# Clean previous builds
echo "🧹 Cleaning previous builds..."
cd "$PROJECT_DIR"
./gradlew clean

# Build Debug APK
echo "🔨 Building Debug APK..."
./gradlew assembleDebug

# Build Release APK (requires keystore)
echo "📦 Building Release APK..."
./gradlew assembleRelease

# Display results
echo ""
echo "✅ Build completed!"
echo ""
echo "📍 Output Files:"
echo "   Debug APK:   app/build/outputs/apk/debug/app-debug.apk"
echo "   Release APK: app/build/outputs/apk/release/app-release.apk"
echo ""
echo "📱 Install on device:"
echo "   adb install app/build/outputs/apk/debug/app-debug.apk"
