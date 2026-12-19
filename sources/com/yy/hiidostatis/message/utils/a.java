package com.yy.hiidostatis.message.utils;

import android.content.Context;
import android.content.SharedPreferences;
import com.yy.hiidostatis.inner.util.h;

/* JADX INFO: loaded from: classes5.dex */
public class a {
    private static a c;
    SharedPreferences a;
    SharedPreferences.Editor b;

    private a(Context r3) {
        SharedPreferences r4 = r3.getSharedPreferences(h.b(r3, "hiido_kv.dat"), 0);
        this.a = r4;
        this.b = r4.edit();
    }

    public static a g() {
        return c;
    }

    public static synchronized void h(Context r2) {
        monitor-enter(a.class);
    L11:
        th = move-exception;
        throw th;
    L5:
        if (c == null) goto L8;
        monitor-exit(a.class);
        return;
    L8:
        c = new a(r2);     // Catch: Throwable -> L11
        monitor-exit(a.class);
    }

    public boolean a() {
        return this.b.commit();
    }

    public int b(String r2, int r3) {
        return this.a.getInt(r2, r3);
    }

    public long c(String r3) {
        return d(r3, 0);
    }

    public long d(String r2, long r3) {
        return this.a.getLong(r2, r3);
    }

    public boolean e(String r2, int r3) {
        this.b.putInt(r2, r3).apply();
        return true;
    }

    public boolean f(String r2, long r3) {
        this.b.putLong(r2, r3).apply();
        return true;
    }
}
