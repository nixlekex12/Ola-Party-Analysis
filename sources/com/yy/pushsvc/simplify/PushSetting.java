package com.yy.pushsvc.simplify;

import android.content.Context;
import android.content.SharedPreferences;
import androidx.annotation.Nullable;

/* JADX INFO: loaded from: classes10.dex */
public class PushSetting {
    private static volatile SharedPreferences mPreference;

    public PushSetting() {
    }

    public static boolean getBoolean(Context r0, String r1, boolean r2) {
        SharedPreferences r3 = getSharedPreferences(r0);
        if (r3 != null) goto L5;
        return r2;
    L5:
        return r3.getBoolean(r1, r2);
    }

    public static int getInt(Context r0, String r1, int r2) {
        SharedPreferences r3 = getSharedPreferences(r0);
        if (r3 != null) goto L5;
        return r2;
    L5:
        return r3.getInt(r1, r2);
    }

    public static long getLong(Context r0, String r1, long r2) {
        SharedPreferences r3 = getSharedPreferences(r0);
        if (r3 != null) goto L5;
        return r2;
    L5:
        return r3.getLong(r1, r2);
    }

    @Nullable
    private static SharedPreferences getSharedPreferences(@Nullable Context r3) {
        if (mPreference != null) goto L16;
        monitor-enter(PushSetting.class);
    L12:
        th = move-exception;
        throw th;
    L7:
        if (mPreference != null) goto L10;
        if (r3 == null) goto L10;
        mPreference = r3.getApplicationContext().getSharedPreferences("#push_svc_setting#", 0);     // Catch: Throwable -> L12
    L10:
        monitor-exit(PushSetting.class);     // Catch: Throwable -> L12
    L16:
        return mPreference;
    }

    public static String getString(Context r0, String r1, String r2) {
        SharedPreferences r3 = getSharedPreferences(r0);
        if (r3 != null) goto L5;
        return r2;
    L5:
        return r3.getString(r1, r2);
    }

    public static void setBoolean(Context r0, String r1, boolean r2) {
        SharedPreferences r3 = getSharedPreferences(r0);
        if (r3 == null) goto L6;
        r3.edit().putBoolean(r1, r2).apply();
        return;
    }

    public static void setInt(Context r0, String r1, int r2) {
        SharedPreferences r3 = getSharedPreferences(r0);
        if (r3 == null) goto L6;
        r3.edit().putInt(r1, r2).apply();
        return;
    }

    public static void setLong(Context r0, String r1, long r2) {
        SharedPreferences r3 = getSharedPreferences(r0);
        if (r3 == null) goto L6;
        r3.edit().putLong(r1, r2).apply();
        return;
    }

    public static void setString(Context r0, String r1, String r2) {
        SharedPreferences r3 = getSharedPreferences(r0);
        if (r3 == null) goto L6;
        r3.edit().putString(r1, r2).apply();
        return;
    }
}
