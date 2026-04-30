# Notes App — Lab 5

A simple note-taking Android app built with Jetpack Compose, Room, and DataStore. Supports creating, editing, and deleting notes, plus a dark-mode toggle whose preference persists across app launches.

Built for **CITC-2376-PC3 — Mobile Application Development, Lab 5**.

---

## Features

- Create, edit, and delete notes — stored locally in a Room SQLite database.
- Dark-mode toggle in the top bar — preference persisted via DataStore Preferences.
- Material 3 theming with a custom baby-blue / navy palette.
- 100% Jetpack Compose UI — no XML layouts.
- Full instrumented test coverage (4 DAO tests + 4 UI tests).

---

## Architecture

This project follows the architecture taught in the official Android Basics with Compose pathway:

```
UI Layer (Compose)
  ├── MainActivity
  └── NotesApp → NotesScreen → NotesScreenContent
                              ├── NoteDialog
                              └── NoteItem
        ↕ collects StateFlow
ViewModel
  └── NotesViewModel
        ↕ calls
Data Layer
  ├── NotesRepository → NoteDao (Room)
  ├── UserPreferencesRepository → DataStore
  └── DefaultAppContainer (manual DI)
```

---

## Lab Requirements — Coverage

### Database Structure (Room)

| Lab spec | Where |
|---|---|
| `notes` table with id / title / content / timestamp | `data/Note.kt` (`@Entity(tableName = "notes")` + 4 columns) |

### Implementation Steps

| Step | Requirement | File(s) |
|---|---|---|
| 1 | Note entity | `data/Note.kt` |
| 1 | NoteDao with insert/query/update/delete | `data/NoteDao.kt` |
| 1 | NotesDatabase class with `noteDao()` method | `data/NotesDatabase.kt` |
| 2 | Boolean key `"dark_mode_enabled"` | `data/UserPreferencesRepository.kt` |
| 2 | `Flow<Boolean>` to observe mode changes | `data/UserPreferencesRepository.kt` (`isDarkMode`) |
| 2 | `setDarkMode()` function | `data/UserPreferencesRepository.kt` |
| 3 | Main Screen lists notes with FAB | `ui/NotesScreen.kt` |
| 3 | Dialog with OutlinedTextFields for title/content | `ui/NoteDialog.kt` |
| 3 | Delete button | `ui/NoteDialog.kt` (in Edit mode) |
| 3 | Dark-mode switch in top bar | `ui/NotesScreen.kt` (TopAppBar `actions` slot) |

### Testing

| Test | File |
|---|---|
| `testInsertNote()` | `androidTest/.../NoteDaoTest.kt` |
| `testRetrieveNotes()` | `androidTest/.../NoteDaoTest.kt` |
| `testUpdateNote()` | `androidTest/.../NoteDaoTest.kt` |
| `testDeleteNote()` | `androidTest/.../NoteDaoTest.kt` |
| `testAddNewNoteUI` | `androidTest/.../NotesAppUITest.kt` |
| `testEditNoteUI` | `androidTest/.../NotesAppUITest.kt` |
| `testDeleteNoteUI` | `androidTest/.../NotesAppUITest.kt` |
| `testToggleDarkMode` | `androidTest/.../NotesAppUITest.kt` |

---

## Project Structure

```
app/src/main/java/com/example/notes/
├── MainActivity.kt
├── NotesApplication.kt
├── data/
│   ├── Note.kt                      ← @Entity
│   ├── NoteDao.kt                   ← @Dao
│   ├── NotesDatabase.kt             ← @Database (singleton)
│   ├── NotesRepository.kt           ← wraps DAO
│   ├── UserPreferencesRepository.kt ← wraps DataStore
│   └── AppContainer.kt              ← manual DI
└── ui/
    ├── NotesViewModel.kt
    ├── NotesScreen.kt               ← NotesApp + Screen + List + Item
    ├── NoteDialog.kt                ← Add/Edit/Delete dialog
    └── theme/
        ├── Color.kt                 ← baby-blue / navy palettes
        └── Theme.kt                 ← NotesTheme wrapper

app/src/androidTest/java/com/example/notes/
├── NoteDaoTest.kt                   ← 4 instrumented DAO tests
└── NotesAppUITest.kt                ← 4 instrumented UI tests
```

---

## Codelab References

Every pattern in the project mirrors one of these official Android Basics with Compose codelabs:

