package com.yy.hago.xlog;

/* JADX INFO: loaded from: classes5.dex */
public class h {
    private volatile int a;

    public h() {
    }

    public void a() {
        this.a = 2;
    }

    public synchronized void b() {
        monitor-enter(this);
    L8:
        th = move-exception;
        throw th;
    L4:
        if (this.a == 2) goto L6;
        this.a = 2;     // Catch: Throwable -> L8
        notify();     // Catch: Throwable -> L8
    L6:
        monitor-exit(this);
    }

    public synchronized boolean c() {
        monitor-enter(this);
    L16:
        th = move-exception;
        throw th;
    L5:
        if (this.a != 1) goto L20;
        monitor-exit(this);
        return true;
    L20:
        this.a = 1;     // Catch: Exception -> L11 Throwable -> L16
        wait(3000);     // Catch: Exception -> L11 Throwable -> L16
        monitor-exit(this);
        return true;
    L12:
        this.a = 2;     // Catch: Throwable -> L16
        return false;
    }
}
