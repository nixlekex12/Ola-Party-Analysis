package com.yy.hiidostatis.inner.util;

import android.annotation.SuppressLint;
import android.content.Context;
import android.content.SharedPreferences;

/* JADX INFO: loaded from: classes5.dex */
@SuppressLint({"NewApi"})
public class g {
    private String a;
    private boolean b;
    private Object c;
    private SharedPreferences d;

    public g(String r2) {
        this.c = new Object();
        this.d = null;
        this.a = r2;
    }

    public g(String r2, boolean r3) {
        this.c = new Object();
        this.d = null;
        this.a = r2;
        this.b = r3;
    }

    private SharedPreferences e(Context r4) {
        SharedPreferences r0 = this.d;
        if (r0 == null) goto L5;
        return r0;
    L5:
        Object r1 = this.c;
        monitor-enter(r1);
        SharedPreferences r2 = this.d;     // Catch: Throwable -> L18
        if (r2 == null) goto L12;
        monitor-exit(r1);     // Catch: Throwable -> L18
        return r2;
    L12:
        if (this.b == false) goto L14;
        String r3 = h.b(r4, this.a);     // Catch: Throwable -> L18
    L15:
        SharedPreferences r5 = r4.getSharedPreferences(r3, 0);     // Catch: Throwable -> L18
        this.d = r5;     // Catch: Throwable -> L18
        monitor-exit(r1);     // Catch: Throwable -> L18
        return r5;
    L14:
        r3 = this.a;     // Catch: Throwable -> L18
    L18:
        th = move-exception;
        throw th;
    }

    public void a(Context r1, String r2) {
        SharedPreferences.Editor r3 = e(r1).edit();
        r3.remove(r2);
        r3.apply();
    }

    public int b(Context r1, String r2, int r3) {
        return e(r1).getInt(r2, r3);
    }

    public long c(Context r1, String r2, long r3) {
        return e(r1).getLong(r2, r3);
    }

    public String d(Context r1, String r2, String r3) {
        return e(r1).getString(r2, r3);
    }

    public void f(Context r1, String r2, int r3) {
        e(r1).edit().putInt(r2, r3).apply();
    }

    public void g(Context r1, String r2, long r3) {
        e(r1).edit().putLong(r2, r3).apply();
    }

    public void h(Context r1, String r2, String r3) {
        e(r1).edit().putString(r2, r3).apply();
    }
}
