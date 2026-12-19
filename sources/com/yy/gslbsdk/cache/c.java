package com.yy.gslbsdk.cache;

/* JADX INFO: loaded from: classes5.dex */
public class c {
    private final String a;
    private long b;
    private int c;
    private boolean d;

    public c(String r1) {
        this.a = r1;
    }

    public String a() {
        return this.a;
    }

    public synchronized long b() {
        monitor-enter(this);
        long r0 = this.b;     // Catch: Throwable -> L6
        monitor-exit(this);
        return r0;
    L6:
        th = move-exception;
        throw th;
    }

    public synchronized boolean c() {
        monitor-enter(this);
        boolean r2 = true;
        if (this.c >= com.yy.gslbsdk.util.c.k) goto L11;
        String r0 = this.a;     // Catch: Throwable -> L13
        if (r0 == null) goto L11;
        if (r0.trim().length() < 1) goto L11;
        r2 = false;
    L11:
        monitor-exit(this);
        return r2;
    L13:
        th = move-exception;
        throw th;
    }

    public synchronized void d(boolean r2) {
        monitor-enter(this);
    L11:
        th = move-exception;
        throw th;
    L4:
        if (this.d == false) goto L8;
        if (r2 == false) goto L7;
        this.c++;     // Catch: Throwable -> L11
        goto L8
    L7:
        this.c = 0;     // Catch: Throwable -> L11
    L8:
        this.d = r2;     // Catch: Throwable -> L11
        monitor-exit(this);
    }

    public synchronized void e(long r4) {
        monitor-enter(this);
        this.b = r4;     // Catch: Throwable -> L8
        if (r4 <= com.yy.gslbsdk.util.c.H) goto L6;
        d(true);     // Catch: Throwable -> L8
    L6:
        monitor-exit(this);
        return;
    L8:
        th = move-exception;
        throw th;
    }

    public boolean equals(Object r3) {
        if (this != r3) goto L5;
        return true;
    L5:
        if (r3 != null) goto L7;
        return false;
    L7:
        if (getClass() == r3.getClass()) goto L10;
        return false;
    L10:
        return this.a.equals(((c) r3).a);
    }

    public int hashCode() {
        return this.a.hashCode();
    }
}