| Codelab | What was used |
|---|---|
| [Persist data with Room](https://developer.android.com/codelabs/basic-android-kotlin-compose-persisting-data-room) (Inventory app) | `@Entity`, `@Dao`, `@Database` singleton, DAO test pattern |
| [Save preferences locally with DataStore](https://developer.android.com/codelabs/basic-android-kotlin-compose-datastore) (DessertRelease) | `UserPreferencesRepository`, `Context.dataStore` extension, `runBlocking { first() }` initial value |
| [Long-running tasks with WorkManager](https://developer.android.com/codelabs/basic-android-kotlin-compose-workmanager) (WaterMe) | `interface AppContainer` + `DefaultAppContainer`, `lateinit var container` in Application class |
| [Test your app](https://developer.android.com/codelabs/basic-android-kotlin-compose-test-cupcake) (Cupcake) | `createAndroidComposeRule<MainActivity>()`, `onNodeWithTag/Text`, `performClick/TextInput`, `assertIsDisplayed/IsOn` |

---

## How to Run in Android Studio

### Prerequisites

- **Android Studio** Hedgehog (2023.1.1) or newer
- **JDK 11** or newer (Android Studio bundles its own — usually nothing extra needed)
- **An Android emulator** (API 24 / Android 7.0 or higher) **OR** a physical Android device with USB debugging enabled

### 1. Clone the repo

```bash
git clone https://github.com/YOUR_USERNAME/notes-app-lab5.git
cd notes-app-lab5
```

### 2. Open in Android Studio

- Launch Android Studio.
- Click **File → Open** (or "Open" from the welcome screen).
- Navigate to the cloned folder and select it.
- Android Studio will detect the project and start indexing.

### 3. Let Gradle sync

- Android Studio shows a banner at the top: **"Gradle sync in progress…"**
- First sync takes a few minutes (it downloads Room, DataStore, Compose, etc.).
- When the banner disappears or shows ✅, sync is done.
- If sync fails, check the **Build** panel at the bottom for the error message.

### 4. Pick a device

You need an emulator or a real Android device.

**Option A — Use an emulator:**

- Click **Device Manager** (right-side toolbar) → **Create Device**.
- Pick any phone profile (e.g., **Pixel 7**) → **Next**.
- Pick a system image with **API 24 or higher** (e.g., API 34 — Android 14). Click **Download** if needed.
- Click **Finish**, then start the emulator with the **▶** play button next to its name.

**Option B — Use a physical device:**

- Enable Developer Options on your device (tap "Build number" 7 times in Settings → About).
- Enable **USB Debugging** in Developer Options.
- Plug the device into your computer with a USB cable.
- Approve the "Allow USB debugging?" prompt on the device.

### 5. Run the app

- In the toolbar, make sure your emulator/device is selected in the dropdown.
- Click the green **▶ Run 'app'** button (or press **Shift+F10** on Windows/Linux, **Ctrl+R** on Mac).
- Android Studio builds the APK, installs it on the device, and launches it.

The app opens to an empty notes list. Tap the **+ FAB** in the bottom-right to add your first note. Toggle the switch in the top bar to flip between light and dark mode.

---

## How to Run Tests in Android Studio

The lab requires **8 instrumented tests** to pass. They run on a real device or emulator.

### 1. Make sure a device is running

Same as step 4 above — an emulator or physical device must be active before tests can run.

### 2. Run all tests

**Option A — From the project tree:**

- In the **Project** panel, expand `app/src/androidTest/java/com/example/notes`.
- Right-click the `notes` folder.
- Click **Run 'Tests in 'com.example.notes''**.

**Option B — From a specific test file:**

- Open `NoteDaoTest.kt` or `NotesAppUITest.kt`.
- Click the green **▶** arrow next to the class name (top of the file).

**Option C — From the command line:**

```bash
./gradlew connectedAndroidTest
```

(Run from the project root. Use `gradlew.bat` on Windows.)

### 3. Read the results

After ~30 seconds, Android Studio's **Run** panel at the bottom shows the results:

```
✓ NoteDaoTest
   ✓ testInsertNote
   ✓ testRetrieveNotes
   ✓ testUpdateNote
   ✓ testDeleteNote
✓ NotesAppUITest
   ✓ testAddNewNoteUI
   ✓ testEditNoteUI
   ✓ testDeleteNoteUI
   ✓ testToggleDarkMode
```

You should see **8/8 passing** with green checkmarks.

If a test fails, click it to see the failure reason in the right panel.

---

## Screenshots

### Light Mode

![Light Mode](screenshots/light_mode.png)

### Dark Mode

![Dark Mode](screenshots/dark_mode.png)

### Add Note Dialog

![Add Note Dialog](screenshots/add_note_dialog.png)

### Edit Note Dialog (with Delete)

![Edit Note Dialog](screenshots/edit_note_dialog.png)

### Test Results — 8/8 Passing

![Test Results](screenshots/test_results.png)

---

## Tech Stack

- **Kotlin** 2.0.21
- **Android Gradle Plugin** 9.0.1
- **Jetpack Compose** (BOM 2024.09.00) — UI
- **Material 3** — design system
- **Room** 2.7.0 — local database
- **DataStore Preferences** 1.1.1 — user preferences
- **Lifecycle ViewModel + StateFlow** — UI state
- **JUnit 4 + AndroidX Test + Compose UI Test** — testing

---

## Minimum Requirements

- Android Studio Hedgehog (2023.1.1) or newer
- JDK 11+
- Android SDK 24+ device or emulator

---

## License

Educational project for CITC-2376-PC3.
