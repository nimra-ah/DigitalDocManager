package com.example.loginpage; // change to your package name

import androidx.appcompat.app.AppCompatDelegate;
import android.content.Intent;
import android.os.Bundle;
import android.os.Handler;
import android.os.Looper;

import androidx.appcompat.app.AppCompatActivity;

public class SplashActivity extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        AppCompatDelegate.setDefaultNightMode(new SessionManager(this).getNightMode());
        setContentView(R.layout.activity_splash);

        new Handler(Looper.getMainLooper()).postDelayed(() -> {
            SessionManager session = new SessionManager(this);
            Class<?> next = session.isLoggedIn() ? DashboardActivity.class : MainActivity.class;
            startActivity(new Intent(SplashActivity.this, next));
            finish();
        }, 2000);
    }
}