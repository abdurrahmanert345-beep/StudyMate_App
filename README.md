# StudyMate AI – Smart Student Study Planner

**StudyMate AI** is an Android mobile application designed to assist university and high school students in planning, tracking, and managing their academic journey efficiently. Built natively with Java and XML layouts, this project satisfies all requirements for **Assignment 2**.

---

## 📱 Features & Screen Overview

1. **Splash Screen (`SplashActivity`)**
   - Displays application branding, logo, tagline, and title.
   - Provides an interactive "Get Started" button navigating to the Login screen.

2. **Login Screen (`LoginActivity`)**
   - User sign-in with email or username and password fields.
   - Input validation for non-empty fields and local credential authentication.
   - Navigation links for Registration and Forgot Password.

3. **Registration Screen (`RegisterActivity`)**
   - Student onboarding form (Full Name, Email, Password, Confirm Password).
   - Strict validation: non-empty checks, email regex format validation, minimum 6-character password length, and matching password check.
   - Persists new user info locally via `UserStorage`.

4. **Forgot Password Screen (`ForgotPasswordActivity`)**
   - Password recovery initiation via email address.
   - Validates email format and simulates recovery confirmation.

5. **Reset Password Screen (`ResetPasswordActivity`)**
   - New password and confirm new password fields.
   - Validates matching passwords and updates credentials locally.

6. **Dashboard Screen (`DashboardActivity`)**
   - Personalized welcome header with student name.
   - **`GridLayout`** displaying 5 module cards with vector icons:
     - 📚 *My Subjects*
     - 📝 *My Tasks*
     - 📅 *Study Planner*
     - 🤖 *AI Assistant*
     - 📊 *Progress*
   - Interactive feedback toasts on module click.
   - Navigation to Student Profile.

7. **Profile Screen (`ProfileActivity`)**
   - Displays logged-in student name, email, and role.
   - **Logout Functionality**: Clears local session and resets the back stack using `Intent.FLAG_ACTIVITY_NEW_TASK | Intent.FLAG_ACTIVITY_CLEAR_TASK` so pressing the back button prevents returning to the Dashboard.

---

## 🛠️ Mandatory Technical Requirements Compliance

| Requirement | Implementation Details |
| :--- | :--- |
| **Java Language** | 100% written in idiomatic, beginner-friendly Java. |
| **XML Layouts** | Declarative Android XML layouts for all 7 screens. |
| **LinearLayout** | Used on `activity_forgot_password.xml` and `activity_profile.xml`. |
| **GridLayout** | Used on `activity_dashboard.xml` for module cards. |
| **ConstraintLayout** | Used on `activity_splash.xml`, `activity_login.xml`, `activity_register.xml`, `activity_reset_password.xml`. |
| **strings.xml** | All text resources extracted to `res/values/strings.xml` (No hardcoded strings). |
| **Light & Dark Mode** | Theme palettes defined in `values/colors.xml` & `values-night/colors.xml`, `themes.xml` & `values-night/themes.xml`. |
| **Input Types** | Appropriate `inputType` attributes set (`textEmailAddress`, `textPassword`, `textPersonName`). |
| **Button Click Listeners** | Clean `setOnClickListener` lambdas wired across all interactive elements. |
| **Input Validation** | Comprehensive validation for empty fields, email pattern regex, and matching passwords. |
| **Explicit Intents** | Used for explicit activity navigation across all 7 screens. |

---

## 📂 Project Structure

```
app/src/main/
├── AndroidManifest.xml
├── java/com/example/studymateai/
│   ├── UserStorage.java            (Local SharedPreferences Data Helper)
│   ├── MainActivity.java           (Entry Router Activity)
│   ├── SplashActivity.java         (Screen 1: Splash Screen)
│   ├── LoginActivity.java          (Screen 2: Login Screen)
│   ├── RegisterActivity.java       (Screen 3: Registration Screen)
│   ├── ForgotPasswordActivity.java (Screen 4: Forgot Password Screen)
│   ├── ResetPasswordActivity.java  (Screen 5: Reset Password Screen)
│   ├── DashboardActivity.java      (Screen 6: Dashboard with GridLayout)
│   └── ProfileActivity.java        (Screen 7: Profile & Logout)
└── res/
    ├── drawable/                   (Custom vector icons & rounded backgrounds)
    ├── layout/
    │   ├── activity_splash.xml
    │   ├── activity_login.xml
    │   ├── activity_register.xml
    │   ├── activity_forgot_password.xml
    │   ├── activity_reset_password.xml
    │   ├── activity_dashboard.xml
    │   └── activity_profile.xml
    ├── values/
    │   ├── colors.xml              (Light Mode Colors)
    │   ├── strings.xml             (UI Text Resources)
    │   └── themes.xml              (Base App Theme)
    └── values-night/
        ├── colors.xml              (Dark Mode Colors)
        └── themes.xml              (Dark App Theme)
```

---

## 🚀 How to Run and Test

1. Open **Android Studio** (2023.1+ or modern versions).
2. Select **File > Open** and choose the `StudyMateAI` project root directory.
3. Sync Gradle project (**File > Sync Project with Gradle Files**).
4. Run on an Android Emulator or connected physical device (API Level 24+).
5. Initial Test Credentials:
   - **Default Email**: `student@studymate.ai`
   - **Default Password**: `password123`
   - Or register a new account on the Registration screen!
