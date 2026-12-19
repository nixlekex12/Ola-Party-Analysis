package com.applovin.impl;

import java.util.Arrays;

/* JADX INFO: loaded from: classes.dex */
public final class fo {
    private long[] a;
    private Object[] b;
    private int c;
    private int d;

    public fo() {
        this(10);
    }

    public fo(int r2) {
        this.a = new long[r2];
        this.b = a(r2);
    }

    private Object a(long r9, boolean r11) {
        Object r0 = null;
        long r1 = Long.MAX_VALUE;
    L4:
        if (this.d <= 0) goto L12;
        long r3 = r9 - this.a[this.c];
        if (r3 >= 0) goto L11;
        if (r11 == true) goto L12;
        if ((-r3) >= r1) goto L12;
    L11:
        r0 = d();
        r1 = r3;
    L12:
        return r0;
    }

    private void a(long r4) {
        int r0 = this.d;
        if (r0 > 0) goto L5;
        return;
    L5:
        if (r4 > this.a[((this.c + r0) - 1) % this.b.length]) goto L9;
        a();
        return;
    }

    private static Object[] a(int r0) {
        return new Object[r0];
    }

    private void b() {
        int r0 = this.b.length;
        if (this.d >= r0) goto L5;
        return;
    L5:
        int r1 = r0 * 2;
        long[] r2 = new long[r1];
        Object[] r3 = a(r1);
        int r4 = this.c;
        int r5 = r0 - r4;
        System.arraycopy(this.a, r4, r2, 0, r5);
        System.arraycopy(this.b, this.c, r3, 0, r5);
        int r6 = this.c;
        if (r6 <= 0) goto L8;
        System.arraycopy(this.a, 0, r2, r5, r6);
        System.arraycopy(this.b, 0, r3, r5, this.c);
    L8:
        this.a = r2;
        this.b = r3;
        this.c = 0;
    }

    private void b(long r5, Object r7) {
        int r0 = this.c;
        int r1 = this.d;
        Object[] r2 = this.b;
        int r3 = (r0 + r1) % r2.length;
        this.a[r3] = r5;
        r2[r3] = r7;
        this.d = r1 + 1;
    }

    private Object d() {
        if (this.d <= 0) goto L5;
        boolean r0 = true;
    L6:
        a1.b(r0);
        Object[] r1 = this.b;
        int r2 = this.c;
        Object r3 = r1[r2];
        r1[r2] = null;
        this.c = (r2 + 1) % r1.length;
        this.d--;
        return r3;
    L5:
        r0 = false;
        goto L6
    }

    public synchronized void a() {
        monitor-enter(this);
        this.c = 0;     // Catch: Throwable -> L7
        this.d = 0;     // Catch: Throwable -> L7
        Arrays.fill(this.b, null);     // Catch: Throwable -> L7
        monitor-exit(this);
        return;
    L7:
        th = move-exception;
        throw th;
    }

    public synchronized void a(long r1, Object r3) {
        monitor-enter(this);
        a(r1);     // Catch: Throwable -> L6
        b();     // Catch: Throwable -> L6
        b(r1, r3);     // Catch: Throwable -> L6
        monitor-exit(this);
        return;
    L6:
        th = move-exception;
        throw th;
    }

    public synchronized Object b(long r2) {
        monitor-enter(this);
        Object r3 = a(r2, false);     // Catch: Throwable -> L7
        monitor-exit(this);
        return r3;
    L7:
        th = move-exception;
        throw th;
    }

    public synchronized Object c() {
        monitor-enter(this);
    L9:
        th = move-exception;
        throw th;
    L4:
        if (this.d != 0) goto L6;
        Object r0 = null;
    L7:
        monitor-exit(this);
        return r0;
    L6:
        r0 = d();     // Catch: Throwable -> L9
        goto L7
    }

    public synchronized Object c(long r2) {
        monitor-enter(this);
        Object r3 = a(r2, true);     // Catch: Throwable -> L7
        monitor-exit(this);
        return r3;
    L7:
        th = move-exception;
        throw th;
    }

    public synchronized int e() {
        monitor-enter(this);
        int r0 = this.d;     // Catch: Throwable -> L6
        monitor-exit(this);
        return r0;
    L6:
        th = move-exception;
        throw th;
    }
}
