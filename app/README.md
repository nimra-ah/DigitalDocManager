# DocManager (Android, Java + XML)

A digital documents manager app built for Android Application Development.
This repository contains **Assignment 2** (common screens) and **Assignment 3** (adapters, data source, menus, tabs and navigation drawer).

## Assignment 2 features
- Splash screen that opens Login, or the Dashboard if the user is already logged in
- Login with username or email and password
- Registration with validation (name, username, email, password, confirm password)
- Forgot Password: checks the email against the registered account and simulates a reset link
- Reset Password with validation
- Dashboard with module cards in a GridLayout
- Profile screen with the user's details, a dark mode switch and Logout
- Light and dark themes (`values/colors.xml` and `values-night/colors.xml`)
- All text stored in `strings.xml`

## Assignment 3 features
- **Adapter:** custom `RecyclerView` adapter (`DocumentAdapter`) that shows documents as cards
- **Data source:** SQLite database (`DatabaseHelper`) that stores documents on the phone, so they remain after the app is closed
- **Options menu:** toolbar menu with Sort A to Z, Newest first and My Profile
- **Context menu:** long press a document to Rename, Delete (moves to Trash) or Restore
- **Popup menu:** the three-dot button on each document to Add or Remove favorite, Share and see Details
- **Tab navigation:** All, Favorites and Trash tabs on the documents screen
- **Navigation drawer:** side menu on the Dashboard with Home, My Documents, Favorites, Trash, My Profile and Logout

## Data source
Documents are stored in a local SQLite table (`documents`) with these fields: id, name, type, date, favorite and trashed.
A few sample documents are added the first time the app runs.
The registered account and theme choice are stored with SharedPreferences (simulated authentication, no backend).

## Navigation flow
```
Splash -> Login -> Dashboard
Login -> Register -> Login
Login -> Forgot Password -> Reset Password -> Login

Dashboard (cards or drawer) -> My Documents (tabs: All / Favorites / Trash)
Dashboard (cards or drawer) -> My Profile -> Logout -> Login
```

## Technical notes
- Language: Java and XML
- Layouts: LinearLayout, GridLayout, ConstraintLayout, DrawerLayout, CoordinatorLayout
- Navigation between screens uses explicit Intents
- UI components: RecyclerView, TabLayout, NavigationView, MaterialToolbar, MaterialCardView, FloatingActionButton

## Author
Nimra Moveed