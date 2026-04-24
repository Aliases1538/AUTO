# Loyiya Arxitekturasi - Beyauto

## 🏗️ Arxitektura Modeli

Beyauto MVVM + Clean Architecture bo'yicha qurilgan:

```
┌─────────────────────────────────┐
│        UI Layer (MVVM)           │
│  Activities, ViewModels, Views   │
└──────────────┬──────────────────┘
               │
┌──────────────▼──────────────────┐
│      Domain Layer                │
│  Use Cases, Models, Repositories │
└──────────────┬──────────────────┘
               │
┌──────────────▼──────────────────┐
│      Data Layer                  │
│  Managers, Services, DataSources │
└─────────────────────────────────┘
```

## 📦 Qatlam Tasviri

### 1. **UI Layer (Taqdimot Qatlami)**

#### Activities
- **MainActivity**: Asosiy ekran - Bluetooth, Media, Calls boshqaruvi
- **SplashActivity**: Splash ekran - Ilovaning brending

#### ViewModels
- **MainViewModel**: Asosiy logikani boshqarish
  - Bluetooth state boshqaruvi
  - Media player kontrol
  - Qo'ng'iroq xabarlar

#### Views/Layouts
- `activity_main.xml` - Asosiy ekran layout
- `activity_splash.xml` - Splash ekran layout

### 2. **Domain Layer (Domen Qatlami)**

#### Models
```kotlin
data class Track(
    val id: String,
    val title: String,
    val artist: String,
    val album: String,
    val duration: Long,
    val filePath: String
)

data class Contact(
    val id: String,
    val name: String,
    val phoneNumber: String
)

data class BluetoothDeviceInfo(
    val address: String,
    val name: String,
    val isConnected: Boolean
)
```

#### Managers (Use Cases)
- **TextToSpeechManager**: O'zbek tilida ovoz chiqarish
  - `speak(text)`: Matn o'qish
  - `speakIncomingCall(callerName)`: Qo'ng'iroq aytish

### 3. **Data Layer (Ma'lumot Qatlami)**

#### Managers
- **BluetoothManager**: Bluetooth boshqaruvi
  - `initialize()`: Bluetooth tizimini ishga tushirish
  - `getPairedDevices()`: Bog'langan qurilmalarni olish
  - `connectDevice()`: Qurilmaga ulanish
  - `toggle()`: Bluetooth yoq/o'chirish

- **MediaManager**: Musiqa pleyer
  - `play()`: Musiqani qo'yish
  - `pause()`: Musiqani to'xtatish
  - `next()`: Keyingi qo'shiq
  - `previous()`: Oldingi qo'shiq
  - `setVolume()`: Ovoz darajasini o'rnatish

#### Services
- **BluetoothService**: Fonning Bluetooth operatsiyalari
- **MediaService**: Fonning media operatsiyalari
- **CallHandlerService**: Qo'ng'iroq boshqaruvi

#### Broadcast Receivers
- **BluetoothReceiver**: Bluetooth hodisalari
  - `ACTION_STATE_CHANGED`
  - `ACTION_ACL_CONNECTED`
  - `ACTION_ACL_DISCONNECTED`

- **CallReceiver**: Qo'ng'iroq hodisalari
  - `PHONE_STATE_CHANGED`

#### Utilities
- **PreferencesManager**: Sozlanmalar saqlash
- **ViewBindingUtils**: View binding yordamchi

## 🔄 Data Flow

```
User Action (Tugma bosish)
        │
        ▼
    ViewModel
        │
    ┌───┴────┬─────────┐
    │        │         │
    ▼        ▼         ▼
BluetoothM MediaM CallM
    │        │         │
    └───┬────┴─────────┘
        │
        ▼
    State Updated
        │
        ▼
    UI Refreshed
```

## 🔀 StateFlow Pattern

ViewModel ma'lumotlarni StateFlow orqali UI ga uzatadi:

```kotlin
// ViewModel
private val _bluetoothState = MutableStateFlow("Uzilgan")
val bluetoothState: StateFlow<String> = _bluetoothState

// View
lifecycleScope.launch {
    viewModel.bluetoothState.collect { state ->
        tvStatus.text = state
    }
}
```

