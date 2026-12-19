package com.applovin.impl;

/* JADX INFO: loaded from: classes.dex */
public class a4 {
    private final j3 a;
    private boolean b;

    public a4() {
        this(j3.a);
    }

    public a4(j3 r1) {
        this.a = r1;
    }

    public synchronized void a() {
        monitor-enter(this);
    L12:
    L9:
        th = move-exception;
        throw th;
    L4:
        if (this.b == true) goto L7;
        wait();     // Catch: Throwable -> L9
        goto L12
    L7:
        monitor-exit(this);
    }

    public synchronized void b() {
        monitor-enter(this);
        boolean r0 = false;
    L16:
    L13:
        th = move-exception;
        throw th;
    L5:
        if (this.b == true) goto L9;
        wait();     // Catch: InterruptedException -> L8 Throwable -> L13
    L8:
        r0 = true;
        goto L16
    L9:
        if (r0 == false) goto L11;
        Thread.currentThread().interrupt();     // Catch: Throwable -> L13
    L11:
        monitor-exit(this);
    }

    public synchronized boolean c() {
        monitor-enter(this);
        boolean r0 = this.b;     // Catch: Throwable -> L6
        this.b = false;     // Catch: Throwable -> L6
        monitor-exit(this);
        return r0;
    L6:
        th = move-exception;
        throw th;
    }

    public synchronized boolean d() {
        monitor-enter(this);
        boolean r0 = this.b;     // Catch: Throwable -> L6
        monitor-exit(this);
        return r0;
    L6:
        th = move-exception;
        throw th;
    }

    public synchronized boolean e() {
        monitor-enter(this);
    L12:
        th = move-exception;
        throw th;
    L4:
        if (this.b == false) goto L9;
        monitor-exit(this);
        return false;
    L9:
        this.b = true;     // Catch: Throwable -> L12
        notifyAll();     // Catch: Throwable -> L12
        monitor-exit(this);
        return true;
    }
}
