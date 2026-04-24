# ☁️ GitHub Actions bilan CLOUD-da APK Yaratish

## 🎯 MASALA
Java va Android Studio yo'q ❌

## ✅ YECHIM  
**GitHub** da cloud-da BEPUL APK yaratish!

---

## 📋 QADAM 1: GitHub Accounti

1. https://github.com/signup ga oching
2. Free account yarating
3. Email tasdiqlang

---

## 📋 QADAM 2: Repository Yaratish

1. https://github.com/new ga oching
2. Repository nomi: `beyauto`
3. "Create repository" bosing
4. **Shunga** ko'rsatilgan komandalarni copy qiling

---

## 📋 QADAM 3: Loyijani Upload Qilish

**Terminal/PowerShell:**

```powershell
cd "c:\Users\asadb\OneDrive\Ishchi stol\AUTO\Beyauto"

# Git init (birinchi marta)
git init
git config user.name "Your Name"
git config user.email "your.email@gmail.com"

# Barcha fayllarni add qiling
git add .

# Commit qiling
git commit -m "Initial commit: Beyauto Android App"

# Remote add qiling (GitHub-da ko'rsatilgan URL)
git remote add origin https://github.com/YOUR_USERNAME/beyauto.git

# Push qiling (GitHub-da)
git branch -M main
git push -u origin main
```

---

## 📋 QADAM 4: GitHub Actions Ishga Tushirish

1. GitHub-dagi repository oching
2. **Actions** tab-iga bosing
3. "Build Beyauto APK" workflow ko'rinishi kerak
4. **Green "▶️" bosing** - build boshlanadi
5. **Kutib uring** (3-5 minut)

---

## 📋 QADAM 5: APK Yuklab Olish

Build tugallangandan keyin:

1. **Artifacts** bo'limiga oching
2. `beyauto-debug` yoki `beyauto-release` ni bosing
3. **APK yuklanadi!** ✅

---

## 🎯 NATIJA

```
✅ app/build/outputs/apk/debug/app-debug.apk
✅ app/build/outputs/apk/release/app-release.apk
```

Ikkita APK faylini yuklab olasiz!

---

## 🔄 KEYINGI MARTA

Har safar kod o'zgartirilganda:

```bash
git add .
git commit -m "Feature: updated..."
git push origin main
```

**Avtomatik APK yaratiladi!** ⚡

---

## ⚡ TEZROQ: GitHub Desktop Bilan

Agar terminal qiyin bo'lsa:

1. **GitHub Desktop yuklab oling**: https://desktop.github.com/
2. Repository clone qiling
3. Fayllarni add qiling (drag-drop)
4. "Commit" qiling
5. "Push" qiling

**Web-dan** APK yuklab olasiz!

---

## 🆘 SHUNGA QOLSA

Agar GitHub Actions ishlamasa:

### **Plan B: Gitpod (Browser-da code editor + build)**

```
https://gitpod.io/#https://github.com/YOUR_USERNAME/beyauto
```

1. URL o'zingizni GitHub URL bilan almashtiring
2. Browser-da VS Code ochiladi
3. Terminal: `./gradlew assembleDebug`
4. **APK tayyorlanadi!** 📱

---

## 🚀 JUDA TEZROQ: Online IDE

### **Replit.com** (eng oson)
1. https://replit.com ga oching
2. Import GitHub repository
3. Terminal: `./gradlew assembleDebug`
4. APK tayyorlanadi

---

## 💡 CHORA TAVSIYALARI

| Usul | Vaqt | Qiyinchilik | Narx |
|------|------|-----------|------|
| GitHub Actions | 3 min | ⭐ Oson | 🆓 Bepul |
| Docker | 2 min | ⭐⭐ O'rta | 🆓 Bepul |
| Gitpod | 5 min | ⭐ Oson | 🆓 Bepul |
| Replit | 5 min | ⭐ Oson | 🆓 Bepul |

---

## ✅ TAYYORLIGI

Beyauto loyija **hammasi tayyor**! Shunchaki GitHub-ga yuklab oling va APK yaratiladi! 🚀

---

**Vaqt: 10 minut**
**Narx: 🆓 Bepul**
**Qiyinchilik: ⭐ Oson**

**Yo'q ehtiyoj:**
- ❌ Java
- ❌ Android Studio
- ❌ Android SDK
- ❌ Kompyuterning kuchi

**Hammasi cloud-da!** ☁️
