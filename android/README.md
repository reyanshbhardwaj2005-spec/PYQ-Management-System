# 📱 PYQ Management System: Android App

**Search, read and download previous year question papers.**

![Java](https://img.shields.io/badge/Java-11-orange)
![Android](https://img.shields.io/badge/Android-7.0%2B-3DDC84)
![Retrofit](https://img.shields.io/badge/Retrofit-2.11-blue)

## ✨ Features

- 🔍 Filter by semester, branch, academic year and exam type
- 🖼️ Thumbnail previews of papers
- 📖 In-app PDF viewer with page counter
- ⬇️ Save papers to the Downloads folder

## 🛠️ Tech Stack

Java, XML layouts, Retrofit, Gson, RecyclerView, Material Components, Android PdfViewer, Gradle

## 📁 Structure

```
app/src/main/java/com/example/iiitquestionbank/
├── activity/     # Main activity
├── fragment/     # Home, results and PDF viewer screens
├── adapter/      # Paper list
├── api/          # Retrofit client and endpoints
├── repository/   # API access
├── model/        # Data classes
└── utils/        # Constants and helpers
```

## 🚀 Getting Started

1. Open the `android` folder in Android Studio and let Gradle sync.
2. Set the backend URL in `utils/Constants.java`:

```java
public static final String BASE_URL = "https://<your-service>.onrender.com/";
```

3. Run on a device or emulator with Android 7.0 (API 24) or newer.

### Testing with a local backend

Use your computer's IPv4 address, such as `http://192.168.1.9:8080/`, and set `android:usesCleartextTraffic="true"` in `AndroidManifest.xml`. Both devices must be on the same network. Set it back to `false` for release.

## 📦 Build an APK

```bash
./gradlew assembleDebug       # Windows: gradlew.bat assembleDebug
```

The APK is created in `app/build/outputs/apk/debug/`.
