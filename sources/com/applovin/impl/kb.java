package com.applovin.impl;

import java.util.NoSuchElementException;

/* JADX INFO: loaded from: classes.dex */
final class kb {
    private int a;
    private int b;
    private int c;
    private int[] d;
    private int e;

    public kb() {
        this.a = 0;
        this.b = -1;
        this.c = 0;
        this.d = new int[16];
        this.e = 15;
    }

    private void b() {
        int[] r0 = this.d;
        int r1 = r0.length << 1;
        if (r1 < 0) goto L7;
        int[] r2 = new int[r1];
        int r3 = r0.length;
        int r4 = this.a;
        int r5 = r3 - r4;
        System.arraycopy(r0, r4, r2, 0, r5);
        System.arraycopy(this.d, 0, r2, r5, r4);
        this.a = 0;
        this.b = this.c - 1;
        this.d = r2;
        this.e = r1 - 1;
        return;
    L7:
        throw new IllegalStateException();
    }

    public void a() {
        this.a = 0;
        this.b = -1;
        this.c = 0;
    }

    public void a(int r3) {
        if (this.c != this.d.length) goto L5;
        b();
    L5:
        int r0 = (this.b + 1) & this.e;
        this.b = r0;
        this.d[r0] = r3;
        this.c++;
    }

    public boolean c() {
        if (this.c != 0) goto L5;
        return true;
    L5:
        return false;
    }

    public int d() {
        int r0 = this.c;
        if (r0 == 0) goto L7;
        int[] r1 = this.d;
        int r2 = this.a;
        int r3 = r1[r2];
        this.a = (r2 + 1) & this.e;
        this.c = r0 - 1;
        return r3;
    L7:
        throw new NoSuchElementException();
    }
}
