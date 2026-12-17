package com.khatirjam.app;

import android.content.Context;
import android.content.SharedPreferences;
import org.json.JSONArray;

/** صف خرج‌هایی که از اعلان سنجاق‌شده نوشته شده‌اند و هنوز وارد برنامه نشده‌اند. */
final class QuickAddStore {
    private static final String PREFS = "quick_add";
    private static final String KEY_ENABLED = "enabled";
    private static final String KEY_QUEUE = "queue";

    private QuickAddStore() {}

    private static SharedPreferences prefs(Context c) {
        return c.getApplicationContext().getSharedPreferences(PREFS, Context.MODE_PRIVATE);
    }

    static boolean isEnabled(Context c) { return prefs(c).getBoolean(KEY_ENABLED, false); }

    static void setEnabled(Context c, boolean on) { prefs(c).edit().putBoolean(KEY_ENABLED, on).apply(); }

    static synchronized int push(Context c, String text) {
        try {
            JSONArray arr = new JSONArray(prefs(c).getString(KEY_QUEUE, "[]"));
            arr.put(text);
            prefs(c).edit().putString(KEY_QUEUE, arr.toString()).apply();
            return arr.length();
        } catch (Exception e) {
            return 0;
        }
    }

    static synchronized JSONArray drain(Context c) {
        try {
            JSONArray arr = new JSONArray(prefs(c).getString(KEY_QUEUE, "[]"));
            prefs(c).edit().putString(KEY_QUEUE, "[]").apply();
            return arr;
        } catch (Exception e) {
            return new JSONArray();
        }
    }
}
