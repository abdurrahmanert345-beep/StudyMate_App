package com.example.studymateai;

import android.content.Intent;
import android.os.Bundle;
import android.text.TextUtils;
import android.util.Patterns;
import android.widget.Button;
import android.widget.EditText;
import android.widget.TextView;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;

/**
 * ForgotPasswordActivity - Screen 4
 * Allows students to enter their email to request password recovery.
 * Validates the email and navigates to Reset Password screen or Login screen.
 */
public class ForgotPasswordActivity extends AppCompatActivity {

    private EditText etEmail;
    private Button btnRecover;
    private TextView tvBackToLogin;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_forgot_password);

        // Bind XML UI elements to Java variables
        etEmail = findViewById(R.id.et_forgot_email);
        btnRecover = findViewById(R.id.btn_recover_submit);
        tvBackToLogin = findViewById(R.id.tv_back_to_login);

        // Handle Recover Password click
        btnRecover.setOnClickListener(v -> performPasswordRecovery());

        // Handle Back to Login link click
        tvBackToLogin.setOnClickListener(v -> {
            Intent intent = new Intent(ForgotPasswordActivity.this, LoginActivity.class);
            startActivity(intent);
            finish();
        });
    }

    /**
     * Validates input email and simulates sending password recovery instructions.
     */
    private void performPasswordRecovery() {
        String email = etEmail.getText().toString().trim();

        // 1. Validate empty field
        if (TextUtils.isEmpty(email)) {
            etEmail.setError(getString(R.string.error_empty_email));
            etEmail.requestFocus();
            return;
        }

        // 2. Validate email format
        if (!Patterns.EMAIL_ADDRESS.matcher(email).matches()) {
            etEmail.setError(getString(R.string.error_invalid_email));
            etEmail.requestFocus();
            return;
        }
        // Display recovery success toast message
        Toast.makeText(this, getString(R.string.msg_recovery_sent), Toast.LENGTH_LONG).show();

        // Explicit Intent to navigate to ResetPasswordActivity
        Intent intent = new Intent(ForgotPasswordActivity.this, ResetPasswordActivity.class);
        intent.putExtra("user_email", email);
        startActivity(intent);
        finish();
    }
}
