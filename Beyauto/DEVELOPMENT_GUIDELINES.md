# Beyauto Development Guidelines

## 🎯 Code Style Guide

### Naming Conventions

```kotlin
// Classes: PascalCase
class MainActivity
class BluetoothManager

// Functions/Methods: camelCase
fun playMedia()
fun connectToDevice(deviceAddress: String)

// Properties: camelCase
val isConnected = true
var currentTrack = ""

// Constants: UPPER_SNAKE_CASE
const val MAX_VOLUME = 100
const val DEFAULT_DEVICE_NAME = "Car Audio"

// Parameters: camelCase
fun connect(deviceAddress: String, timeout: Int)

// Package names: lowercase
package com.acadbei.beyauto
```

### File Organization

```kotlin
// Order in file:
1. Package statement
2. Imports
3. Class declaration
4. Constants (companion object)
5. Properties
6. Constructor
7. Lifecycle methods
8. Public methods
9. Private methods
10. Nested classes
```

### Formatting Rules

#### Line Length
- Maximum: 120 characters
- Preferred: 100 characters

#### Indentation
- 4 spaces (not tabs)
- Continuation: 8 spaces

#### Spacing
```kotlin
// Around operators
val result = a + b

// After keywords
if (condition) { }
for (item in list) { }

// In function parameters
fun method(param1: String, param2: Int)
```

## 🏗️ Architecture Patterns

### MVVM Structure

```kotlin
// View (Activity)
@AndroidEntryPoint
class MainActivity : AppCompatActivity() {
    private val viewModel: MainViewModel by viewModels()
    
    override fun onCreate(savedInstanceState: Bundle?) {
        setupObservers()
    }
}

// ViewModel
@HiltViewModel
class MainViewModel @Inject constructor(
    private val manager: DataManager
) : ViewModel() {
    private val _state = MutableStateFlow("")
    val state: StateFlow<String> = _state
}

// Model/Manager
@Singleton
class DataManager @Inject constructor() {
    fun fetchData() { }
}
```

### Dependency Injection

```kotlin
// Module
@Module
@InstallIn(SingletonComponent::class)
object AppModule {
    @Provides
    @Singleton
    fun provideManager(): Manager = Manager()
}

// Usage
@HiltViewModel
class MyViewModel @Inject constructor(
    private val manager: Manager
) : ViewModel()
```

## 📱 Fragment Pattern

```kotlin
@AndroidEntryPoint
class MyFragment : Fragment() {
    private val viewModel: MyViewModel by viewModels()
    
    override fun onCreateView(
        inflater: LayoutInflater,
        container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View {
        return binding.root
    }
}
```

## 🔄 StateFlow Pattern

```kotlin
// Emit values
private val _state = MutableStateFlow("initial")
val state: StateFlow<String> = _state

fun updateState(newValue: String) {
    _state.value = newValue
}

// Collect in UI
lifecycleScope.launch {
    viewModel.state.collect { value ->
        updateUI(value)
    }
}
```

## 🧵 Coroutines Usage

```kotlin
// In ViewModel
fun loadData() {
    viewModelScope.launch {
        try {
            val data = withContext(Dispatchers.IO) {
                // Fetch data
            }
            _state.value = data
        } catch (e: Exception) {
            _state.value = "Error: ${e.message}"
        }
    }
}

// In Fragment/Activity
lifecycleScope.launch {
    viewModel.state.collect { state ->
        // Update UI
    }
}
```

## 📝 Documentation

### KDoc Comments

```kotlin
/**
 * Connects to Bluetooth device.
 *
 * @param address Device MAC address
 * @param timeout Connection timeout in milliseconds
 * @return true if connected, false otherwise
 *
 * @throws BluetoothException if connection fails
 */
fun connect(address: String, timeout: Long): Boolean {
    // Implementation
}
```

### Code Comments

```kotlin
// Use for complex logic
// Only comment WHY, not WHAT

// Good:
// We retry 3 times because devices sometimes have temporary issues
for (i in 0..2) {
    if (attemptConnection()) break
}

// Bad:
// Loop 3 times
for (i in 0..2) {
    attemptConnection()
}
```

## ✅ Testing Guidelines

### Unit Test Template

