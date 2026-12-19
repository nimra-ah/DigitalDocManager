package com.example.loginpage; // change to your package name

import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.TextView;
import android.widget.Toast;

import androidx.activity.OnBackPressedCallback;
import androidx.appcompat.app.ActionBarDrawerToggle;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.content.ContextCompat;
import androidx.core.view.GravityCompat;
import androidx.drawerlayout.widget.DrawerLayout;

import com.google.android.material.appbar.MaterialToolbar;
import com.google.android.material.navigation.NavigationView;

public class DashboardActivity extends AppCompatActivity {

    DrawerLayout drawerLayout;
    NavigationView navigationView;
    TextView tvWelcome;
    View cardUpload, cardDocuments, cardRecent, cardFavorites, cardShared, cardTrash, cardProfile;
    SessionManager session;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_dashboard);

        session = new SessionManager(this);

        drawerLayout = findViewById(R.id.drawerLayout);
        navigationView = findViewById(R.id.navigationView);
        tvWelcome = findViewById(R.id.tvWelcome);
        cardUpload = findViewById(R.id.cardUpload);
        cardDocuments = findViewById(R.id.cardDocuments);
        cardRecent = findViewById(R.id.cardRecent);
        cardFavorites = findViewById(R.id.cardFavorites);
        cardShared = findViewById(R.id.cardShared);
        cardTrash = findViewById(R.id.cardTrash);
        cardProfile = findViewById(R.id.cardProfile);

        tvWelcome.setText("Welcome, " + session.getName());

        // Toolbar with the menu (hamburger) button
        MaterialToolbar toolbar = findViewById(R.id.dashboardToolbar);
        setSupportActionBar(toolbar);
        ActionBarDrawerToggle toggle = new ActionBarDrawerToggle(
                this, drawerLayout, toolbar, R.string.nav_open, R.string.nav_close);
        toggle.getDrawerArrowDrawable().setColor(ContextCompat.getColor(this, R.color.text_primary));
        drawerLayout.addDrawerListener(toggle);
        toggle.syncState();

        // Show the user's name and email in the drawer header
        View header = navigationView.getHeaderView(0);
        ((TextView) header.findViewById(R.id.tvNavName)).setText(session.getName());
        ((TextView) header.findViewById(R.id.tvNavEmail)).setText(session.getEmail());

        navigationView.setCheckedItem(R.id.nav_home);
        navigationView.setNavigationItemSelectedListener(item -> {
            int id = item.getItemId();
            if (id == R.id.nav_documents) {
                openDocuments(DatabaseHelper.FILTER_ALL);
            } else if (id == R.id.nav_favorites) {
                openDocuments(DatabaseHelper.FILTER_FAVORITES);
            } else if (id == R.id.nav_trash) {
                openDocuments(DatabaseHelper.FILTER_TRASH);
            } else if (id == R.id.nav_profile) {
                startActivity(new Intent(this, ProfileActivity.class));
            } else if (id == R.id.nav_logout) {
                session.logout();
                Intent intent = new Intent(this, MainActivity.class);
                intent.addFlags(Intent.FLAG_ACTIVITY_CLEAR_TOP | Intent.FLAG_ACTIVITY_NEW_TASK);
                startActivity(intent);
                finish();
            }
            drawerLayout.closeDrawer(GravityCompat.START);
            return true;
        });

        // Cards
        cardUpload.setOnClickListener(v -> openDocuments(DatabaseHelper.FILTER_ALL));
        cardDocuments.setOnClickListener(v -> openDocuments(DatabaseHelper.FILTER_ALL));
        cardFavorites.setOnClickListener(v -> openDocuments(DatabaseHelper.FILTER_FAVORITES));
        cardTrash.setOnClickListener(v -> openDocuments(DatabaseHelper.FILTER_TRASH));
        cardRecent.setOnClickListener(v -> showMessage("Recent clicked"));
        cardShared.setOnClickListener(v -> showMessage("Shared clicked"));
        cardProfile.setOnClickListener(v ->
                startActivity(new Intent(DashboardActivity.this, ProfileActivity.class)));

        // Back button closes the drawer first
        getOnBackPressedDispatcher().addCallback(this, new OnBackPressedCallback(true) {
            @Override
            public void handleOnBackPressed() {
                if (drawerLayout.isDrawerOpen(GravityCompat.START)) {
                    drawerLayout.closeDrawer(GravityCompat.START);
                } else {
                    setEnabled(false);
                    getOnBackPressedDispatcher().onBackPressed();
                }
            }
        });
    }

    @Override
    protected void onResume() {
        super.onResume();
        navigationView.setCheckedItem(R.id.nav_home);
    }

    private void openDocuments(int tab) {
        Intent intent = new Intent(this, DocumentsActivity.class);
        intent.putExtra("tab", tab);
        startActivity(intent);
    }

    private void showMessage(String message) {
        Toast.makeText(this, message, Toast.LENGTH_SHORT).show();
    }
}