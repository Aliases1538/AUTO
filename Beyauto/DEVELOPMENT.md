# Beyauto Development Setup Guide

## 🔧 Rivojlantiruvchi Muhiti (Development Environment)

### System Requirements
- Windows 10/11, macOS 10.15+, or Linux (Ubuntu 18.04+)
- 8GB RAM (16GB recommended)
- SSD with 10GB free space
- Java 17 or later

### Software Installation

#### 1. Java Development Kit (JDK)

**Windows:**
```bash
# Download from oracle.com
# OR use Chocolatey:
choco install openjdk
```

**macOS:**
```bash
brew install openjdk@17
```

**Linux (Ubuntu):**
```bash
sudo apt-get update
sudo apt-get install openjdk-17-jdk
```

#### 2. Android Studio

1. Download from [developer.android.com](https://developer.android.com/studio)
2. Run installer
3. Follow setup wizard
4. Select "Standard Installation"
5. Configure Android SDK

#### 3. Android SDK

In Android Studio:
- Tools → SDK Manager
- Platforms tab → Install API 34
- SDK Tools tab → Install:
  - Android SDK Command-line Tools
  - Android Emulator
  - Android SDK Platform-Tools

#### 4. Git (Optional but Recommended)

```bash
# Windows
choco install git

# macOS
brew install git

# Linux
sudo apt-get install git
```

### Project Setup

```bash
# 1. Clone repository
git clone https://github.com/user/beyauto.git
cd Beyauto

# 2. Make build scripts executable (Linux/Mac)
chmod +x gradlew
chmod +x build.sh

# 3. Android Studio
File → Open → Select Beyauto folder

# 4. Wait for Gradle sync
# 5. Configure Android Emulator (optional)
```

### Emulator Setup

1. Android Studio → Virtual Device Manager
2. Create Virtual Device:
   - Device: Pixel 4a (5G)
   - API Level: 34
   - RAM: 2GB
   - Storage: 800MB
3. Name it "Android14" or similar
4. Click Play to launch

### IDE Configuration

#### Kotlin Compiler Settings
- File → Settings → Languages & Frameworks → Kotlin Compiler
- Target JVM version: 17
- Language version: 1.9

#### Code Style
- File → Settings → Editor → Code Style → Kotlin
- Follow conventions

#### Run Configurations
- Run → Edit Configurations
- Add Android App configuration
- Module: app
- Launch: Default

## 🚀 First Run

```bash
# 1. Start emulator
# 2. Verify device connected
adb devices

# 3. Run app
./gradlew installDebug
# OR
Shift + F10 in Android Studio
```

## 🔍 Debugging

### Android Studio Debugger

1. Set breakpoints (click line number)
2. Run → Debug 'app'
3. Step through code:
   - Step Over (F10)
   - Step Into (F11)
   - Step Out (Shift+F11)
   - Continue (F9)

### Logcat

View application logs:
```
View → Tool Windows → Logcat
```

Filter logs:
```
Tag: Beyauto
Level: Debug
```

### ADB Commands

```bash
# List connected devices
adb devices

# View logs
adb logcat

# Install APK
adb install app-debug.apk

# Uninstall app
adb uninstall com.acadbei.beyauto

# Shell access
adb shell
```

## 📦 Building

### Debug Build

```bash
./gradlew assembleDebug
# Output: app/build/outputs/apk/debug/app-debug.apk
```

### Release Build

```bash
./gradlew assembleRelease
# Output: app/build/outputs/apk/release/app-release.apk
```

### Clean Build

```bash
./gradlew clean build
```

## ✅ Testing

```bash
# Unit tests
./gradlew test

# Instrumented tests
./gradlew connectedAndroidTest

# Code coverage
./gradlew jacocoTestReport
```

## 🎨 Code Style

### Kotlin Conventions

```kotlin
// Class naming: PascalCase
class MainActivity { }

// Function naming: camelCase
fun playMusic() { }

// Constants: UPPER_SNAKE_CASE
const val MAX_VOLUME = 100

// Variable naming: camelCase
val isConnected = true
var currentTrack = "..."
```

### Formatting

Use Android Studio formatting:
- Code → Reformat Code (Ctrl+Alt+L)
- Code → Optimize Imports (Ctrl+Alt+O)

## 🔒 Signing Release APK

### Create Keystore

```bash
keytool -genkey -v -keystore beyauto.keystore \
  -keyalg RSA -keysize 2048 \
  -validity 10000 \
  -alias beyauto
```

### Create key.properties

```properties
storeFile=../beyauto.keystore
storePassword=YOUR_PASSWORD
keyAlias=beyauto
keyPassword=YOUR_PASSWORD
```

### Add to build.gradle.kts

```kotlin
signingConfigs {
    release {
        val keystoreProperties = Properties()
        keystoreProperties.load(File("key.properties").inputStream())
        
        storeFile = file(keystoreProperties["storeFile"] as String)
        storePassword = keystoreProperties["storePassword"] as String
        keyAlias = keystoreProperties["keyAlias"] as String
        keyPassword = keystoreProperties["keyPassword"] as String
    }
}
```

## 📝 Useful Commands

```bash
# Build and run
./gradlew installDebug
adb shell am start -n com.acadbei.beyauto/.ui.MainActivity

# Stop app
adb shell am force-stop com.acadbei.beyauto

# Clear app data
adb shell pm clear com.acadbei.beyauto

# Monitor app performance
adb shell dumpsys meminfo com.acadbei.beyauto

# View device info
adb shell getprop
```

## 🐛 Troubleshooting

### "Gradle not found"
```bash
# Run from project root with wrapper:
./gradlew build  # Linux/Mac
gradlew.bat build  # Windows
```

### "Emulator not starting"
```bash
# Update emulator
Android Studio → SDK Manager → SDK Tools → Android Emulator

# Or launch manually
emulator -avd Android14 -wipe-data
```

### "Build failed: compilation error"
```bash
# Clean and rebuild
./gradlew clean build
```

### "Device not recognized"
```bash
# Check USB drivers
adb drivers update

# Restart adb daemon
adb kill-server
adb start-server
```

## 📚 Resources

- [Android Developer Guide](https://developer.android.com/)
- [Kotlin Documentation](https://kotlinlang.org/docs/)
- [Android Architecture](https://developer.android.com/topic/architecture)
- [Gradle Documentation](https://gradle.org/learn-and-explore/documentation/)

## 🎯 Development Workflow

1. Create feature branch: `git checkout -b feature/feature-name`
2. Make changes and test locally
3. Commit changes: `git commit -m "Add feature"`
4. Push to repository: `git push origin feature/feature-name`
5. Create pull request for review

## ✨ Best Practices

- Always work on separate branches
- Write clean, documented code
- Test thoroughly before committing
- Follow Kotlin style guide
- Use meaningful commit messages
- Keep commits small and focused

---

**Happy coding!** 🚀
