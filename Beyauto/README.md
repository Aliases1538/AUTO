# Beyauto - Xavfsiz Haydash Ilovasi

## 📱 Loyiha Tavsifi

**Beyauto** — haydovchilar uchun maxsus ishlab chiqilgan Android ilova bo'lib, rulda xavfsiz va qulay tarzda telefon funksiyalaridan foydalanish imkonini beradi. Ilova Apple CarPlay va Android Auto tizimlariga o'xshash bo'lib, quyidagi asosiy xususiyatlarga ega:

- 🔵 Bluetooth avtomatik ulanish
- 🎵 Musiqa pleyer (lokal fayllar va Yandex Music integratsiyasi)
- 📞 Qo'ng'iroqlar boshqarish va Caller ID
- 🗣️ Uzbek tilida Text-to-Speech
- 🚗 Haydash rejimi (Driving Mode) - katta tugmalar, qorong'i interfeys
- 🔊 Ovoz boshqaruvi
- 🔐 Barcha zarur ruxsatlar

## ⚙️ Texnik Talablar

- **Platforma**: Android API 24+
- **Til**: Kotlin
- **Arxitektura**: MVVM + Clean Architecture
- **DI Framework**: Hilt
- **Media**: ExoPlayer
- **Build Tool**: Gradle 8.1.0
- **Target SDK**: 34

## 📁 Loyiya Strukturasi

```
Beyauto/
├── app/
│   ├── src/main/
│   │   ├── java/com/acadbei/beyauto/
│   │   │   ├── ui/               # UI Layer (Activities, ViewModels)
│   │   │   │   ├── MainActivity.kt
│   │   │   │   ├── SplashActivity.kt
│   │   │   │   └── viewmodel/
│   │   │   │       └── MainViewModel.kt
│   │   │   ├── data/             # Data Layer (Managers, Repositories)
│   │   │   │   ├── BluetoothManager.kt
│   │   │   │   ├── MediaManager.kt
│   │   │   │   └── AppModule.kt
│   │   │   ├── domain/           # Domain Layer (Use Cases)
│   │   │   │   └── TextToSpeechManager.kt
│   │   │   ├── services/         # Android Services
│   │   │   │   ├── BluetoothService.kt
│   │   │   │   ├── MediaService.kt
│   │   │   │   └── CallHandlerService.kt
│   │   │   ├── receivers/        # Broadcast Receivers
│   │   │   │   ├── BluetoothReceiver.kt
│   │   │   │   └── CallReceiver.kt
│   │   │   ├── utils/            # Utility Classes
│   │   │   ├── databinding/      # View Binding Classes
│   │   │   └── BeyautoApp.kt     # Application Class
│   │   ├── res/
│   │   │   ├── layout/           # XML Layouts
│   │   │   ├── values/           # Strings, Colors, Themes
│   │   │   ├── drawable/         # Drawables
│   │   │   └── xml/              # Network configs
│   │   └── AndroidManifest.xml
│   ├── build.gradle.kts
│   └── proguard-rules.pro
├── build.gradle.kts
├── settings.gradle.kts
└── README.md
```

## 🚀 Asosiy Xususiyatlar

### 1. 🔵 Bluetooth Avtomatik Ulanish
- Ilova ishga tushganda oldindan tanlangan Bluetooth qurilmaga avtomatik ulanadi
- Agar Bluetooth o'chiq bo'lsa, ilova uni avtomatik yoqishga ruxsat so'raydi
- Bir nechta qurilma bo'lsa, foydalanuvchi asosiy qurilmani belgilab qo'yadi

### 2. 🎵 Media Player
- **Mahalliy audio fayllar** - cihazda saqlangan musiqani putkul
- **Yandex Music integratsiyasi** - streaming xizmatiga ulanish
- **Butonlar**: Play/Pause, Next, Previous
- **Katta tugmalar** - rulda foydalanish uchun oson
- **Ovoz boshqaruvi** - qayta ishlatiladi Bluetooth orqali

### 3. 📞 Qo'ng'iroqlar
- **Kiruvchi qo'ng'iroq** - kontakt nomi yoki raqam O'zbek tilida ovoz chiqarib aytiladi
- **Qabul/Rad etish** - katta tugmalar bilan
- **Bluetooth orqali** - qo'ng'iroqni ilovadan turib boshqarish

### 4. 🗣️ Uzbek Tilida Text-to-Speech
- Kontakt nomlari va raqamlar O'zbek tilida aytiladi
- "Akmal qo'ng'iroq qilmoqda" kabi xabarlar

### 5. 🚗 Haydash Rejimi (Driving Mode)
- **Katta tugmalar** - oson bosish
- **Qorong'i interfeys** - ko'z zarari kam
- **Minimal chalg'ituvchi elementlar** - xavfsiz haydash
- **Ekran o'chib qolmasligi** - app ochiq turganda ekran yonib turadi

## 📦 Bog'liqliklar (Dependencies)

