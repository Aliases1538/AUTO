# Beyauto Tez Boshlanish Qo'llanmasi

## 🚀 1 Daqiqada Boshlanish

### Qadam 1: Loyihani Ochish
```bash
# Android Studio da oching:
File > Open > Beyauto
```

### Qadam 2: Gradle Sync
```
Gradle sync avtomatik boshlanadi
Kutib turing javaob ko'rish uchun
```

### Qadam 3: Emulator Ishga Tushirish
```
1. AVD Manager dan emulator tanlang
2. Start tugmasini bosing
3. Emulator ishga tushishini kutib uring
```

### Qadam 4: Ilovani Ishga Tushirish
```
Run > Run 'app'
YA
Shift + F10
```

## 📋 Checklist

- [ ] Android Studio o'rnatildi
- [ ] SDK API 24+ o'rnatildi
- [ ] Gradle sync tugallandi
- [ ] Emulator ishga tushdi
- [ ] Ilova ishga tushdi

## 🐛 Agar Xato Bo'lsa

### "Build Failed" Xatosi

```bash
# Quyidagini yuring:
1. Build > Clean Project
2. Build > Rebuild Project
```

### "Permission Denied" Xatosi

```bash
# Quyidagini yuring:
1. Emulator'ni qayta ishga tushiring
2. All Permissions ni grant qiling
```

### "Gradle Sync Failed"

```bash
# Quyidagini yuring:
1. File > Invalidate Caches / Restart
2. Restart tugmasini bosing
```

## 💻 Terminal Bilan

### Linux/Mac:
```bash
cd Beyauto
chmod +x build.sh
./build.sh
```

### Windows:
```bash
cd Beyauto
build.bat
```

## 📦 APK Yaratish

### Debug APK:
```bash
./gradlew assembleDebug
# Chiqish: app/build/outputs/apk/debug/app-debug.apk
```

### Release APK:
```bash
./gradlew assembleRelease
# Chiqish: app/build/outputs/apk/release/app-release.apk
```

## 🔗 Foydalanilgan Linklariya

- [Android Developer](https://developer.android.com/)
- [Kotlin](https://kotlinlang.org/)
- [Hilt Docs](https://dagger.dev/hilt/)

## ✅ Tayyor!

Beyauto ilovasi ishga tushdi!

📞 Agar savol bo'lsa: support@beyauto.com
