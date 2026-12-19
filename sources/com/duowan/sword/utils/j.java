package com.duowan.sword.utils;

import android.annotation.SuppressLint;
import android.content.Context;
import android.content.SharedPreferences;
import androidx.annotation.NonNull;
import java.util.HashMap;
import java.util.Map;

/* JADX INFO: loaded from: classes2.dex */
@SuppressLint({"ApplySharedPref"})
public final class j {
    private static final Map<String, j> b = null;
    private SharedPreferences a;

    static {
        b = new HashMap();
    }

    private j(Context r1, String r2, int r3) {
        this.a = r1.getSharedPreferences(r2, r3);
    }

    public static j c(Context r1, String r2) {
        return d(r1, r2, 0);
    }

    public static j d(Context r3, String r4, int r5) {
        if (h(r4) == false) goto L5;
        r4 = "spUtils";
    L5:
        Map<String, j> r0 = b;
        j r1 = r0.get(r4);
        if (r1 == null) goto L8;
    L17:
        return r1;
    L8:
        monitor-enter(j.class);
        r1 = r0.get(r4);     // Catch: Throwable -> L14
        if (r1 != null) goto L12;
        r1 = new j(r3, r4, r5);     // Catch: Throwable -> L14
        r0.put(r4, r1);     // Catch: Throwable -> L14
    L12:
        monitor-exit(j.class);     // Catch: Throwable -> L14
    L14:
        th = move-exception;
        throw th;
    }

    private static boolean h(String r5) {
        if (r5 != null) goto L5;
        return true;
    L5:
        int r1 = r5.length();
        int r3 = 0;
    L6:
        if (r3 >= r1) goto L11;
        if (Character.isWhitespace(r5.charAt(r3)) == false) goto L9;
        r3 = r3 + 1;
        goto L6
    L9:
        return false;
    L11:
        return true;
    }

    public boolean a(@NonNull String r2, boolean r3) {
        return this.a.getBoolean(r2, r3);
    }

    public float b(@NonNull String r2, float r3) {
        return this.a.getFloat(r2, r3);
    }

    public int e(@NonNull String r2, int r3) {
        return this.a.getInt(r2, r3);
    }

    public long f(@NonNull String r2, long r3) {
        return this.a.getLong(r2, r3);
    }

    public String g(@NonNull String r2, String r3) {
        return this.a.getString(r2, r3);
    }

    public void i(@NonNull String r2, float r3) {
        j(r2, r3, false);
    }

    public void j(@NonNull String r1, float r2, boolean r3) {
        if (r3 == false) goto L4;
        this.a.edit().putFloat(r1, r2).commit();
        return;
    L4:
        this.a.edit().putFloat(r1, r2).apply();
    }

    public void k(@NonNull String r2, int r3) {
        l(r2, r3, false);
    }

    public void l(@NonNull String r1, int r2, boolean r3) {
        if (r3 == false) goto L4;
        this.a.edit().putInt(r1, r2).commit();
        return;
    L4:
        this.a.edit().putInt(r1, r2).apply();
    }

    public void m(@NonNull String r2, long r3) {
        n(r2, r3, false);
    }

    public void n(@NonNull String r1, long r2, boolean r4) {
        if (r4 == false) goto L4;
        this.a.edit().putLong(r1, r2).commit();
        return;
    L4:
        this.a.edit().putLong(r1, r2).apply();
    }

    public void o(@NonNull String r2, String r3) {
        p(r2, r3, false);
    }

    public void p(@NonNull String r1, String r2, boolean r3) {
        if (r3 == false) goto L4;
        this.a.edit().putString(r1, r2).commit();
        return;
    L4:
        this.a.edit().putString(r1, r2).apply();
    }

    public void q(@NonNull String r2, boolean r3) {
        r(r2, r3, false);
    }

    public void r(@NonNull String r1, boolean r2, boolean r3) {
        if (r3 == false) goto L4;
        this.a.edit().putBoolean(r1, r2).commit();
        return;
    L4:
        this.a.edit().putBoolean(r1, r2).apply();
    }
}
