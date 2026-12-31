# Login & Register UI — Android

[![CI](https://github.com/maXA1m/login-android/actions/workflows/ci.yml/badge.svg?branch=main)](https://github.com/maXA1m/login-android/actions/workflows/ci.yml)
[![License: MIT](https://img.shields.io/badge/License-MIT-blue.svg)](LICENSE)
![API](https://img.shields.io/badge/API-24%2B-brightgreen.svg)
![Java](https://img.shields.io/badge/Java-17-orange.svg)

An Android UI showcase implementing a bold two-tone **Login** and **Register** screen flow in Java with AndroidX and Material Components.

> **Design Credit:** This login & registration UI was built based on the [Login / Register](https://www.behance.net/gallery/43839993/Login-Register) concept on Behance.

## Features

- **Login Screen (`LoginActivity`)**: Deep navy (`#293B72`) form with minimal underlined fields, working password visibility toggle, outlined ripple submit button, angled white bottom footer, and a pink floating action button (`#FF2E7A`) to open registration.
- **Register Screen (`RegisterActivity`)**: Matching vibrant pink (`#FF2E7A`) scrollable sign-up form with First Name, Last Name, Email, and Password validation plus password visibility toggle.
- **Pure-Java Validation (`AuthValidator`)**: Strict email, password, and name validation with case-insensitive demo authentication (`foo@example.com` / `hello` and `bar@example.com` / `world`).
- **Modern Build & Strict Quality Gates**: Gradle 9 + Kotlin DSL, Gradle Version Catalog (`gradle/libs.versions.toml`), AGP 9, AndroidX, Java 17, `-Xlint:all -Werror`, and Android Lint with `warningsAsErrors = true`.

## Project Structure

| Path | Description |
| --- | --- |
| `app/src/main/java/com/maxa1m/loginpage/LoginActivity.java` | Main login screen activity and simulated sign-in flow |
| `app/src/main/java/com/maxa1m/loginpage/RegisterActivity.java` | Account registration screen activity and form validation |
| `app/src/main/java/com/maxa1m/loginpage/AuthValidator.java` | Pure-Java input validation and demo credential matcher |
| `app/src/main/java/com/maxa1m/loginpage/PasswordToggleHelper.java` | Reusable password visibility toggle preserving cursor position |
| `app/src/main/res/layout/activity_login.xml` | Login screen layout |
| `app/src/main/res/layout/activity_register.xml` | Scrollable registration screen layout |
| `app/src/test/java/com/maxa1m/loginpage/AuthValidatorTest.java` | Fast local JUnit 4 unit tests for validation & demo auth |
| `app/src/androidTest/java/com/maxa1m/loginpage/AppContextInstrumentedTest.java` | AndroidX instrumented package context test |
| `gradle/libs.versions.toml` | Centralized Gradle Version Catalog |
| `.github/workflows/ci.yml` | GitHub Actions workflow running unit tests, lint, and debug build |

## Prerequisites

- **JDK 17** or **JDK 21**
- **Android SDK** with Platform API 37 (or open directly in Android Studio)

## Build, Test, and Lint

```bash
# Run fast local JVM unit tests
./gradlew testDebugUnitTest

# Run Android Lint (warnings treated as errors)
./gradlew lintDebug

# Compile debug APK and instrumented tests
./gradlew assembleDebug compileDebugAndroidTestJavaWithJavac
```

On Windows PowerShell, use `.\gradlew.bat` instead of `./gradlew`.

## Demo Credentials

The login screen simulates an authentication check locally using `AuthValidator`:

- `foo@example.com` / `hello` — authenticates as an existing demo user
- `bar@example.com` / `world` — authenticates as an existing demo user
- Any other valid email + password (at least 5 non-blank characters) — succeeds as a new demo account

## License

This project is licensed under the [MIT License](LICENSE).
