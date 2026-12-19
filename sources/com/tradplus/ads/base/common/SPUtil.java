package com.tradplus.ads.base.common;

import android.content.Context;
import android.content.SharedPreferences;

/* JADX INFO: loaded from: classes4.dex */
public class SPUtil {
    public SPUtil() {
    }

    public static void clear(Context r1, String r2) {
        if (r1 != null) goto L8;
        return;
    L8:
        r1.getSharedPreferences(r2, 0).edit().clear().apply();     // Catch: Throwable -> L7
        return;
    }

    public static boolean getBoolean(Context r1, String r2, String r3, boolean r4) {
        if (r1 != null) goto L8;
        return r4;
    L8:
        return r1.getSharedPreferences(r2, 0).getBoolean(r3, r4);
    L7:
        return r4;
    }

    public static float getFloat(Context r1, String r2, String r3, float r4) {
        if (r1 != null) goto L8;
        return r4;
    L8:
        return r1.getSharedPreferences(r2, 0).getFloat(r3, r4);
    L7:
        return r4;
    }

    public static int getInt(Context r1, String r2, String r3, int r4) {
        if (r1 != null) goto L8;
        return r4;
    L8:
        return r1.getSharedPreferences(r2, 0).getInt(r3, r4);
    L7:
        return r4;
    }

    public static Long getLong(Context r2, String r3, String r4, Long r5) {
        if (r2 != null) goto L9;
        return 0L;
    L9:
        return Long.valueOf(r2.getSharedPreferences(r3, 0).getLong(r4, r5.longValue()));
    L8:
        return r5;
    }

    public static String getString(Context r1, String r2, String r3, String r4) {
        if (r1 != null) goto L9;
        return null;
    L9:
        return r1.getSharedPreferences(r2, 0).getString(r3, r4);
    L8:
        return r4;
    }

    public static void putBoolean(Context r1, String r2, String r3, boolean r4) {
        if (r1 != null) goto L8;
        return;
    L8:
        SharedPreferences.Editor r5 = r1.getSharedPreferences(r2, 0).edit();     // Catch: Throwable -> L7
        r5.putBoolean(r3, r4);     // Catch: Throwable -> L7
        r5.apply();     // Catch: Throwable -> L7
        return;
    }

    public static void putFloat(Context r1, String r2, String r3, float r4) {
        if (r1 != null) goto L8;
        return;
    L8:
        SharedPreferences.Editor r5 = r1.getSharedPreferences(r2, 0).edit();     // Catch: Throwable -> L7
        r5.putFloat(r3, r4);     // Catch: Throwable -> L7
        r5.apply();     // Catch: Throwable -> L7
        return;
    }

    public static void putInt(Context r1, String r2, String r3, int r4) {
        if (r1 != null) goto L8;
        return;
    L8:
        SharedPreferences.Editor r5 = r1.getSharedPreferences(r2, 0).edit();     // Catch: Throwable -> L7
        r5.putInt(r3, r4);     // Catch: Throwable -> L7
        r5.apply();     // Catch: Throwable -> L7
        return;
    }

    public static void putLong(Context r1, String r2, String r3, long r4) {
        if (r1 != null) goto L8;
        return;
    L8:
        SharedPreferences.Editor r5 = r1.getSharedPreferences(r2, 0).edit();     // Catch: Throwable -> L7
        r5.putLong(r3, r4);     // Catch: Throwable -> L7
        r5.apply();     // Catch: Throwable -> L7
        return;
    }

    public static void putString(Context r1, String r2, String r3, String r4) {
        if (r1 != null) goto L8;
        return;
    L8:
        SharedPreferences.Editor r5 = r1.getSharedPreferences(r2, 0).edit();     // Catch: Throwable -> L7
        r5.putString(r3, String.valueOf(r4));     // Catch: Throwable -> L7
        r5.apply();     // Catch: Throwable -> L7
        return;
    }
}
