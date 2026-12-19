package com.huawei.secure.android.common.ssl.util;

import android.content.Context;
import android.content.SharedPreferences;
import android.os.Build;

/* JADX INFO: loaded from: classes4.dex */
public class i {
    private static SharedPreferences b;

    static {
    }

    public i() {
    }

    public static int a(String r0, int r1, Context r2) {
        return b(r2).getInt(r0, r1);
    }

    public static long a(String r0, long r1, Context r3) {
        return b(r3).getLong(r0, r1);
    }

    public static String a(String r0, String r1, Context r2) {
        return b(r2).getString(r0, r1);
    }

    public static void a(Context r0) {
        b(r0).edit().clear().apply();
    }

    public static void a(String r0, Context r1) {
        b(r1).edit().remove(r0).apply();
    }

    public static synchronized SharedPreferences b(Context r4) {
        monitor-enter(i.class);
    L14:
        th = move-exception;
        throw th;
    L5:
        if (b == null) goto L7;
    L11:
        SharedPreferences r5 = b;     // Catch: Throwable -> L14
        monitor-exit(i.class);
        return r5;
    L7:
        if (Build.VERSION.SDK_INT < 24) goto L10;
        SharedPreferences r6 = androidx.core.content.e.a(r4).getSharedPreferences("aegis", 0);     // Catch: Throwable -> L14
    L9:
        b = r6;     // Catch: Throwable -> L14
        goto L11
    L10:
        r6 = r4.getApplicationContext().getSharedPreferences("aegis", 0);     // Catch: Throwable -> L14
        goto L9
    }

    public static void b(String r0, int r1, Context r2) {
        b(r2).edit().putInt(r0, r1).apply();
    }

    public static void b(String r0, long r1, Context r3) {
        b(r3).edit().putLong(r0, r1).apply();
    }

    public static void b(String r0, String r1, Context r2) {
        b(r2).edit().putString(r0, r1).apply();
    }
}
