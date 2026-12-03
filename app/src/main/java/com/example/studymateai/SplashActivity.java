package com.example.studymateai;

import android.content.Intent;
import android.os.Bundle;
import android.widget.Button;

import androidx.appcompat.app.AppCompatActivity;

/**
 * SplashActivity - Screen 1
 * Displays application branding, logo, and title.
 * Provides navigation button to Login Screen.
 */
public class SplashActivity extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_splash);

        // Find the "Get Started" button from the XML layout using findViewById()
        Button btnGetStarted = findViewById(R.id.btn_get_started);

        // Set a click listener on the button to handle navigation
        btnGetStarted.setOnClickListener(v -> {
            // Explicit Intent to navigate from SplashActivity to LoginActivity
            Intent intent = new Intent(SplashActivity.this, LoginActivity.class);
            startActivity(intent);
            // Finish SplashActivity so pressing back from Login won't return to Splash
            finish();
        });
    }
}
