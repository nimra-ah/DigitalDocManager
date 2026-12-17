package com.example.loginpage; // change to your package name

import android.content.Intent;
import android.os.Bundle;
import android.text.TextUtils;
import android.widget.Button;
import android.widget.EditText;
import android.widget.TextView;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;

public class ForgotPasswordActivity extends AppCompatActivity {

    EditText etForgotEmail;
    Button btnSendLink;
    TextView tvForgotBack;
    SessionManager session;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_forgot_password);

        session = new SessionManager(this);
        etForgotEmail = findViewById(R.id.etForgotEmail);
        btnSendLink = findViewById(R.id.btnSendLink);
        tvForgotBack = findViewById(R.id.tvForgotBack);

        btnSendLink.setOnClickListener(v -> {
            String email = etForgotEmail.getText().toString().trim();

            if (TextUtils.isEmpty(email)
                    || !android.util.Patterns.EMAIL_ADDRESS.matcher(email).matches()) {
                etForgotEmail.setError("Enter a valid email");
            } else if (!session.hasUser() || !session.emailMatches(email)) {
                etForgotEmail.setError("No account found with this email");
            } else {
                // Simulated recovery: pretend the email link was opened
                Toast.makeText(this, "Reset link sent to " + email + " (simulated)",
                        Toast.LENGTH_LONG).show();
                startActivity(new Intent(ForgotPasswordActivity.this, ResetPasswordActivity.class));
                finish();
            }
        });

        tvForgotBack.setOnClickListener(v -> finish());
    }
}