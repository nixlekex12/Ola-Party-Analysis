package com.applovin.impl;

import java.util.Arrays;

/* JADX INFO: loaded from: classes.dex */
final class tf {
    private final int a;
    private boolean b;
    private boolean c;
    public byte[] d;
    public int e;

    public tf(int r2, int r3) {
        this.a = r2;
        byte[] r4 = new byte[r3 + 3];
        this.d = r4;
        r4[2] = 1;
    }

    public void a(byte[] r4, int r5, int r6) {
        if (this.b == true) goto L5;
        return;
    L5:
        int r7 = r6 - r5;
        byte[] r0 = this.d;
        int r1 = r0.length;
        int r2 = this.e + r7;
        if (r1 >= r2) goto L8;
        this.d = Arrays.copyOf(r0, r2 * 2);
    L8:
        System.arraycopy(r4, r5, this.d, this.e, r7);
        this.e += r7;
    }

    public boolean a() {
        return this.c;
    }

    public boolean a(int r3) {
        if (this.b == true) goto L5;
        return false;
    L5:
        this.e -= r3;
        this.b = false;
        this.c = true;
        return true;
    }

    public void b() {
        this.b = false;
        this.c = false;
    }

    public void b(int r4) {
        boolean r1 = true;
        a1.b(!this.b);
        if (r4 == this.a) goto L6;
        r1 = false;
    L6:
        this.b = r1;
        if (r1 == false) goto L10;
        this.e = 3;
        this.c = false;
        return;
    }
}