## 🎯 Dependency Injection (Hilt)

```kotlin
@Module
@InstallIn(SingletonComponent::class)
object AppModule {
    @Provides
    @Singleton
    fun provideBluetoothManager(): BluetoothManager {
        return BluetoothManager()
    }
}

// Usage
@AndroidEntryPoint
class MainActivity : AppCompatActivity() {
    @Inject
    lateinit var bluetoothManager: BluetoothManager
}
```

## 🔐 Permission Handling

```
Runtime Permissions Request
        │
        ▼
ActivityCompat.requestPermissions()
        │
        ▼
onRequestPermissionsResult()
        │
    ┌───┴───┐
    │       │
    ▼       ▼
Granted Denied
    │       │
    ▼       ▼
 Init   Show Error
```

## 🔊 Audio Path

```
User Commands
        │
        ▼
MediaManager.play()
        │
        ▼
MediaPlayer.start()
        │
        ▼
Output Stream (Bluetooth)
        │
        ▼
Bluetooth Speaker
```

## 📞 Call Flow

```
Incoming Call
        │
        ▼
CallReceiver.onReceive()
        │
        ▼
Get Contact Info
        │
        ▼
TextToSpeechManager.speak()
        │
        ▼
Uzbek TTS Output
        │
        ▼
Accept/Reject UI
```

## 🔋 Lifecycle Management

### MainActivity Lifecycle

```
onCreate()
    │
    ├─► setContentView()
    ├─► requestPermissions()
    ├─► setupUI()
    ├─► setupObservers()
    └─► initializeBluetooth()
        │
        ▼
onStart() ◄─── User Interaction ──► onResume()
        │
        ▼
onPause() ◄─── User Leaves ──► onStop()
        │
        ▼
onDestroy()
    │
    └─► cleanup()
```

## 🎨 UI Components Hierarchy

```
ActivityMain (ScrollView)
├── Header Section
│   ├── tvStatus (Title)
│   └── tvBluetoothStatus (Status)
├── Bluetooth Section
│   ├── btnBluetooth
│   └── btnSelectDevice
├── Media Player Section
│   ├── tvNowPlaying
│   ├── Media Controls (4 buttons)
│   └── Volume Controls
├── Calls Section
│   └── Call UI
└── Settings Section
    └── btnSettings
```

## 🧵 Coroutines Usage

```kotlin
lifecycleScope.launch {
    // Main Thread
    viewModel.bluetoothState.collect { state ->
        // Update UI
    }
}

// OR for background work
viewModelScope.launch(Dispatchers.IO) {
    // Background work
}
```

## 📊 State Management

```
State Classes:
├── BluetoothState (Connected/Disconnected/Connecting)
├── MediaState (Playing/Paused/Stopped)
├── CallState (Incoming/Accepted/Rejected)
└── PermissionState (Granted/Denied)
```

## 🔄 Threading

- **Main Thread**: UI updates
- **IO Thread**: File operations, Network calls
- **Default Thread**: Intensive computations

```kotlin
withContext(Dispatchers.Main) { /* Update UI */ }
withContext(Dispatchers.IO) { /* File ops */ }
withContext(Dispatchers.Default) { /* Heavy comp */ }
```

## 🛡️ Error Handling

```kotlin
try {
    mediaPlayer.play()
} catch (e: Exception) {
    Log.e("MediaError", e.message)
    _errorState.value = "Musiqa xatosi"
}
```

## 📱 Fragment Model (Kelajak)

```kotlin
// Kelajakda Fragment'larga o'tish:
- HomeFragment (Bluetooth + Media)
- CallsFragment (Qo'ng'iroqlar)
- SettingsFragment (Sozlamalar)
- HistoryFragment (Tarix)
```

## 🔐 Security

- Permissions properly requested
- No hardcoded sensitive data
- ProGuard rules configured
- Secure Bluetooth pairing only

---

**Arxitektura SOLID prinsipiy asosida qurilgan.**
