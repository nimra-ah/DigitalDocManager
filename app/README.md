# DocManager (Android, Java + XML)

A digital documents manager app built for Android Application Development, Assignment 2.

## Features
- Splash screen that opens Login, or the Dashboard if the user is already logged in
- Login with username or email and password
- Registration with validation (name, username, email, password, confirm password)
- Forgot Password: checks the email against the registered account and simulates a reset link
- Reset Password with validation
- Dashboard with module cards in a GridLayout
- Profile screen with the registered user's details, a dark mode switch and Logout
- Light and dark themes through values/colors.xml and values-night/colors.xml
- All text stored in strings.xml

## Navigation flow
Splash -> Login -> Dashboard -> Profile -> Logout -> Login
Login -> Register -> Login
Login -> Forgot Password -> Reset Password -> Login

## Technical notes
- Layouts used: LinearLayout, GridLayout, ConstraintLayout
- Navigation uses explicit Intents
- The registered account is stored locally with SharedPreferences (simulated authentication, no backend)

## Author
Your Name