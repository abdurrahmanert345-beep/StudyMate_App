package com.example.studymateai;

import android.content.Intent;
import android.os.Bundle;
import android.widget.Button;
import android.widget.TextView;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;

/**
 * ProfileActivity - Screen 7
 * Displays student name and email.
 * Includes Logout functionality clearing back stack flags.
 */
public class ProfileActivity extends AppCompatActivity {

    private TextView tvProfileName, tvProfileEmail;
    private Button btnLogout;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_profile);

        // Bind layout views using findViewById()
        tvProfileName = findViewById(R.id.tv_profile_name);
        tvProfileEmail = findViewById(R.id.tv_profile_email);
        btnLogout = findViewById(R.id.btn_logout);

        // Load user info from UserStorage
        String name = UserStorage.getLoggedInName(this);
        String email = UserStorage.getLoggedInEmail(this);

        tvProfileName.setText(name);
        tvProfileEmail.setText(email);

        // Handle Logout click
        btnLogout.setOnClickListener(v -> performLogout());
    }

    /**
     * Clears user session and returns to Login screen with clear back stack flags.
     */
    private void performLogout() {
        // Clear local session state
        UserStorage.clearSession(this);

        Toast.makeText(this, getString(R.string.msg_logout_success), Toast.LENGTH_SHORT).show();

        // Create explicit intent to navigate back to LoginActivity
        Intent intent = new Intent(ProfileActivity.this, LoginActivity.class);

        // FLAG_ACTIVITY_NEW_TASK and FLAG_ACTIVITY_CLEAR_TASK clear the back stack
        // so that pressing the device back button will NOT take the user back to Dashboard
        intent.setFlags(Intent.FLAG_ACTIVITY_NEW_TASK | Intent.FLAG_ACTIVITY_CLEAR_TASK);

        startActivity(intent);
        finish();
    }
}
