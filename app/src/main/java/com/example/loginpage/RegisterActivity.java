package com.example.loginpage; // change to your package name

import android.os.Bundle;
import android.text.TextUtils;
import android.view.View;
import android.widget.Button;
import android.widget.EditText;
import android.widget.TextView;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;

public class RegisterActivity extends AppCompatActivity {

    EditText etFullName, etRegUsername, etEmail, etRegPassword, etConfirmPassword;
    Button btnCreateAccount;
    TextView tvBackToLogin;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_register);

        etFullName = findViewById(R.id.etFullName);
        etRegUsername = findViewById(R.id.etRegUsername);
        etEmail = findViewById(R.id.etEmail);
        etRegPassword = findViewById(R.id.etRegPassword);
        etConfirmPassword = findViewById(R.id.etConfirmPassword);
        btnCreateAccount = findViewById(R.id.btnCreateAccount);
        tvBackToLogin = findViewById(R.id.tvBackToLogin);

        btnCreateAccount.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                String name = etFullName.getText().toString().trim();
                String username = etRegUsername.getText().toString().trim();
                String email = etEmail.getText().toString().trim();
                String password = etRegPassword.getText().toString().trim();
                String confirm = etConfirmPassword.getText().toString().trim();

                if (TextUtils.isEmpty(name)) {
                    etFullName.setError("Enter full name");
                } else if (TextUtils.isEmpty(username)) {
                    etRegUsername.setError("Enter username");
                } else if (TextUtils.isEmpty(email)
                        || !android.util.Patterns.EMAIL_ADDRESS.matcher(email).matches()) {
                    etEmail.setError("Enter a valid email");
                } else if (password.length() < 6) {
                    etRegPassword.setError("Password must be at least 6 characters");
                } else if (!password.equals(confirm)) {
                    etConfirmPassword.setError("Passwords do not match");
                } else {
                    new SessionManager(RegisterActivity.this).saveUser(name, username, email, password);
                    Toast.makeText(RegisterActivity.this, "Account created. Please login.", Toast.LENGTH_SHORT).show();
                    finish();
                }
            }
        });

        tvBackToLogin.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                finish(); // returns to the login page
            }
        });
    }
}