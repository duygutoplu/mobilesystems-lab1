# First Programs — Lab 1 (Android, Java)

- **Course:** Introduction to Mobile Systems
- **Lab number:** 1
- **Student:** Duygu Toplu
- **Student ID:** 57206

**Description:** An Android app (Java) that gathers the three introductory programs. The launcher screen shows "Hello World" centered, and the toolbar overflow menu opens the "Introduce Yourself" greeter (replies "Witaj &lt;name&gt;", or "Przedstaw się." when the field is blank) and the number guessing game over 1–10. The game is won only when the secret is guessed on the second valid attempt.

## Programs

- **Program 1 — Hello World** (`HelloActivity`, launcher): the text is centered horizontally and vertically and shown immediately on start; the other programs are opened from the overflow menu.
- **Program 2 — Introduce Yourself** (`GreetingActivity`): an `EditText`, a **Witaj** button and a result `TextView`. Non-empty input (trimmed) → `Witaj <name>`; empty → `Przedstaw się.`.
- **Program 3 — Guessing Game** (`GuessGameActivity`): a secret integer in 1..10 drawn with `Math.random()`. Feedback is `Value too small` / `Value too large`; the game ends only on a correct **2nd** attempt (`Correct — achieved on the 2nd attempt`). A correct guess on attempt 1 or ≥3 shows `Correct, but not on the 2nd attempt. Try again.` and starts a new round. Invalid input (`Please enter an integer number.` / `Number must be in range 1..10.`) never counts as an attempt.

## Build & run

```bash
./gradlew assembleDebug
# APK: app/build/outputs/apk/debug/app-debug.apk
```

compileSdk/targetSdk 36, minSdk 26, Java 11, AGP 8.11, Gradle 8.14.3. Only AndroidX AppCompat is used.
