# 💉 HiltApp - Dependency Injection Demo

> **A simple Android application demonstrating the core concepts of Dependency Injection (DI) using Google's Hilt. It showcases how to decouple components and manage dependencies efficiently.**

---

---

## 🚀 Features

- 🧠 **Hilt Implementation:** Demonstrates the use of `@HiltAndroidApp`, `@AndroidEntryPoint`, and `@Inject`.
- 🏗️ **MVVM Ready:** Built with a Repository pattern, ready to be expanded into a full MVVM architecture.
- 💉 **Constructor Injection:** Shows how Hilt automatically provides instances of classes.
- 📱 **Simple UI:** A clean interface to display data provided via dependency injection.

---

## 🎨 Tech Stack

- **Language:** [Kotlin](https://kotlinlang.org/)
- **Dependency Injection:** [Hilt](https://developer.android.com/training/dependency-injection/hilt-android)
- **UI:** Android XML Views (AppCompat)
- **Tooling:** KSP (Kotlin Symbol Processing)

---

## 🏗️ Project Structure

```
com.surajvanshsv.hiltapp/
├── MyApplication.kt        # The Hilt Container (Chef's Kitchen)
├── GreetingRepository.kt   # The Dependency (The Recipe)
└── MainActivity.kt         # The Entry Point (The Customer)
```

---

## 🧠 How it Works (The Chef Analogy)

This app uses a "Restaurant" analogy to explain Dependency Injection:

1.  **`MyApplication` (The Chef):** Annotated with `@HiltAndroidApp`, it acts as the master chef who manages the kitchen and knows all the recipes.
2.  **`GreetingRepository` (The Recipe):** Annotated with `@Inject constructor()`, this tells the Chef exactly how to create this specific dish.
3.  **`MainActivity` (The Customer):** Annotated with `@AndroidEntryPoint`, it simply asks for a dish using `@Inject`. It doesn't care how the food is cooked; it just receives it ready-to-use!

---

## ⚙️ Installation & Run

1. **Clone this repo:**

```bash
git clone https://github.com/surajpsk12/HiltApp.git
cd HiltApp
```

2. **Open in Android Studio.**

3. **Sync Gradle:** Ensure KSP and Hilt dependencies are correctly loaded.

4. **Run the app on an emulator or physical device.**

---

## 🤝 Contribution

Pull requests are welcome! For major changes, please open an issue first to discuss what you would like to change or improve.

---

## 📜 License

MIT © 2025 [Suraj Kumar](https://github.com/surajpsk12)

📬 **Connect with Me**

*   **Suraj Kumar**
*   **Email**: [sk658139@gmail.com](mailto:sk658139@gmail.com)
*   **LinkedIn**: [linkedin.com/in/surajvansh12](https://www.linkedin.com/in/surajvansh12/)
*   **GitHub**: [github.com/surajpsk12](https://github.com/surajpsk12)
