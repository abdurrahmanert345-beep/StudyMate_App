package com.example.studymateai;

import android.content.Intent;
import android.os.Bundle;
import android.widget.ImageButton;
import android.widget.TextView;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;
import androidx.cardview.widget.CardView;

/**
 * DashboardActivity - Screen 6
 * Main hub of StudyMate AI containing modules organized in a GridLayout.
 * Displays user welcome message and provides navigation to Profile screen.
 */
public class DashboardActivity extends AppCompatActivity {

    private TextView tvWelcomeName;
    private ImageButton btnProfile;
    private CardView cardSubjects, cardTasks, cardPlanner, cardAiAssistant, cardProgress;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_dashboard);

        // Bind layout components
        tvWelcomeName = findViewById(R.id.tv_welcome_name);
        btnProfile = findViewById(R.id.btn_dashboard_profile);

        cardSubjects = findViewById(R.id.card_subjects);
        cardTasks = findViewById(R.id.card_tasks);
        cardPlanner = findViewById(R.id.card_planner);
        cardAiAssistant = findViewById(R.id.card_ai_assistant);
        cardProgress = findViewById(R.id.card_progress);

        // Retrieve logged-in student name and set welcome text
        String studentName = UserStorage.getLoggedInName(this);
        tvWelcomeName.setText(getString(R.string.welcome_user, studentName));

        // Set click listener for Profile button
        btnProfile.setOnClickListener(v -> {
            Intent intent = new Intent(DashboardActivity.this, ProfileActivity.class);
            startActivity(intent);
        });

        // Set click listeners for GridLayout Module Cards
        cardSubjects.setOnClickListener(v -> showModuleToast(getString(R.string.module_subjects)));
        cardTasks.setOnClickListener(v -> showModuleToast(getString(R.string.module_tasks)));
        cardPlanner.setOnClickListener(v -> showModuleToast(getString(R.string.module_planner)));
        cardAiAssistant.setOnClickListener(v -> showModuleToast(getString(R.string.module_ai_assistant)));
        cardProgress.setOnClickListener(v -> showModuleToast(getString(R.string.module_progress)));
    }

    /**
     * Display a informative Toast message when a module card is clicked.
     */
    private void showModuleToast(String moduleName) {
        Toast.makeText(this, getString(R.string.msg_module_clicked, moduleName), Toast.LENGTH_SHORT).show();
    }
}
