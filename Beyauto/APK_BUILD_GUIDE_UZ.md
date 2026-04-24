# 📱 BEYAUTO APK YARATISH - STEP BY STEP

## 🚀 Eng Tez Usul (5 MINUT)

### 1️⃣ Android Studio Oching
- Download: https://developer.android.com/studio
- O'rnating va oching

### 2️⃣ Loyijani Oching
```
File → Open → c:\Users\asadb\OneDrive\Ishchi stol\AUTO\Beyauto
```

### 3️⃣ Gradle Sync
- Android Studio avtomatik "Gradle sync" qiladi
- Pastda "Gradle Build" ko'rinishi kutib turing
- ≈ 3-5 minut

### 4️⃣ APK Yaratish
```
Build → Build Bundle(s)/APK(s) → Build APK(s)
```

### 5️⃣ Kuting & Tayyor! ✨
```
Android Studio da: Build > Build APK(s)
Chiqish: app/build/outputs/apk/debug/app-debug.apk
```

---

## 🔧 TERMINAL USULI

Agar Android Studio o'rnatilgan bo'lsa:

### Windows (PowerShell):
```powershell
cd "c:\Users\asadb\OneDrive\Ishchi stol\AUTO\Beyauto"
.\gradlew.bat assembleDebug
```

### macOS/Linux:
```bash
cd Beyauto
./gradlew assembleDebug
```

**Chiqish**: `app/build/outputs/apk/debug/app-debug.apk`

---

## ✅ KERAK BO'LGANLAR

| Nomi | Link | Vaqt |
|------|------|------|
| Java JDK 17+ | https://www.oracle.com/java/technologies/downloads/ | 10 min |
| Android Studio | https://developer.android.com/studio | 15 min |
| Android SDK 34 | Auto (AS) | 20 min |

**Jami vaqt: ~45 minut (Birinchi marta)**

---

## 📤 APK NI QURILMAGA O'RNATISH

### Qo'lda (USB):
```
1. Android qurilmani USB bilan kompyuterga ulanish
2. USB debug mode yoqish
3. Terminal oching:
```

#### Windows:
```powershell
adb install app/build/outputs/apk/debug/app-debug.apk
```

#### macOS/Linux:
```bash
adb install app/build/outputs/apk/debug/app-debug.apk
```

### Emulator bilan:
```
Android Studio Virtual Device Manager:
1. AVD Manager oching
2. "Play" tugmasini bosing
3. Emulator ishga tushsa, install qiling
```

---

## 🎯 RELEASE APK (Google Play uchun)

### 1. Keystore Yaratish
```bash
keytool -genkey -v -keystore beyauto.keystore \
  -keyalg RSA -keysize 2048 \
  -validity 10000 \
  -alias beyauto
```

### 2. key.properties Yaratish
```properties
storeFile=beyauto.keystore
storePassword=YOUR_PASSWORD
keyAlias=beyauto
keyPassword=YOUR_PASSWORD
```

### 3. build.gradle.kts Tahrirlash
```kotlin
signingConfigs {
    release {
        val keystoreFile = file("../beyauto.keystore")
        val keystoreProperties = Properties()
        keystoreProperties.load(keystoreFile.inputStream())
        
        storeFile = keystoreFile
        storePassword = keystoreProperties["storePassword"] as String
        keyAlias = keystoreProperties["keyAlias"] as String
        keyPassword = keystoreProperties["keyPassword"] as String
    }
}
```

### 4. Build Qiling
```bash
./gradlew assembleRelease
```

---

## 🐛 MASALALAR VA YECHIMLAR

### ❌ "java: command not found"
```
✅ Yechim: Java JDK ni o'rnating
https://www.oracle.com/java/technologies/downloads/
```

### ❌ "Gradle not found"
```
✅ Yechim: Android Studio dagi build qo'llaning
YOKI: Manual Gradle yuklab oling
```

### ❌ "SDK not found"
```
✅ Yechim: Android Studio → SDK Manager
API 34 ni o'rnating
```

### ❌ "Build Failed"
```
✅ Yechim:
1. Build > Clean Project
2. Build > Rebuild Project
```

### ❌ "Emulator xatosi"
```
✅ Yechim:
1. Emulator o'chirish
2. AVD Manager → Delete
3. Create New Device
4. Start
```

---

## 📍 APK JOYLASHUVLARI

Muvaffaqiyatli build shundan keyin:

### Debug APK:
```
app/build/outputs/apk/debug/app-debug.apk
```

### Release APK:
```
app/build/outputs/apk/release/app-release.apk
```

---

## ✨ TAYYORLIGI

Beyauto loyija to'liq tayyor! Shunchaki Android Studio o'rnating va build qiling. 🚀

---

**Vaqt**: ~45 min (birinchi marta)
**Qiyinchilik**: ⭐ (Oson)
**Natija**: 📱 Tayyor APK!
