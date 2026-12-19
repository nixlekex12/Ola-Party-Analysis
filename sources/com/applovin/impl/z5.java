package com.applovin.impl;

import java.io.EOFException;
import java.io.InterruptedIOException;
import java.util.Arrays;

/* JADX INFO: loaded from: classes.dex */
public final class z5 implements j8 {
    private final byte[] a;
    private final e5 b;
    private final long c;
    private long d;
    private byte[] e;
    private int f;
    private int g;

    public z5(e5 r1, long r2, long r4) {
        this.b = r1;
        this.d = r2;
        this.c = r4;
        this.e = new byte[65536];
        this.a = new byte[4096];
    }

    private int a(byte[] r2, int r3, int r4, int r5, boolean r6) {
        if (Thread.interrupted() == true) goto L14;
        int r7 = this.b.a(r2, r3 + r5, r4 - r5);
        if (r7 != (-1)) goto L12;
        if (r5 != 0) goto L10;
        if (r6 == false) goto L10;
        return -1;
    L10:
        throw new EOFException();
    L12:
        return r5 + r7;
    L14:
        throw new InterruptedIOException();
    }

    private void d(int r5) {
        if (r5 == (-1)) goto L6;
        this.d += (long) r5;
        return;
    }

    private int e(byte[] r3, int r4, int r5) {
        int r0 = this.g;
        if (r0 != 0) goto L5;
        return 0;
    L5:
        int r6 = Math.min(r0, r5);
        System.arraycopy(this.e, 0, r3, r4, r6);
        g(r6);
        return r6;
    }

    private void e(int r4) {
        int r0 = this.f + r4;
        byte[] r5 = this.e;
        if (r0 <= r5.length) goto L6;
        int r6 = yp.a(r5.length * 2, 65536 + r0, r0 + 524288);
        this.e = Arrays.copyOf(this.e, r6);
        return;
    }

    private int f(int r2) {
        int r3 = Math.min(this.g, r2);
        g(r3);
        return r3;
    }

    private void g(int r6) {
        int r0 = this.g - r6;
        this.g = r0;
        this.f = 0;
        byte[] r2 = this.e;
        if (r0 >= (r2.length - 524288)) goto L5;
        byte[] r3 = new byte[65536 + r0];
    L6:
        System.arraycopy(r2, r6, r3, 0, r0);
        this.e = r3;
        return;
    L5:
        r3 = r2;
        goto L6
    }

    @Override // com.applovin.impl.j8, com.applovin.impl.e5
    public int a(byte[] r8, int r9, int r10) {
        int r0 = e(r8, r9, r10);
        if (r0 != 0) goto L5;
        r0 = a(r8, r9, r10, 0, true);
    L5:
        d(r0);
        return r0;
    }

    @Override // com.applovin.impl.j8
    public long a() {
        return this.c;
    }

    @Override // com.applovin.impl.j8
    public void a(int r2) {
        b(r2, false);
    }

    @Override // com.applovin.impl.j8
    public boolean a(int r8, boolean r9) {
        e(r8);
        int r5 = this.g - this.f;
    L3:
        if (r5 >= r8) goto L9;
        r5 = a(this.e, this.f, r8, r5, r9);
        if (r5 == (-1)) goto L6;
        this.g = this.f + r5;
        goto L3
    L6:
        return false;
    L9:
        this.f += r8;
        return true;
    }

    @Override // com.applovin.impl.j8
    public boolean a(byte[] r8, int r9, int r10, boolean r11) {
        int r5 = e(r8, r9, r10);
    L4:
        if (r5 >= r10) goto L7;
        if (r5 == (-1)) goto L7;
        r5 = a(r8, r9, r10, r5, r11);
    L7:
        d(r5);
        if (r5 == (-1)) goto L10;
        return true;
    L10:
        return false;
    }

    @Override // com.applovin.impl.j8
    public int b(int r8) {
        int r0 = f(r8);
        if (r0 != 0) goto L5;
        byte[] r2 = this.a;
        r0 = a(r2, 0, Math.min(r8, r2.length), 0, true);
    L5:
        d(r0);
        return r0;
    }

    @Override // com.applovin.impl.j8
    public int b(byte[] r8, int r9, int r10) {
        e(r10);
        int r0 = this.g;
        int r3 = this.f;
        int r1 = r0 - r3;
        if (r1 != 0) goto L8;
        int r11 = a(this.e, r3, r10, 0, true);
        if (r11 != (-1)) goto L7;
        return -1;
    L7:
        this.g += r11;
    L9:
        System.arraycopy(this.e, this.f, r8, r9, r11);
        this.f += r11;
        return r11;
    L8:
        r11 = Math.min(r10, r1);
        goto L9
    }

    @Override // com.applovin.impl.j8
    public void b() {
        this.f = 0;
    }

    public boolean b(int r8, boolean r9) {
        int r5 = f(r8);
    L4:
        if (r5 >= r8) goto L7;
        if (r5 == (-1)) goto L7;
        int r4 = Math.min(r8, this.a.length + r5);
        r5 = a(this.a, -r5, r4, r5, r9);
    L7:
        d(r5);
        if (r5 == (-1)) goto L10;
        return true;
    L10:
        return false;
    }

    @Override // com.applovin.impl.j8
    public boolean b(byte[] r2, int r3, int r4, boolean r5) {
        if (a(r4, r5) == true) goto L6;
        return false;
    L6:
        System.arraycopy(this.e, this.f - r4, r2, r3, r4);
        return true;
    }

    @Override // com.applovin.impl.j8
    public void c(int r2) {
        a(r2, false);
    }

    @Override // com.applovin.impl.j8
    public void c(byte[] r2, int r3, int r4) {
        b(r2, r3, r4, false);
    }

    @Override // com.applovin.impl.j8
    public long d() {
        return this.d + ((long) this.f);
    }

    @Override // com.applovin.impl.j8
    public void d(byte[] r2, int r3, int r4) {
        a(r2, r3, r4, false);
    }

    @Override // com.applovin.impl.j8
    public long f() {
        return this.d;
    }
}
