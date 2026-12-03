package com.example.studymateai;

import android.content.Intent;
import android.os.Bundle;
import android.text.TextUtils;
import android.widget.Button;
import android.widget.EditText;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;

/**
 * ResetPasswordActivity - Screen 5
 * Allows users to define a new password.
 * Validates non-empty fields and password matching before updating the password locally.
 */
public class ResetPasswordActivity extends AppCompatActivity {

    private EditText etNewPassword, etConfirmPassword;
    private Button btnResetPassword;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_reset_password);

        // Bind layout views
        etNewPassword = findViewById(R.id.et_reset_new_password);
        etConfirmPassword = findViewById(R.id.et_reset_confirm_password);
        btnResetPassword = findViewById(R.id.btn_reset_submit);

        // Handle click on Reset Password button
        btnResetPassword.setOnClickListener(v -> performPasswordReset());
    }

    /**
     * Validates input fields and saves new password.
     */
    private void performPasswordReset() {
        String newPassword = etNewPassword.getText().toString().trim();
        String confirmPassword = etConfirmPassword.getText().toString().trim();

        // 1. Validate Empty Password
        if (TextUtils.isEmpty(newPassword)) {
            etNewPassword.setError(getString(R.string.error_empty_password));
            etNewPassword.requestFocus();
            return;
        }

        // 2. Validate Password Length
        if (newPassword.length() < 6) {
            etNewPassword.setError(getString(R.string.error_short_password));
            etNewPassword.requestFocus();
            return;
        }

        // 3. Validate Password Match
        if (!newPassword.equals(confirmPassword)) {
            etConfirmPassword.setError(getString(R.string.error_password_match));
            etConfirmPassword.requestFocus();
            return;
        }

        // Update password locally using UserStorage
        UserStorage.updatePassword(this, newPassword);

        // Show Toast message
        Toast.makeText(this, getString(R.string.msg_reset_success), Toast.LENGTH_LONG).show();

        // Navigate back to LoginActivity
        Intent intent = new Intent(ResetPasswordActivity.this, LoginActivity.class);
        startActivity(intent);
        finish();
    }
}
