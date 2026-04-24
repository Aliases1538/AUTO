# Docker bilan Beyauto APK yaratish

## 📋 KERAK BO'LGANLAR

Shunchaki **Docker** o'rnating:
- Windows: https://www.docker.com/products/docker-desktop
- Mac: https://www.docker.com/products/docker-desktop  
- Linux: `sudo apt-get install docker.io`

## 🚀 APK YARATISH (Bir komanda!)

**Windows PowerShell:**
```powershell
docker run --rm -v "C:\Users\asadb\OneDrive\Ishchi stol\AUTO\Beyauto:/workspace" -w /workspace gradle:8.1-jdk17 ./gradlew assembleDebug
```

**macOS/Linux:**
```bash
docker run --rm -v $(pwd):/workspace -w /workspace gradle:8.1-jdk17 ./gradlew assembleDebug
```

## ⏳ KUTISH

- Birinchi marta: 5-10 minut (Docker image yuklanadi)
- Keyin: 2-3 minut

## ✅ TAYYOR!

APK joylashishi:
```
app/build/outputs/apk/debug/app-debug.apk
```

## 📱 QURILMAGA O'RNATISH

```bash
docker run --rm -v /path/to/beyauto:/workspace -w /workspace android:latest adb install app/build/outputs/apk/debug/app-debug.apk
```

---

Bu ishlamasa, **GitHub Actions** bilan cloud-da yaratamiz! 😊
