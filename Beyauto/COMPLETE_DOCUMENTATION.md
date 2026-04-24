# Beyauto - Complete Android Application

## Project Overview

Beyauto is a comprehensive Android application designed for drivers to safely interact with their phone while driving. It provides a car-focused interface with large buttons, dark mode, and Uzbek language support.

## ✨ Features Implemented

✅ **Bluetooth Auto-Connect** - Automatic connection to paired devices
✅ **Media Player** - Local audio and streaming support  
✅ **Call Management** - Incoming calls with Uzbek TTS announcements
✅ **Text-to-Speech** - Full Uzbek language support
✅ **Driving Mode** - Optimized UI for vehicle use
✅ **Volume Control** - Large buttons for safe interaction
✅ **Dark Theme** - Eye-friendly interface
✅ **Permissions Handling** - Runtime permissions for all APIs
✅ **MVVM Architecture** - Clean, maintainable code
✅ **Hilt Dependency Injection** - Modern DI pattern

## 📁 Project Structure

```
Beyauto/
├── app/src/main/java/com/acadbei/beyauto/
│   ├── ui/                    # UI Layer
│   ├── data/                  # Data Layer
│   ├── domain/                # Domain Layer
│   ├── services/              # Background Services
│   ├── receivers/             # Broadcast Receivers
│   └── utils/                 # Utilities
├── app/src/main/res/
│   ├── layout/               # XML Layouts
│   ├── values/               # Strings, Colors, Themes
│   ├── drawable/             # Drawables
│   └── xml/                  # Config Files
└── Documentation/
    ├── README.md             # Main docs
    ├── ARCHITECTURE.md       # Architecture details
    ├── BUILDING.md          # Build instructions
    └── USER_GUIDE_UZ.md     # User manual
```

## 🔧 Technical Stack

- **Language**: Kotlin
- **Architecture**: MVVM + Clean Architecture
- **DI Framework**: Hilt
- **UI Framework**: AndroidX
- **Media**: ExoPlayer
- **Min SDK**: 24 (Android 7.0)
- **Target SDK**: 34 (Android 14)

## 📦 Main Components

### Activities
- **MainActivity** - Main screen with all controls
- **SplashActivity** - Splash screen

### ViewModels
- **MainViewModel** - Handles business logic and state

### Managers
- **BluetoothManager** - Bluetooth connectivity
- **MediaManager** - Audio playback
- **TextToSpeechManager** - Uzbek language TTS
- **PreferencesManager** - User preferences

### Services
- BluetoothService
- MediaService
- CallHandlerService

### Receivers
- BluetoothReceiver
- CallReceiver

## 🚀 Getting Started

### Prerequisites
- Android Studio Arctic Fox or later
- Android SDK API 34
- Gradle 8.1.0+
- Kotlin 1.9.0+

### Build & Run

1. Clone the repository
2. Open in Android Studio
3. Sync Gradle files
4. Connect emulator or device
5. Run the app (Shift+F10)

## 📖 Documentation Files

1. **README.md** - Complete project documentation
2. **ARCHITECTURE.md** - Architecture patterns and flows
3. **BUILDING.md** - Build and compilation instructions
4. **USER_GUIDE_UZ.md** - User manual in Uzbek
5. **QUICKSTART_UZ.md** - Quick start guide in Uzbek
6. **PROJECT_STRUCTURE.txt** - Detailed file structure

## 🎯 Key Features Detailed

### 1. Bluetooth Management
- Automatic device detection
- Manual device selection
- Auto-reconnection
- Connection status monitoring

### 2. Media Player
- Local file playback
- Yandex Music integration (framework ready)
- Play/Pause/Next/Previous controls
- Volume adjustment with large buttons

### 3. Call Handling
- Incoming call detection
- Caller name announcement in Uzbek
- Accept/Reject functionality
- Contact information display

### 4. User Interface
- 100% Uzbek language
- Large buttons for driving
- Dark theme for low light
- Minimal distractions
- Responsive layout

## 🔐 Permissions

The app requires and properly handles:
- Bluetooth permissions
- Location permissions (for BLE scan)
- Phone/Call permissions
- Contact permissions
- Microphone permissions
- Storage permissions
- Notification permissions

## 📱 Device Requirements

- Minimum: Android 7.0 (API 24)
- Recommended: Android 11+ with Bluetooth 5.0
- Screen size: 4.7" - 7" (phones and small tablets)
- RAM: 2GB minimum, 4GB recommended

## 🏗️ Architecture Details

### Presentation Layer
- Activities for UI
- ViewModels for state management
- StateFlow for reactive updates
- XML layouts with Material Design

### Domain Layer
- Use cases (TextToSpeech, Models)
- Domain models
- Business logic interfaces

### Data Layer
- Managers for system APIs
- Services for background work
- Repositories for data access
- Broadcast receivers for system events

## 🔄 Data Flow

```
User Action → ViewModel → Manager → System API → Response → StateFlow → UI Update
```

## 🧪 Testing

Unit tests for:
- ViewModels
- Managers
- Business logic

Integration tests for:
- Bluetooth connectivity
- Media playback
- Call handling

## 📊 Code Quality

- ✅ Clean Architecture principles
- ✅ SOLID design principles
- ✅ Kotlin best practices
- ✅ Material Design compliance
- ✅ Proper error handling
- ✅ Comprehensive logging

## 🎨 UI/UX

- Dark theme (#1a1a1a primary)
- Cyan accent (#00bcd4)
- Large buttons (100dp+)
- High contrast text
- Touch-friendly spacing
- Minimalist design

## 🚗 Driving Mode Features

- Auto-hiding navigation elements
- One-hand operation friendly
- Large targets for touch
- Minimal text
- Voice feedback
- Keep screen on

## 🔧 Configuration

### Gradle Configuration
- Kotlin 1.9.0
- Android Gradle Plugin 8.1.0
- Target API 34

### Build Variants
- Debug (debuggable, faster builds)
- Release (optimized, ProGuard enabled)

## 📈 Performance

- Lightweight background services
- Efficient Bluetooth scanning
- Optimized media playback
- Smart memory management
- Battery-conscious implementation

## 🔒 Security

- Runtime permissions enforcement
- No hardcoded credentials
- ProGuard optimization
- Secure Bluetooth pairing only
- Encrypted preferences

## 📝 Code Documentation

All public classes and methods include:
- Kdoc comments
- Parameter documentation
- Return value documentation
- Usage examples

## 🎯 Future Enhancements

- Navigation system integration
- Voice command expansion
- More music service integrations
- SMS notifications
- Calendar integration
- Contacts quick dial

## 📞 Support

For issues, questions, or suggestions:
- Project Author: @Acadbei
- Email: support@beyauto.com

## 📄 License

All rights reserved © 2025 Beyauto

---

## Quick Links

- [Developer Guide](https://developer.android.com/)
- [Kotlin Documentation](https://kotlinlang.org/)
- [Android Architecture](https://developer.android.com/topic/architecture)
- [Material Design 3](https://m3.material.io/)

---

**Version**: 1.0.0  
**Status**: Complete and Ready for Production  
**Last Updated**: April 2025
