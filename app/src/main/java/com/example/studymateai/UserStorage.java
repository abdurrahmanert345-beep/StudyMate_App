package com.example.studymateai;

import android.content.Context;
import android.content.SharedPreferences;

/**
 * Helper class for local authentication, session management, and password recovery simulation.
 * Uses Android SharedPreferences to persist registered user details locally.
 */
public class UserStorage {

    private static final String PREF_NAME = "StudyMateUserPrefs";
    private static final String KEY_USER_NAME = "key_user_name";
    private static final String KEY_USER_EMAIL = "key_user_email";
    private static final String KEY_USER_PASSWORD = "key_user_password";
    
    // Session state keys
    private static final String KEY_IS_LOGGED_IN = "key_is_logged_in";
    private static final String KEY_LOGGED_NAME = "key_logged_name";
    private static final String KEY_LOGGED_EMAIL = "key_logged_email";

    /**
     * Initialize default credentials if none exist yet.
     * Default Student: student@studymate.ai / password123
     */
    public static void initDefaultUser(Context context) {
        SharedPreferences prefs = context.getSharedPreferences(PREF_NAME, Context.MODE_PRIVATE);
        if (!prefs.contains(KEY_USER_EMAIL)) {
            SharedPreferences.Editor editor = prefs.edit();
            editor.putString(KEY_USER_NAME, "Demo Student");
            editor.putString(KEY_USER_EMAIL, "student@studymate.ai");
            editor.putString(KEY_USER_PASSWORD, "password123");
            editor.apply();
        }
    }

    /**
     * Register a new user locally in SharedPreferences.
     */
    public static void registerUser(Context context, String name, String email, String password) {
        SharedPreferences prefs = context.getSharedPreferences(PREF_NAME, Context.MODE_PRIVATE);
        SharedPreferences.Editor editor = prefs.edit();
        editor.putString(KEY_USER_NAME, name);
        editor.putString(KEY_USER_EMAIL, email.trim().toLowerCase());
        editor.putString(KEY_USER_PASSWORD, password);
        editor.apply();
    }

    /**
     * Authenticate user against stored credentials.
     */
    public static boolean validateLogin(Context context, String inputEmailOrUsername, String inputPassword) {
        initDefaultUser(context);
        SharedPreferences prefs = context.getSharedPreferences(PREF_NAME, Context.MODE_PRIVATE);
        
        String storedEmail = prefs.getString(KEY_USER_EMAIL, "");
        String storedName = prefs.getString(KEY_USER_NAME, "");
        String storedPassword = prefs.getString(KEY_USER_PASSWORD, "");

        String cleanInput = inputEmailOrUsername.trim().toLowerCase();

        boolean matchesEmail = cleanInput.equalsIgnoreCase(storedEmail);
        boolean matchesUsername = cleanInput.equalsIgnoreCase(storedName.trim().toLowerCase());
        
        return (matchesEmail || matchesUsername) && inputPassword.equals(storedPassword);
    }

    /**
     * Save active user session after successful login.
     */
    public static void saveSession(Context context, String inputEmailOrUsername) {
        SharedPreferences prefs = context.getSharedPreferences(PREF_NAME, Context.MODE_PRIVATE);
        String storedName = prefs.getString(KEY_USER_NAME, "Student");
        String storedEmail = prefs.getString(KEY_USER_EMAIL, inputEmailOrUsername);

        SharedPreferences.Editor editor = prefs.edit();
        editor.putBoolean(KEY_IS_LOGGED_IN, true);
        editor.putString(KEY_LOGGED_NAME, storedName);
        editor.putString(KEY_LOGGED_EMAIL, storedEmail);
        editor.apply();
    }

    /**
     * Retrieve the logged in user's name.
     */
    public static String getLoggedInName(Context context) {
        SharedPreferences prefs = context.getSharedPreferences(PREF_NAME, Context.MODE_PRIVATE);
        return prefs.getString(KEY_LOGGED_NAME, "Student");
    }

    /**
     * Retrieve the logged in user's email.
     */
    public static String getLoggedInEmail(Context context) {
        SharedPreferences prefs = context.getSharedPreferences(PREF_NAME, Context.MODE_PRIVATE);
        return prefs.getString(KEY_LOGGED_EMAIL, "student@studymate.ai");
    }

    /**
     * Update user password locally.
     */
    public static void updatePassword(Context context, String newPassword) {
        SharedPreferences prefs = context.getSharedPreferences(PREF_NAME, Context.MODE_PRIVATE);
        SharedPreferences.Editor editor = prefs.edit();
        editor.putString(KEY_USER_PASSWORD, newPassword);
        editor.apply();
    }

    /**
     * Clear user session on logout.
     */
    public static void clearSession(Context context) {
        SharedPreferences prefs = context.getSharedPreferences(PREF_NAME, Context.MODE_PRIVATE);
        SharedPreferences.Editor editor = prefs.edit();
        editor.putBoolean(KEY_IS_LOGGED_IN, false);
        editor.remove(KEY_LOGGED_NAME);
        editor.remove(KEY_LOGGED_EMAIL);
        editor.apply();
    }

    /**
     * Check if user is currently logged in.
     */
    public static boolean isLoggedIn(Context context) {
        SharedPreferences prefs = context.getSharedPreferences(PREF_NAME, Context.MODE_PRIVATE);
        return prefs.getBoolean(KEY_IS_LOGGED_IN, false);
    }
}
