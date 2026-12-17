package com.example.loginpage; // change to your package name

import android.content.Intent;
import android.os.Bundle;
import android.widget.Button;
import android.widget.EditText;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;

public class ResetPasswordActivity extends AppCompatActivity {

    EditText etNewPassword, etConfirmNewPassword;
    Button btnResetPassword;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_reset_password);

        etNewPassword = findViewById(R.id.etNewPassword);
        etConfirmNewPassword = findViewById(R.id.etConfirmNewPassword);
        btnResetPassword = findViewById(R.id.btnResetPassword);

        btnResetPassword.setOnClickListener(v -> {
            String newPass = etNewPassword.getText().toString().trim();
            String confirm = etConfirmNewPassword.getText().toString().trim();

            if (newPass.length() < 6) {
                etNewPassword.setError("Password must be at least 6 characters");
            } else if (!newPass.equals(confirm)) {
                etConfirmNewPassword.setError("Passwords do not match");
            } else {
                new SessionManager(this).updatePassword(newPass);
                Toast.makeText(this, "Password updated. Please login.", Toast.LENGTH_SHORT).show();

                Intent intent = new Intent(ResetPasswordActivity.this, MainActivity.class);
                intent.addFlags(Intent.FLAG_ACTIVITY_CLEAR_TOP | Intent.FLAG_ACTIVITY_NEW_TASK);
                startActivity(intent);
                finish();
            }
        });
    }
}