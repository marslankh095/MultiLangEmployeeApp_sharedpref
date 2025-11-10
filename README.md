![Preview](1.PNG)


# MultiLangEmployeeApp 🇬🇧🇵🇰

An Android app built with **Kotlin** demonstrating full **localization support** (English & Urdu) with:
- SharedPreferences-based language persistence
- Multi-screen navigation (Main, Employee List, Language Selection)
- RecyclerView adapter
- BaseActivity locale handling

### 🧠 Features
- Add & view employees
- Change app language
- Language persists after restart

### 📱 Built With
- Kotlin
- Android View system (no Jetpack Compose)
- No external dependencies

### 🗣️ Supported Languages
- English (default)
- Urdu

**Demo Flow**
1. Launch app → English by default  
2. Go to Language screen → select Urdu  
3. App restarts → now in Urdu  
4. Selection saved permanently  
Basically:

Companion object → shared data (employeeList)
getString(R.string.*) → fetch localized text automatically
BaseActivity + currentLang → applies the chosen language across screens


We’ll make three key updates:
Add a SharedPref helper
Update BaseActivity to read from it
Update LanguageActivity to save selected language
