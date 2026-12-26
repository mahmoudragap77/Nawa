# Nawa | نواة

> \*\*A small seed… a big impact.\*\*  
> نواة صغيرة… أثر كبير

Nawa is an Arabic-first (RTL) Android app for a **fictional charity**. People can browse the charity's projects, follow funding goals and make a donation from their phone.

> ⚠️ \*\*Portfolio project.\*\* Nawa is a made-up charity. All projects, numbers and texts are \*\*demo data\*\*, payments are \*\*mocked\*\*, no real money is collected, and the app is not published on Google Play.

<!--
Add screenshots here once the UI is final, for example:

<p align="center">
  <img src="docs/screenshots/home.png" width="22%" />
  <img src="docs/screenshots/projects.png" width="22%" />
  <img src="docs/screenshots/details.png" width="22%" />
  <img src="docs/screenshots/donate.png" width="22%" />
</p>

\---

## ✨ Features

* **Splash screen** with the Android 12+ SplashScreen API.
* **Home:** featured project loaded live from Firestore, category grid, impact stats, charity info and call / WhatsApp contact options.
* **Projects:** list with category filter, funding progress for goal-based projects, and loading / empty / error states with retry.
* **Project details:** loaded by id through its own `ViewModel`, amount selector, donation breakdown and a donate bar.
* **Donation sheet:** monthly or one-time toggle, quick and custom amounts, anonymous switch, payment methods, copy-the-number helper and a receipt flow (Photo Picker → uploading → sent). Upload and payment are simulated.
* **My Impact:** donation summary, filters, confirmed / pending status.
* **Notifications:** grouped into today and earlier, with an empty state.
* **More and About:** charity info, settings rows and contact options.
* **Light and dark themes**, Arabic and English strings.

\---

## 🏗️ Architecture

The app follows a unidirectional data flow with a Route / Screen split.

```mermaid
flowchart LR
    subgraph UI\["UI layer (Jetpack Compose)"]
        Route\["Route composable<br/>(owns state \& side effects)"]
        Screen\["Screen composable<br/>(stateless, previewable)"]
    end
    VM\["ViewModel<br/>StateFlow\&lt;UiState\&gt;"]
    Repo\["Repository interface"]
    Fire\["Firebase implementation<br/>(Firestore snapshot Flow)"]
    Fake\["Fake implementation"]

    Route --> Screen
    Route --> VM
    VM --> Repo
    Repo --> Fire
    Repo --> Fake
```

* **Route / Screen split:** a `Route` collects the `ViewModel` state and handles side effects (context, launchers). The `Screen` is a pure function of its state, so it can be previewed and tested easily.
* **Repository pattern:** ViewModels depend on interfaces. Projects come from Firestore; donations and notifications still use fake sources that can be swapped without touching the UI.
* **Live data:** Firestore snapshot listeners are wrapped in `callbackFlow`, so the UI updates when a document changes.
* **UI states:** shared loading, empty and error views, and every list screen supports retry.
* **Derive, don't store:** totals, counts and filtered lists are computed from the source list.
* **Dependency injection:** Hilt, including assisted injection for ViewModels that take a navigation argument.
* **Planned:** a Domain layer with use cases (see the roadmap).

### Project structure

```
com.nawa.nawa
├── NawaApp.kt               # @HiltAndroidApp
├── MainActivity.kt          # @AndroidEntryPoint → splash + NawaTheme + AppNav
├── navigation/              # NavDisplay, back handling, bottom tabs, destination keys
├── screens/                 # Each screen as a Route and a Screen
├── components/              # Reusable composables (cards, sheets, state views...)
├── data/                    # Models and sample data
│   └── remote/              # DTOs and mappers (Firestore document → model)
├── repository/              # Interfaces and implementations (Firebase, Fake)
├── di/                      # Hilt modules
└── ui/                      # ViewModels, UI states and the theme
```

\---

## 🛠️ Tech stack

|||
|-|-|
|Language|Kotlin|
|UI|Jetpack Compose, Material 3|
|Navigation|Navigation 3 (`NavKey`, `NavDisplay`)|
|Async|Coroutines and Flow|
|DI|Hilt|
|Backend|Firebase Cloud Firestore|
|Splash|AndroidX `core-splashscreen`|
|Build|Gradle Kotlin DSL with a version catalog|
|Min / target SDK|30 / 37|

\---

## 🔥 Firebase setup

`google-services.json` is **not** committed. To run the app you need your own Firebase project:

1. Create a Firebase project and add an Android app with the package name `com.nawa.nawa`.
2. Download `google-services.json` and put it in the `app/` folder.
3. Enable **Cloud Firestore** and create a `projects` collection.
4. Publish these rules (public read, no client writes):

```
rules\_version = '2';
service cloud.firestore {
  match /databases/{database}/documents {
    match /projects/{doc} {
      allow read: if true;
      allow write: if false;
    }
  }
}
```

### `projects` document schema

|Field|Type|Notes|
|-|-|-|
|`title`|string|Project name|
|`description`|string|Long description|
|`tagline`|string|Optional short line|
|`categoryId`|number|Matches the category grid ids|
|`type`|string|`Monthly`, `Seasonal` or `FundingGoal`|
|`raised`|number|Optional, goal-based projects|
|`goal`|number|Optional, goal-based projects|
|`endDate`|string|Optional, seasonal projects|
|`beneficiariesPercent`|number|Defaults to `0.9`|

The document id becomes the project id in the app.

\---

## ▶️ Getting started

1. Clone the repository.
2. Add your own `google-services.json` to `app/` (see **Firebase setup**).
3. Open the project in the latest **Android Studio**.
4. Sync Gradle and run on an emulator or a device (Android 11+).

\---

## 🗺️ Roadmap

* \[x] Theme, Arabic font, light and dark colors
* \[x] Home, Projects, Project details, Donation sheet, My Impact
* \[x] Notifications, More and About screens
* \[x] Loading, empty and error states
* \[x] Dependency injection (Hilt) and splash screen
* \[x] Firestore: projects list, details and the featured project
* \[ ] Domain layer with use cases
* \[ ] Unit tests and CI
* \[ ] Donations in Firestore with anonymous authentication
* \[ ] Mock payment gateway behind an interface
* \[ ] Push notifications (FCM)
* \[ ] Screenshots and a short demo video

### Known limitations

* Payments and the receipt upload are simulated.
* Impact stats, notifications and donations still use fake data.
* Project images are bundled drawables.

\---

## 📖 More

* [Development log](docs/DEVELOPMENT_LOG.md): how the app was built, phase by phase.

