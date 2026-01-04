package com.example.studentportal.util;

import android.content.Context;
import android.content.SharedPreferences;

public class Prefs {
    private static final String PREFS_NAME = "student_portal_prefs";
    private static final String KEY_LOGGED_IN = "logged_in";
    private static final String KEY_USER_ID = "user_id";
    private static final String KEY_USER_NAME = "user_name";
    private static final String KEY_USER_EMAIL = "user_email";

    private final SharedPreferences sp;

    public Prefs(Context ctx) {
        sp = ctx.getSharedPreferences(PREFS_NAME, Context.MODE_PRIVATE);
    }

    public boolean isLoggedIn() {
        return sp.getBoolean(KEY_LOGGED_IN, false);
    }

    public void setLoggedIn(boolean loggedIn) {
        sp.edit().putBoolean(KEY_LOGGED_IN, loggedIn).apply();
    }

    public void setUser(long id, String name, String email) {
        sp.edit()
                .putLong(KEY_USER_ID, id)
                .putString(KEY_USER_NAME, name)
                .putString(KEY_USER_EMAIL, email)
                .apply();
    }

    public long getUserId() {
        return sp.getLong(KEY_USER_ID, -1);
    }

    public String getUserName() {
        return sp.getString(KEY_USER_NAME, "");
    }

    public String getUserEmail() {
        return sp.getString(KEY_USER_EMAIL, "");
    }

    public void clear() {
        sp.edit().clear().apply();
    }
}
