# My Garden Calendar

An Android mobile application built with **Kotlin** designed to help gardening enthusiasts track and learn about essential care instructions for various home-grown fruit trees and plants.

## 📱 Platform
* **Android** (Developed using Kotlin and Android Studio)

## 🎯 Requirements Demonstration

This application fully demonstrates and satisfies the specific assignment criteria as detailed below:

### Basic Requirements
1. **Have at least one screen:** * This app features **two distinct screens** (`MainActivity` and `DetailActivity`) to provide a structured user experience.
2. **Be interactive with the user:** * The app actively responds to user inputs. When a user taps on any specific plant button (e.g., Lemon Tree, Orange Tree, Fig Tree, Berry Bush), the app processes the input and dynamically displays the corresponding customized care outputs.

### Additional Requirements Met
* **Incorporate two or more screens:** * The application implements a standard multi-screen architecture. It utilizes Android `Intent` mechanics to pass specific data bundles (`PLANT_NAME`) from the home catalog screen (`MainActivity`) to the dynamic information display screen (`DetailActivity`).

---

## 🛠️ App Architecture & Features

### 1. Main Screen (`MainActivity`)
* Displays a curated catalog of popular fruit trees and garden plants (Lemon, Orange, Fig, and Berry) using interactive, styled components.
* Handles user click events and packages contextual data to pass on to the next view.

### 2. Care Detail Screen (`DetailActivity`)
* Dynamically extracts data passed from the main screen using `intent.getStringExtra`.
* Implements a type-safe `when` conditional block to fetch matching titles and professional watering/care guidelines.
* Renders the information inside a clean, modern card layout utilizing an isolated `LinearLayout` container for better visual hierarchy.

---

## 🚀 How to Run the App

1. Open **Android Studio**.
2. Clone or import this project into your workspace.
3. Ensure you have an Android Virtual Device (AVD) configured (e.g., **Pixel 8**).
4. Click the green **Run (▶)** button at the top toolbar to build and deploy the app to the emulator.
5. Tap on any plant card to navigate between screens and view the dynamic care guidelines.