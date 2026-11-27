# Visual Menu: Interactive Table Service

**Visual Menu** is a bilingual (English/Spanish) native Android application designed to transform the customer experience in restaurants and streamline kitchen and waitstaff operations.

> **Local prototype:** This app runs as a local prototype using Room Database. Data is stored on the device, and there is no remote synchronization between devices.

## Main Features

- **Interactive HD Menu:** Clear visualization of dishes with badges (*Bestseller*, *Recommended*, *Promo*) and allergy filters (*Gluten-Free*, *Vegetarian*).
- **Smart Upselling:** Suggestions designed to support cross-selling and improve the ordering experience.
- **Integrated Waiter Call:** Quick button to request attention, ask for the check, or get water and ice.
- **Admin Controls:** Manage dish availability and adjust demo prices from the owner panel. Dish status (Sold out / Available) and instant price updates apply within the local application.
- **Bilingual Interface:** English and Spanish, with settings for preferred language and currency.

## Tech Stack

- **Language:** Kotlin
- **UI:** Jetpack Compose (Material 3)
- **Persistence:** Room Database / Kotlin Coroutines
- **Architecture:** MVVM (Model-View-ViewModel)

## Run Locally

Requirements: a recent version of Android Studio, and an Android emulator or physical device.

1. Clone or download the repository.
2. Open the project in **Android Studio**.
3. Wait for Gradle to sync and download the Kotlin and Jetpack Compose dependencies.
4. Select an emulator or connected device and click **Run**.

Because the app uses Room Database, all data stays on the device where it runs.

## Screenshots

| Customer menu | Owner orders by table | Analytics and sales | Waiter requests |
| :---: | :---: | :---: | :---: |
| <img width="1080" height="2400" alt="Screenshot_20261127_172935" src="https://github.com/user-attachments/assets/356ca66b-a55f-4f38-bec4-30fd0e2aa15c" />
 | <img width="200" alt="Orders by table screen" src="https://github.com/user-attachments/assets/446dc387-cc5e-44c4-bf6e-c5d1f2184aa0" /> | <img width="200" alt="Analytics and sales screen" src="https://github.com/user-attachments/assets/cfbf8f68-11b4-4f49-aa39-cba6559134e1" /> | <img width="200" alt="Waiter requests screen" src="https://github.com/user-attachments/assets/4f104a75-2cc5-44c1-b393-69597477aab4" /> |

| Language and currency settings | Placing an order | Order sent confirmation |
| :---: | :---: | :---: |
| <img width="200" alt="Settings screen with preferred language and currency" src="https://github.com/user-attachments/assets/c5f9e61b-d4c0-41fd-967d-c0fd089fbd25" /> | <img width="200" alt="Customer placing an order" src="https://github.com/user-attachments/assets/28c7fd6a-ea59-4cf4-a80f-02fee171d6b4" /> | <img width="200" alt="Confirmation message that the order was sent" src="https://github.com/user-attachments/assets/263ef707-1a39-436c-a6e4-712bf5929fe8" /> |

This project is a portfolio prototype and uses demo restaurant data. It is not connected to a production ordering or payment system.
