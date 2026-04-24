<!-- Beyauto Application - GitHub/README Templates -->

# Beyauto 🚗

> **Haydovchilar uchun xavfsiz Android ilova**  
> *Safe Android Application for Drivers*

[![Android API Level](https://img.shields.io/badge/API-24%2B-brightgreen)](https://developer.android.com/)
[![Language](https://img.shields.io/badge/Language-Kotlin-purple)](https://kotlinlang.org/)
[![License](https://img.shields.io/badge/License-Proprietary-red)](LICENSE)
[![Version](https://img.shields.io/badge/Version-1.0.0-blue)](VERSION)

## 🎯 Maqsad (Purpose)

Beyauto - haydovchilar uchun maxsus ishlab chiqilgan Android ilova bo'lib, rulda xavfsiz va qulay tarzda telefon funksiyalaridan foydalanish imkonini beradi.

## ✨ Asosiy Xususiyatlar (Features)

- 🔵 **Bluetooth Avtomatik Ulanish** - Avtomatik ulana olish
- 🎵 **Musiqa Pleyer** - Lokal va streaming musiqa
- 📞 **Qo'ng'iroq Boshqaruvi** - Uzbek tilida ovoz chiqarish
- 🚗 **Haydash Rejimi** - Katta tugmalar, qorong'i interfeys
- 🔊 **Ovoz Boshqaruvi** - Katta tugmalar bilan
- 🌙 **Dark Theme** - Ko'z zarari kam
- 🗣️ **Text-to-Speech** - Uzbek tilida

## 📋 Tez Boshlash (Quick Start)

### Talablar (Requirements)

```
- Android Studio Arctic Fox or later
- Android SDK API 24+
- Gradle 8.1.0+
- 2GB RAM minimum
```

### O'rnatish (Installation)

```bash
git clone https://github.com/yourusername/beyauto.git
cd Beyauto

# Android Studio da oching
```

### Ishga Tushirish (Running)

```
1. Android Studio -> File -> Open -> Beyauto
2. Gradle sync kutib uring
3. Run > Run 'app' (Shift+F10)
```

## 📁 Loyiya Tuzilishi (Project Structure)

```
Beyauto/
├── app/
│   ├── src/main/
│   │   ├── java/com/acadbei/beyauto/
│   │   │   ├── ui/          # UI Layer
│   │   │   ├── data/        # Data Layer
│   │   │   ├── domain/      # Domain Layer
│   │   │   └── utils/       # Utilities
│   │   ├── res/             # Resources
│   │   └── AndroidManifest.xml
│   └── build.gradle.kts
├── build.gradle.kts
└── README.md
```

## 🏗️ Arxitektura (Architecture)

```
MVVM + Clean Architecture
├── Presentation Layer (Activities, ViewModels)
├── Domain Layer (Use Cases, Models)
└── Data Layer (Managers, Services)
```

## 🔐 Ruxsatlar (Permissions)

- Bluetooth
- Location
- Phone/Call
- Contacts
- Microphone
- Storage
- Notifications

## 📦 Bog'liqliklar (Dependencies)

```kotlin
- androidx.core:core-ktx:1.12.0
- androidx.lifecycle:lifecycle-runtime-ktx:2.7.0
- com.google.dagger:hilt-android:2.48
- androidx.media3:media3-exoplayer:1.2.0
```

## 🎨 Dizayn (Design)

- **Asosiy rang**: #1a1a1a
- **Ikkinchi rang**: #00bcd4
- **Tema**: Material Design 3
- **Til**: 100% Uzbek

## 🧪 Test Qilish (Testing)

```bash
./gradlew test
```

## 📱 Qo'llab-Quvvatlanadigan Qurilmalar (Supported Devices)

- Android 7.0 (API 24) - Android 14 (API 34)
- Telefon va kichik planshetlar

## 🚀 Build va Release

### Debug Build

```bash
./gradlew assembleDebug
# Chiqish: app/build/outputs/apk/debug/app-debug.apk
```

### Release Build

```bash
./gradlew assembleRelease
# Chiqish: app/build/outputs/apk/release/app-release.apk
```

## 📖 Dokumentatsiya (Documentation)

- [README.md](README.md) - Asosiy dokumentatsiya
- [ARCHITECTURE.md](ARCHITECTURE.md) - Arxitektura tafsiloti
- [BUILDING.md](BUILDING.md) - Build ko'rsatmalari
- [USER_GUIDE_UZ.md](USER_GUIDE_UZ.md) - Foydalanuvchi qo'llanmasi
- [QUICKSTART_UZ.md](QUICKSTART_UZ.md) - Tez boshlanish

## 🔧 Texnik Tafsilotlar (Technical Details)

| Parametr | Qiymat |
|----------|--------|
| Til | Kotlin |
| Arkitektura | MVVM + Clean |
| Min SDK | 24 |
| Target SDK | 34 |
| Gradle | 8.1.0 |
| Kotlin | 1.9.0 |

## 🐛 Xatolarni Xabar Qilish (Report Issues)

Issues bo'lsa, iltimos:

1. GitHub Issues ochib, muammoni tavsiflab bering
2. Xato kodini va stack trace'ni biriktiring
3. Qo'shimcha ma'lumotlarni taqdim eting

## 🤝 Hissa Qo'shish (Contributing)

Hissa qo'shishni istaganlaringiz uchun:

1. Fork loyijani
2. Feature branch yarating
3. Pull request oching

## 📞 Aloqa (Contact)

- **Muallif**: @Acadbei
- **Email**: support@beyauto.com
- **GitHub**: [yourusername](https://github.com/yourusername)

## 📄 Litsenziya (License)

Copyright © 2025 Beyauto. Barcha huquqlar saqlanib qolgan.

## 🙏 Rahmat (Thanks)

- Android Community
- Open Source Contributors
- Material Design Team

---

**Versiya**: 1.0.0  
**Yaratilgan**: 2024  
**Oxirgi Yangilash**: April 2025

**Beyautoga xush kelibsiz!** 🚗✨
