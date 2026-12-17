package com.example.loginpage; // change to your package name

import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.TextView;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;

public class DashboardActivity extends AppCompatActivity {

    TextView tvWelcome;
    View cardUpload, cardDocuments, cardRecent, cardFavorites, cardShared, cardTrash, cardProfile;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_dashboard);

        SessionManager session = new SessionManager(this);

        tvWelcome = findViewById(R.id.tvWelcome);
        cardUpload = findViewById(R.id.cardUpload);
        cardDocuments = findViewById(R.id.cardDocuments);
        cardRecent = findViewById(R.id.cardRecent);
        cardFavorites = findViewById(R.id.cardFavorites);
        cardShared = findViewById(R.id.cardShared);
        cardTrash = findViewById(R.id.cardTrash);
        cardProfile = findViewById(R.id.cardProfile);

        tvWelcome.setText("Welcome, " + session.getName());

        cardUpload.setOnClickListener(v -> showMessage("Upload clicked"));
        cardDocuments.setOnClickListener(v -> showMessage("My Documents clicked"));
        cardRecent.setOnClickListener(v -> showMessage("Recent clicked"));
        cardFavorites.setOnClickListener(v -> showMessage("Favorites clicked"));
        cardShared.setOnClickListener(v -> showMessage("Shared clicked"));
        cardTrash.setOnClickListener(v -> showMessage("Trash clicked"));

        cardProfile.setOnClickListener(v ->
                startActivity(new Intent(DashboardActivity.this, ProfileActivity.class)));
    }

    private void showMessage(String message) {
        Toast.makeText(this, message, Toast.LENGTH_SHORT).show();
    }
}