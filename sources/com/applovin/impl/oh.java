package com.applovin.impl;

import android.os.Looper;
import java.util.concurrent.TimeoutException;

/* JADX INFO: loaded from: classes.dex */
public final class oh {
    private final b a;
    private final a b;
    private final j3 c;
    private final go d;
    private int e;
    private Object f;
    private Looper g;
    private int h;
    private long i;
    private boolean j;
    private boolean k;
    private boolean l;
    private boolean m;
    private boolean n;

    public interface a {
        void a(oh r1);
    }

    public interface b {
        void a(int r1, Object r2);
    }

    public oh(a r1, b r2, go r3, int r4, j3 r5, Looper r6) {
        this.b = r1;
        this.a = r2;
        this.d = r3;
        this.g = r6;
        this.c = r5;
        this.h = r4;
        this.i = -9223372036854775807L;
        this.j = true;
    }

    public oh a(int r2) {
        a1.b(!this.k);
        this.e = r2;
        return this;
    }

    public oh a(Object r2) {
        a1.b(!this.k);
        this.f = r2;
        return this;
    }

    public synchronized void a(boolean r2) {
        monitor-enter(this);
        this.l = r2 | this.l;     // Catch: Throwable -> L6
        this.m = true;     // Catch: Throwable -> L6
        notifyAll();     // Catch: Throwable -> L6
        monitor-exit(this);
        return;
    L6:
        th = move-exception;
        throw th;
    }

    public boolean a() {
        return this.j;
    }

    public synchronized boolean a(long r7) {
        monitor-enter(this);
        a1.b(this.k);     // Catch: Throwable -> L19
        if (this.g.getThread() == Thread.currentThread()) goto L6;
        boolean r0 = true;
    L7:
        a1.b(r0);     // Catch: Throwable -> L19
        long r1 = this.c.c() + r7;     // Catch: Throwable -> L19
    L8:
        boolean r2 = this.m;     // Catch: Throwable -> L19
        if (r2 == true) goto L13;
        if (r7 <= 0) goto L13;
        this.c.b();     // Catch: Throwable -> L19
        wait(r7);     // Catch: Throwable -> L19
        r7 = r1 - this.c.c();     // Catch: Throwable -> L19
    L13:
        if (r2 == false) goto L18;
        boolean r8 = this.l;     // Catch: Throwable -> L19
        monitor-exit(this);
        return r8;
    L18:
        throw new TimeoutException("Message delivery timed out.");     // Catch: Throwable -> L19
    L6:
        r0 = false;
    L19:
        th = move-exception;
        throw th;
    }

    public Looper b() {
        return this.g;
    }

    public Object c() {
        return this.f;
    }

    public long d() {
        return this.i;
    }

    public b e() {
        return this.a;
    }

    public go f() {
        return this.d;
    }

    public int g() {
        return this.e;
    }

    public int h() {
        return this.h;
    }

    public synchronized boolean i() {
        monitor-enter(this);
        boolean r0 = this.n;     // Catch: Throwable -> L6
        monitor-exit(this);
        return r0;
    L6:
        th = move-exception;
        throw th;
    }

    public oh j() {
        a1.b(!this.k);
        if (this.i != (-9223372036854775807L)) goto L5;
        a1.a(this.j);
    L5:
        this.k = true;
        this.b.a(this);
        return this;
    }
}
