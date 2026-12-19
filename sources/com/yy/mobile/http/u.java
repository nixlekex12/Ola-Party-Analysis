package com.yy.mobile.http;

import android.content.Context;

/* JADX INFO: loaded from: classes10.dex */
public class u {
    private static u c;
    private v a;
    private boolean b;

    private u() {
    }

    public static synchronized u c() {
        monitor-enter(u.class);
    L10:
        th = move-exception;
        throw th;
    L5:
        if (c != null) goto L7;
        c = new u();     // Catch: Throwable -> L10
    L7:
        u r1 = c;     // Catch: Throwable -> L10
        monitor-exit(u.class);
        return r1;
    }

    public synchronized void a(Context r5, String r6) {
        monitor-enter(this);
        b(r5, r6, new t[]{null});     // Catch: Throwable -> L7
        this.b = true;     // Catch: Throwable -> L7
        monitor-exit(this);
        return;
    L7:
        th = move-exception;
        throw th;
    }

    public synchronized void b(Context r3, String r4, t... r5) {
        monitor-enter(this);
        this.a = new j(1, "Http_");     // Catch: Throwable -> L14
        if (r5 == null) goto L11;
        int r6 = r5.length;     // Catch: Throwable -> L14
        int r7 = 0;
    L6:
        if (r7 >= r6) goto L11;
        t r0 = r5[r7];     // Catch: Throwable -> L14
        if (r0 == null) goto L10;
        this.a.d(r0);     // Catch: Throwable -> L14
    L10:
        r7 = r7 + 1;     // Catch: Throwable -> L14
    L11:
        this.a.c(com.yy.base.g.f);     // Catch: Throwable -> L14
        this.a.start();     // Catch: Throwable -> L14
        monitor-exit(this);
        return;
    L14:
        th = move-exception;
        throw th;
    }

    public Request d(Request r2) {
        this.a.b(r2);
        return r2;
    }
}
