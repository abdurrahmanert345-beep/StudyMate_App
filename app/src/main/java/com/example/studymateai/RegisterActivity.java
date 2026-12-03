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
 * RegisterActivity - Screen 3
 * Allows new students to register by providing name, email, and password.
 * Performs validation for required fields, email format, and matching passwords.
 */
public class RegisterActivity extends AppCompatActivity {

    private EditText etName, etEmail, etPassword, etConfirmPassword;
    private Button btnRegister;
    private TextView tvLoginLink;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_register);

        // Bind layout views using findViewById()
        etName = findViewById(R.id.et_reg_name);
        etEmail = findViewById(R.id.et_reg_email);
        etPassword = findViewById(R.id.et_reg_password);
        etConfirmPassword = findViewById(R.id.et_reg_confirm_password);
        btnRegister = findViewById(R.id.btn_reg_submit);
        tvLoginLink = findViewById(R.id.tv_login_link);

        // Handle Register button click
        btnRegister.setOnClickListener(v -> performRegistration());

        // Handle back to Login navigation link
        tvLoginLink.setOnClickListener(v -> {
            Intent intent = new Intent(RegisterActivity.this, LoginActivity.class);
            startActivity(intent);
            finish();
        });
    }

    /**
     * Performs registration input validation and saves user data locally.
     */
    private void performRegistration() {
        String name = etName.getText().toString().trim();
        String email = etEmail.getText().toString().trim();
        String password = etPassword.getText().toString().trim();
        String confirmPassword = etConfirmPassword.getText().toString().trim();

        // 1. Validate Empty Fields
        if (TextUtils.isEmpty(name)) {
            etName.setError(getString(R.string.error_empty_name));
            etName.requestFocus();
            return;
        }

        if (TextUtils.isEmpty(email)) {
            etEmail.setError(getString(R.string.error_empty_email));
            etEmail.requestFocus();
            return;
        }

        // 2. Validate Email Format using Patterns.EMAIL_ADDRESS
        if (!Patterns.EMAIL_ADDRESS.matcher(email).matches()) {
            etEmail.setError(getString(R.string.error_invalid_email));
            etEmail.requestFocus();
            return;
        }

        if (TextUtils.isEmpty(password)) {
            etPassword.setError(getString(R.string.error_empty_password));
            etPassword.requestFocus();
            return;
        }

        // 3. Validate Password Length
        if (password.length() < 6) {
            etPassword.setError(getString(R.string.error_short_password));
            etPassword.requestFocus();
            return;
        }

        // 4. Validate Confirm Password Match
        if (!password.equals(confirmPassword)) {
            etConfirmPassword.setError(getString(R.string.error_password_match));
            etConfirmPassword.requestFocus();
            return;
        }

        // Save user details locally using UserStorage helper
        UserStorage.registerUser(this, name, email, password);

        // Display success Toast
        Toast.makeText(this, getString(R.string.msg_register_success), Toast.LENGTH_LONG).show();

        // Navigate back to LoginActivity
        Intent intent = new Intent(RegisterActivity.this, LoginActivity.class);
        startActivity(intent);
        finish();
    }
}
