# Beyauto Application

## Build Instructions

### Prerequisites
- Android Studio Arctic Fox or later
- Android SDK API 34
- Gradle 8.1.0 or later
- Kotlin 1.9.0 or later

### Building the Project

1. Clone the repository
2. Open in Android Studio
3. Sync Gradle files
4. Build the project using:
   ```
   ./gradlew build
   ```

### Creating APK

To generate the APK file:

```bash
./gradlew assembleRelease
```

The APK will be generated at: `app/build/outputs/apk/release/app-release.apk`

### Running Tests

```bash
./gradlew test
```

### Clean Build

```bash
./gradlew clean build
```

## Supported Devices

- Android 7.0 (API 24) and above
- Android 14 (API 34) latest

## Permissions Required

The app requires the following permissions (requested at runtime):
- Bluetooth
- Location (for Bluetooth scanning)
- Phone State
- Contacts
- Microphone
- External Storage
- Notifications

## Features Documentation

### Bluetooth Connectivity
- Automatic connection to paired devices
- Manual device selection
- Auto-reconnection on app restart

### Media Player
- Local audio file playback
- Yandex Music integration
- Volume control
- Playback controls (Play, Pause, Next, Previous)

### Call Management
- Incoming call detection
- Caller ID with Uzbek TTS
- Call acceptance/rejection

### Text-to-Speech
- Uzbek language support
- Caller name pronunciation
- System notifications

## Development

### Project Structure
- **MVVM Architecture**: Separation of concerns
- **Hilt Dependency Injection**: Simplified DI
- **Coroutines**: Asynchronous operations
- **StateFlow**: Reactive UI updates

### Key Managers
1. **BluetoothManager**: Handles Bluetooth operations
2. **MediaManager**: Manages audio playback
3. **TextToSpeechManager**: Text-to-speech functionality
4. **PreferencesManager**: User preferences storage

## Troubleshooting

### Bluetooth Connection Issues
- Enable Bluetooth on device
- Pair device manually first
- Restart the app

### Permission Issues
- Grant all permissions when prompted
- Check app settings > Permissions

### Media Playback Issues
- Ensure audio files are in supported format (MP3, OGG, WAV, etc.)
- Check file accessibility

## Contributing

Contributions are welcome! Please follow the code style and architecture patterns used in the project.

## License

Copyright © 2025 Beyauto. All rights reserved.

Author: @Acadbei
