@echo off
REM Beyauto Build Script for Windows

echo ======================================
echo   Beyauto Android App Builder
echo ======================================
echo.

REM Check if gradlew.bat exists
if not exist "gradlew.bat" (
    echo Error: gradlew.bat file not found!
    exit /b 1
)

echo Step 1: Cleaning project...
call gradlew.bat clean

echo.
echo Step 2: Building debug APK...
call gradlew.bat assembleDebug

echo.
echo Step 3: Building release APK...
call gradlew.bat assembleRelease

echo.
echo ======================================
echo Build completed!
echo ======================================
echo.
echo Debug APK: app\build\outputs\apk\debug\app-debug.apk
echo Release APK: app\build\outputs\apk\release\app-release.apk
