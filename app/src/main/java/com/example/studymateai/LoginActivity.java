package com.example.studymateai;

import android.content.Intent;
import android.os.Bundle;
import android.text.TextUtils;
import android.widget.Button;
import android.widget.EditText;
import android.widget.TextView;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;

/**
 * LoginActivity - Screen 2
 * Handles user login with email/username and password validation.
 * Navigates to Dashboard on success, or to Register / Forgot Password screens.
 */
public class LoginActivity extends AppCompatActivity {

    private EditText etEmail, etPassword;
    private Button btnLogin;
    private TextView tvForgotPassword, tvRegisterLink;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_login);

        // Link Java variables with XML elements using findViewById()
        etEmail = findViewById(R.id.et_login_email);
        etPassword = findViewById(R.id.et_login_password);
        btnLogin = findViewById(R.id.btn_login_submit);
        tvForgotPassword = findViewById(R.id.tv_forgot_password);
        tvRegisterLink = findViewById(R.id.tv_register_link);

        // Handle Login button click
        btnLogin.setOnClickListener(v -> performLogin());

        // Handle Forgot Password link click
        tvForgotPassword.setOnClickListener(v -> {
            Intent intent = new Intent(LoginActivity.this, ForgotPasswordActivity.class);
            startActivity(intent);
        });

        // Handle Register link click
        tvRegisterLink.setOnClickListener(v -> {
            Intent intent = new Intent(LoginActivity.this, RegisterActivity.class);
            startActivity(intent);
        });
    }

    /**
     * Validates input fields and verifies user credentials.
     */
    private void performLogin() {
        String email = etEmail.getText().toString().trim();
        String password = etPassword.getText().toString().trim();

        // 1. Input Validation: Check for empty fields
        if (TextUtils.isEmpty(email)) {
            etEmail.setError(getString(R.string.error_empty_email));
            etEmail.requestFocus();
            return;
        }

        if (TextUtils.isEmpty(password)) {
            etPassword.setError(getString(R.string.error_empty_password));
            etPassword.requestFocus();
            return;
        }

        // 2. Validate Credentials using local authentication helper
        boolean isValid = UserStorage.validateLogin(this, email, password);

        if (isValid) {
            // Save user session locally
            UserStorage.saveSession(this, email);

            // Display success message
            Toast.makeText(this, "Login successful! Welcome back.", Toast.LENGTH_SHORT).show();

            // Explicit Intent to navigate to DashboardActivity
            Intent intent = new Intent(LoginActivity.this, DashboardActivity.class);
            startActivity(intent);

            // Finish LoginActivity so user cannot go back to login via back button
            finish();
        } else {
            // Display error for invalid credentials
            Toast.makeText(this, getString(R.string.error_invalid_credentials), Toast.LENGTH_LONG).show();
        }
    }
}