```kotlin
class MainViewModelTest {
    private lateinit var viewModel: MainViewModel
    private val manager: Manager = mockk()
    
    @Before
    fun setup() {
        viewModel = MainViewModel(manager)
    }
    
    @Test
    fun testPlayMedia() {
        viewModel.playMedia()
        // Assert
    }
}
```

### Instrumented Test Template

```kotlin
@RunWith(AndroidJUnit4::class)
class MainActivityTest {
    @get:Rule
    val activityRule = ActivityScenarioRule(MainActivity::class.java)
    
    @Test
    fun testUILoads() {
        onView(withId(R.id.btnPlay)).check(matches(isDisplayed()))
    }
}
```

## 🐛 Error Handling

### Try-Catch Pattern

```kotlin
try {
    val result = risky Operation()
    return result
} catch (e: SpecificException) {
    Logger.e("Operation failed", e)
    throw CustomException("Friendly message", e)
} finally {
    cleanup()
}
```

### Result Pattern

```kotlin
sealed class Result<T> {
    data class Success<T>(val data: T) : Result<T>()
    data class Error<T>(val exception: Exception) : Result<T>()
    class Loading<T> : Result<T>()
}
```

## 🚨 Common Mistakes to Avoid

```kotlin
// ❌ WRONG: Memory leak with listeners
lifecycle.addObserver(listener)

// ✅ CORRECT: Lifecycle-aware
lifecycleScope.launch {
    viewModel.state.collect { }
}

// ❌ WRONG: Blocking main thread
Thread.sleep(1000)

// ✅ CORRECT: Use coroutines
delay(1000)

// ❌ WRONG: Hardcoded strings
val message = "Error occurred"

// ✅ CORRECT: Use resources
val message = getString(R.string.error_message)

// ❌ WRONG: Uninitialized properties
private var manager: Manager

// ✅ CORRECT: Lazy or injected
@Inject
private lateinit var manager: Manager
```

## 🔐 Security Best Practices

```kotlin
// ❌ Don't hardcode sensitive data
const val API_KEY = "secret123"

// ✅ Store in BuildConfig or encrypted storage
BuildConfig.API_KEY

// ✅ Or use ProGuard to hide
-keep class com.example.SecretManager { *; }
```

## 📊 Performance Tips

```kotlin
// ❌ Avoid: Creating objects in loops
for (i in 0..1000) {
    val list = ArrayList<String>()
}

// ✅ Reuse objects
val list = ArrayList<String>(1000)
for (i in 0..1000) {
    list.add(i.toString())
}

// ❌ Avoid: Heavy operations on main thread
val data = loadLargeData() // 5 seconds

// ✅ Use background thread
viewModelScope.launch(Dispatchers.IO) {
    val data = loadLargeData()
}
```

## 🎨 UI Best Practices

```kotlin
// Update UI safely
lifecycleScope.launch {
    viewModel.state.collect { state ->
        binding.text.text = state
    }
}

// Use binding instead of findViewById
// binding.btnPlay.setOnClickListener { }

// Don't nest fragments too deeply
// Max 2-3 levels
```

## 📱 Permissions Handling

```kotlin
// Request multiple permissions
val permissions = arrayOf(
    Manifest.permission.BLUETOOTH,
    Manifest.permission.ACCESS_FINE_LOCATION
)

ActivityCompat.requestPermissions(this, permissions, REQUEST_CODE)

// Check permission
if (ActivityCompat.checkSelfPermission(
    this,
    Manifest.permission.BLUETOOTH
) == PackageManager.PERMISSION_GRANTED) {
    // Has permission
}
```

## 🔄 Versioning

```groovy
// Update version in build.gradle.kts
versionCode = 1      // Internal version
versionName = "1.0.0"  // User-facing version
```

## 📋 Checklist Before Commit

- [ ] Code compiles without errors
- [ ] Tests pass
- [ ] Code follows style guide
- [ ] No warnings in Android Lint
- [ ] Strings are externalized (no hardcoding)
- [ ] Comments added for complex logic
- [ ] No debug logging left
- [ ] Performance acceptable
- [ ] No memory leaks
- [ ] Proper error handling

---

**Last Updated**: April 2025
**Version**: 1.0
