package com.example.loginpage;

import android.content.Context;
import android.content.SharedPreferences;
import androidx.appcompat.app.AppCompatDelegate;

public class SessionManager {

    private static final String PREF_NAME = "docmanager_prefs";
    private final SharedPreferences prefs;

    public SessionManager(Context context) {
        prefs = context.getSharedPreferences(PREF_NAME, Context.MODE_PRIVATE);
    }

    public void saveUser(String name, String username, String email, String password) {
        prefs.edit()
                .putString("name", name)
                .putString("username", username)
                .putString("email", email)
                .putString("password", password)
                .apply();
    }

    public boolean hasUser() {
        return prefs.getString("username", null) != null;
    }

    // Login works with either username or email
    public boolean checkLogin(String id, String password) {
        String username = prefs.getString("username", "");
        String email = prefs.getString("email", "");
        String savedPassword = prefs.getString("password", "");
        boolean idMatches = id.equalsIgnoreCase(username) || id.equalsIgnoreCase(email);
        return idMatches && password.equals(savedPassword);
    }

    public boolean emailMatches(String email) {
        return email.equalsIgnoreCase(prefs.getString("email", ""));
    }

    public void updatePassword(String newPassword) {
        prefs.edit().putString("password", newPassword).apply();
    }

    public void setLoggedIn(boolean loggedIn) {
        prefs.edit().putBoolean("loggedIn", loggedIn).apply();
    }

    public boolean isLoggedIn() {
        return prefs.getBoolean("loggedIn", false);
    }

    // Logout keeps the account, so the same user can log in again
    public void logout() {
        setLoggedIn(false);
    }

    public String getName() { return prefs.getString("name", ""); }
    public String getUsername() { return prefs.getString("username", ""); }
    public String getEmail() { return prefs.getString("email", ""); }

    public void setNightMode(int mode) {
        prefs.edit().putInt("nightMode", mode).apply();
    }

    public int getNightMode() {
        return prefs.getInt("nightMode", AppCompatDelegate.MODE_NIGHT_FOLLOW_SYSTEM);
    }
}