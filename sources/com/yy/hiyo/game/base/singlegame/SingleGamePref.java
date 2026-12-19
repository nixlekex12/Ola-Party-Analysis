package com.yy.hiyo.game.base.singlegame;

import android.content.SharedPreferences;
import com.yy.base.g;
import com.yy.base.utils.g1;

/* JADX INFO: loaded from: classes8.dex */
public final class SingleGamePref {
    private static SharedPreferences mSharedPreferences;

    public SingleGamePref() {
    }

    private static void ensurePreferencesInitialized() {
        if (mSharedPreferences != null) goto L6;
        mSharedPreferences = g1.a.e(g.b, "single_game_pref", 0);
        return;
    }

    public static boolean getBoolean(String r1, boolean r2) {
        ensurePreferencesInitialized();
        return mSharedPreferences.getBoolean(r1, r2);
    }

    public static int getInt(String r1, int r2) {
        ensurePreferencesInitialized();
        return mSharedPreferences.getInt(r1, r2);
    }

    public static long getLong(String r1, long r2) {
        ensurePreferencesInitialized();
        return mSharedPreferences.getLong(r1, r2);
    }

    public static String getString(String r1, String r2) {
        ensurePreferencesInitialized();
        return mSharedPreferences.getString(r1, r2);
    }

    public static void setBoolean(String r1, boolean r2) {
        ensurePreferencesInitialized();
        mSharedPreferences.edit().putBoolean(r1, r2).apply();
    }

    public static void setInt(String r1, int r2) {
        ensurePreferencesInitialized();
        mSharedPreferences.edit().putInt(r1, r2).apply();
    }

    public static void setLong(String r3, Long r4) {
        ensurePreferencesInitialized();
        mSharedPreferences.edit().putLong(r3, r4.longValue()).apply();
    }

    public static void setString(String r1, String r2) {
        ensurePreferencesInitialized();
        mSharedPreferences.edit().putString(r1, r2).apply();
    }
}
