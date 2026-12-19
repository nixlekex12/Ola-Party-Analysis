package com.applovin.impl;

import java.util.Arrays;

/* JADX INFO: loaded from: classes.dex */
public final class p5 implements n0 {
    private final boolean a;
    private final int b;
    private final byte[] c;
    private final m0[] d;
    private int e;
    private int f;
    private int g;
    private m0[] h;

    public p5(boolean r2, int r3) {
        this(r2, r3, 0);
    }

    public p5(boolean r6, int r7, int r8) {
        int r0 = 0;
        if (r7 <= 0) goto L5;
        boolean r2 = true;
    L6:
        a1.a(r2);
        if (r8 < 0) goto L9;
        boolean r3 = true;
    L10:
        a1.a(r3);
        this.a = r6;
        this.b = r7;
        this.g = r8;
        this.h = new m0[r8 + 100];
        if (r8 <= 0) goto L15;
        this.c = new byte[r8 * r7];
    L13:
        if (r0 >= r8) goto L16;
        m0[] r4 = this.h;
        byte[] r5 = this.c;
        r4[r0] = new m0(r5, r0 * r7);
        r0 = r0 + 1;
    L16:
        this.d = new m0[1];
        return;
    L15:
        this.c = null;
        goto L16
    L9:
        r3 = false;
        goto L10
    L5:
        r2 = false;
        goto L6
    }

    @Override // com.applovin.impl.n0
    public synchronized void a() {
        monitor-enter(this);
        int r1 = 0;
        int r0 = Math.max(0, yp.a(this.e, this.b) - this.f);     // Catch: Throwable -> L25
        int r2 = this.g;     // Catch: Throwable -> L25
        if (r0 < r2) goto L8;
        monitor-exit(this);
        return;
    L8:
        if (this.c == null) goto L22;
        int r3 = r2 - 1;     // Catch: Throwable -> L25
    L10:
        if (r1 > r3) goto L18;
        m0 r4 = (m0) a1.a(this.h[r1]);     // Catch: Throwable -> L25
        if (r4.a == this.c) goto L13;
        m0 r5 = (m0) a1.a(this.h[r3]);     // Catch: Throwable -> L25
        if (r5.a != this.c) goto L16;
        m0[] r6 = this.h;     // Catch: Throwable -> L25
        r6[r1] = r5;     // Catch: Throwable -> L25
        r6[r3] = r4;     // Catch: Throwable -> L25
        r3 = r3 - 1;     // Catch: Throwable -> L25
        r1 = r1 + 1;     // Catch: Throwable -> L25
        goto L10
    L16:
        r3 = r3 - 1;     // Catch: Throwable -> L25
        goto L10
    L13:
        r1 = r1 + 1;     // Catch: Throwable -> L25
        goto L10
    L18:
        r0 = Math.max(r0, r1);     // Catch: Throwable -> L25
        if (r0 < this.g) goto L22;
        monitor-exit(this);
        return;
    L22:
        Arrays.fill(this.h, r0, this.g, null);     // Catch: Throwable -> L25
        this.g = r0;     // Catch: Throwable -> L25
        monitor-exit(this);
        return;
    L25:
        th = move-exception;
        throw th;
    }

    public synchronized void a(int r2) {
        monitor-enter(this);
    L12:
        th = move-exception;
        throw th;
    L4:
        if (r2 >= this.e) goto L6;
        boolean r0 = true;
    L7:
        this.e = r2;     // Catch: Throwable -> L12
        if (r0 == false) goto L10;
        a();     // Catch: Throwable -> L12
    L10:
        monitor-exit(this);
        return;
    L6:
        r0 = false;
        goto L7
    }

    @Override // com.applovin.impl.n0
    public synchronized void a(m0 r3) {
        monitor-enter(this);
        m0[] r0 = this.d;     // Catch: Throwable -> L6
        r0[0] = r3;     // Catch: Throwable -> L6
        a(r0);     // Catch: Throwable -> L6
        monitor-exit(this);
        return;
    L6:
        th = move-exception;
        throw th;
    }

    @Override // com.applovin.impl.n0
    public synchronized void a(m0[] r7) {
        monitor-enter(this);
        int r0 = this.g;     // Catch: Throwable -> L12
        int r1 = r7.length + r0;     // Catch: Throwable -> L12
        m0[] r2 = this.h;     // Catch: Throwable -> L12
        if (r1 < r2.length) goto L6;
        this.h = (m0[]) Arrays.copyOf(r2, Math.max(r2.length * 2, r0 + r7.length));     // Catch: Throwable -> L12
    L6:
        int r3 = r7.length;     // Catch: Throwable -> L12
        int r4 = 0;
    L7:
        if (r4 >= r3) goto L9;
        m0 r5 = r7[r4];     // Catch: Throwable -> L12
        m0[] r6 = this.h;     // Catch: Throwable -> L12
        int r8 = this.g;     // Catch: Throwable -> L12
        this.g = r8 + 1;     // Catch: Throwable -> L12
        r6[r8] = r5;     // Catch: Throwable -> L12
        r4 = r4 + 1;     // Catch: Throwable -> L12
        goto L7
    L9:
        this.f -= r7.length;     // Catch: Throwable -> L12
        notifyAll();     // Catch: Throwable -> L12
        monitor-exit(this);
        return;
    L12:
        th = move-exception;
        throw th;
    }

    @Override // com.applovin.impl.n0
    public synchronized m0 b() {
        monitor-enter(this);
        this.f++;     // Catch: Throwable -> L9
        int r0 = this.g;     // Catch: Throwable -> L9
        if (r0 <= 0) goto L6;
        m0[] r1 = this.h;     // Catch: Throwable -> L9
        int r2 = r0 - 1;     // Catch: Throwable -> L9
        this.g = r2;     // Catch: Throwable -> L9
        m0 r3 = (m0) a1.a(r1[r2]);     // Catch: Throwable -> L9
        this.h[this.g] = null;     // Catch: Throwable -> L9
    L7:
        monitor-exit(this);
        return r3;
    L6:
        r3 = new m0(new byte[this.b], 0);     // Catch: Throwable -> L9
    L9:
        th = move-exception;
        throw th;
    }

    @Override // com.applovin.impl.n0
    public int c() {
        return this.b;
    }

    public synchronized int d() {
        monitor-enter(this);
        int r0 = this.f * this.b;
        monitor-exit(this);
        return r0;
    L7:
        th = move-exception;
        throw th;
    }

    public synchronized void e() {
        monitor-enter(this);
    L8:
        th = move-exception;
        throw th;
    L4:
        if (this.a == false) goto L6;
        a(0);     // Catch: Throwable -> L8
    L6:
        monitor-exit(this);
    }
}