```kotlin
// Core
- androidx.core:core-ktx:1.12.0
- androidx.appcompat:appcompat:1.6.1
- com.google.android.material:material:1.11.0

// Lifecycle & MVVM
- androidx.lifecycle:lifecycle-runtime-ktx:2.7.0
- androidx.lifecycle:lifecycle-viewmodel-ktx:2.7.0

// Coroutines
- org.jetbrains.kotlinx:kotlinx-coroutines-android:1.7.3

// DI
- com.google.dagger:hilt-android:2.48

// Media
- androidx.media3:media3-exoplayer:1.2.0

// Bluetooth & Preferences
- androidx.bluetooth:bluetooth:1.1.0
- androidx.preference:preference-ktx:1.2.1
```

## 🔐 Ruxsatlar

Ilova quyidagi ruxsatlarni talab qiladi:

```xml
<!-- Bluetooth -->
<uses-permission android:name="android.permission.BLUETOOTH" />
<uses-permission android:name="android.permission.BLUETOOTH_ADMIN" />
<uses-permission android:name="android.permission.BLUETOOTH_CONNECT" />
<uses-permission android:name="android.permission.BLUETOOTH_SCAN" />

<!-- Location -->
<uses-permission android:name="android.permission.ACCESS_FINE_LOCATION" />

<!-- Phone & Contacts -->
<uses-permission android:name="android.permission.READ_PHONE_STATE" />
<uses-permission android:name="android.permission.CALL_PHONE" />
<uses-permission android:name="android.permission.READ_CONTACTS" />
<uses-permission android:name="android.permission.ANSWER_PHONE_CALLS" />

<!-- Audio -->
<uses-permission android:name="android.permission.RECORD_AUDIO" />
<uses-permission android:name="android.permission.MODIFY_AUDIO_SETTINGS" />

<!-- Storage & Notifications -->
<uses-permission android:name="android.permission.READ_EXTERNAL_STORAGE" />
<uses-permission android:name="android.permission.POST_NOTIFICATIONS" />
```

## 🛠️ Loyihani O'rnatish va Ishga Tushirish

### 1. Loyihani Klon Qiling
```bash
git clone <repository-url>
cd Beyauto
```

### 2. Android Studio bilan Oching
- Android Studio-da `File > Open > Beyauto` ni tanlang

### 3. Gradle Sync Qiling
- Gradle faillarni download qilish uchun kutib turing

### 4. Emulator yoki Cihazni Ulanish
- Android emulator ishga tushiring yoki real qurilmani ulanish

### 5. Ilova Ishga Tushiring
- `Run > Run 'app'` ni bosing yoki Shift+F10 ni bosing

## 📝 Asosiy Kod Qismlari

### MainActivity - Asosiy Ekran
```kotlin
@AndroidEntryPoint
class MainActivity : AppCompatActivity() {
    private val viewModel: MainViewModel by viewModels()
    // Bluetooth, Media, Calls boshqaruvi
}
```

### BluetoothManager - Bluetooth Ulanish
```kotlin
class BluetoothManager {
    fun initialize(context: Context, callback: (String) -> Unit)
    fun getPairedDevices(): List<BluetoothDevice>
    fun connectDevice(device: BluetoothDevice)
    fun toggle()
}
```

### MediaManager - Musiqa Pleyer
```kotlin
class MediaManager {
    fun play()
    fun pause()
    fun next()
    fun previous()
    fun setVolume(volume: Int)
}
```

### TextToSpeechManager - Ovoz Chiqarish
```kotlin
class TextToSpeechManager {
    fun speak(text: String)
    fun speakIncomingCall(callerName: String)
}
```

## 🎨 Dizayn

- **Rang Sxemasi**: Qorong'i tema (dark mode)
- **Asosiy rang**: #1a1a1a (Qorong'i qora)
- **Ikkinchi rang**: #00bcd4 (Tur rang)
- **Tugmalar**: Katta (100dp x 100dp+)
- **Shrift**: Material Design
- **Ikonlar**: Material Icons

## 🧪 Test Qilish

1. **Bluetooth Test**:
   - Bluetooth qurilmani ulanish
   - Avtomatik ulanish tekshirish

2. **Media Player Test**:
   - Mahalliy fayllarni qo'yish
   - Turlari: Play, Pause, Next, Previous

3. **Calls Test**:
   - Qo'ng'iroq qabul qilish
   - Kontakt nomi chiqish

4. **Permissions Test**:
   - Barcha ruxsatlarni berish
   - Ruxsatlar o'chirilsa, ilova xavfsiz ishlashi

## 📱 Versiya Ma'lumotlari

- **Versiya**: 1.0.0
- **Muallif**: @Acadbei
- **Min SDK**: 24 (Android 7.0)
- **Target SDK**: 34 (Android 14)

## 🔗 Foydalanilgan Resurslar

- [Android Developer Documentation](https://developer.android.com/)
- [Kotlin Documentation](https://kotlinlang.org/docs/)
- [Hilt Dependency Injection](https://dagger.dev/hilt/)
- [Material Design 3](https://m3.material.io/)
- [ExoPlayer](https://exoplayer.dev/)

## 📄 Litsenziya

Barcha huquqlar "Beyauto" loyihaning egasiga tegishli.

---

**Muallif**: @Acadbei  
**Yaratilgan**: 2024  
**Oxirgi Yangilash**: 2025
