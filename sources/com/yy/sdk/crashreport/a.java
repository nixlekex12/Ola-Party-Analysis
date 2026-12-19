package com.yy.sdk.crashreport;

/* JADX INFO: loaded from: classes10.dex */
public class a {
    private volatile int a;
    private volatile int b;
    private volatile int c;

    public a() {
    }

    public void a(int r2) {
        this.a = 0;
        this.b = 0;
        this.c = r2;
    }

    public synchronized void b() {
        monitor-enter(this);
    L10:
        th = move-exception;
        throw th;
    L4:
        if (this.a == 2) goto L8;
        this.b++;     // Catch: Throwable -> L10
        if (this.b < this.c) goto L8;
        this.a = 2;     // Catch: Throwable -> L10
        notify();     // Catch: Throwable -> L10
    L8:
        monitor-exit(this);
    }

    public synchronized boolean c(int r5) {
        monitor-enter(this);
    L16:
        th = move-exception;
        throw th;
    L5:
        if (this.a == 0) goto L19;
        monitor-exit(this);
        return true;
    L19:
        this.a = 1;     // Catch: Exception -> L11 Throwable -> L16
        wait(r5);     // Catch: Exception -> L11 Throwable -> L16
        monitor-exit(this);
        return true;
    L12:
        this.a = 2;     // Catch: Throwable -> L16
        return false;
    }
}
