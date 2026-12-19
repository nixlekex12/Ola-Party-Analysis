package com.applovin.impl;

import java.nio.ShortBuffer;
import java.util.Arrays;

/* JADX INFO: loaded from: classes.dex */
final class kk {
    private final int a;
    private final int b;
    private final float c;
    private final float d;
    private final float e;
    private final int f;
    private final int g;
    private final int h;
    private final short[] i;
    private short[] j;
    private int k;
    private short[] l;
    private int m;
    private short[] n;
    private int o;
    private int p;
    private int q;
    private int r;
    private int s;
    private int t;
    private int u;
    private int v;

    public kk(int r1, int r2, float r3, float r4, int r5) {
        this.a = r1;
        this.b = r2;
        this.c = r3;
        this.d = r4;
        this.e = r1 / r5;
        this.f = r1 / 400;
        int r6 = r1 / 65;
        this.g = r6;
        int r7 = r6 * 2;
        this.h = r7;
        this.i = new short[r7];
        int r8 = r7 * r2;
        this.j = new short[r8];
        this.l = new short[r8];
        this.n = new short[r8];
    }

    private int a(int r3) {
        int r0 = Math.min(this.h, this.r);
        a(this.j, r3, r0);
        this.r -= r0;
        return r0;
    }

    private int a(short[] r7, int r8) {
        int r0 = this.a;
        if (r0 <= 4000) goto L5;
        int r1 = r0 / 4000;
    L7:
        if (this.b != 1) goto L10;
        if (r1 != 1) goto L10;
        int r9 = a(r7, r8, this.f, this.g);
    L24:
        if (a(this.u, this.v) == false) goto L26;
        int r10 = this.s;
    L27:
        this.t = this.u;
        this.s = r9;
        return r10;
    L26:
        r10 = r9;
    L10:
        b(r7, r8, r1);
        int r2 = a(this.i, 0, this.f / r1, this.g / r1);
        if (r1 == 1) goto L22;
        int r3 = r2 * r1;
        int r4 = r1 * 4;
        int r5 = r3 - r4;
        int r6 = r3 + r4;
        int r11 = this.f;
        if (r5 >= r11) goto L15;
        r5 = r11;
    L15:
        int r12 = this.g;
        if (r6 <= r12) goto L19;
        r6 = r12;
    L19:
        if (this.b != 1) goto L21;
        r9 = a(r7, r8, r5, r6);
        goto L24
    L21:
        b(r7, r8, 1);
        r9 = a(this.i, 0, r5, r6);
        goto L24
    L22:
        r9 = r2;
        goto L24
    L5:
        r1 = 1;
        goto L7
    }

    private int a(short[] r10, int r11, float r12, int r13) {
        if (r12 >= 0.5f) goto L5;
        int r14 = (int) ((r13 * r12) / (1.0f - r12));
    L6:
        int r8 = r13 + r14;
        short[] r0 = c(this.l, this.m, r8);
        this.l = r0;
        int r1 = this.b;
        System.arraycopy(r10, r11 * r1, r0, this.m * r1, r1 * r13);
        a(r14, this.b, this.l, this.m + r13, r10, r11 + r13, r10, r11);
        this.m += r8;
        return r14;
    L5:
        this.r = (int) ((r13 * ((2.0f * r12) - 1.0f)) / (1.0f - r12));
        r14 = r13;
        goto L6
    }

    private int a(short[] r10, int r11, int r12, int r13) {
        int r14 = r11 * this.b;
        int r0 = 1;
        int r2 = 255;
        int r3 = 0;
        int r4 = 0;
    L3:
        if (r12 > r13) goto L14;
        int r5 = 0;
        int r6 = 0;
    L5:
        if (r5 >= r12) goto L8;
        r6 = r6 + Math.abs(r10[r14 + r5] - r10[(r14 + r12) + r5]);
        r5 = r5 + 1;
        goto L5
    L8:
        if ((r6 * r3) >= (r0 * r12)) goto L11;
        r3 = r12;
        r0 = r6;
    L11:
        if ((r6 * r2) <= (r4 * r12)) goto L13;
        r2 = r12;
        r4 = r6;
    L13:
        r12 = r12 + 1;
        goto L3
    L14:
        this.u = r0 / r3;
        this.v = r4 / r2;
        return r3;
    }

    private void a(float r9) {
        int r0 = this.k;
        if (r0 >= this.h) goto L5;
        return;
    L5:
        int r1 = 0;
    L7:
        if (this.r <= 0) goto L10;
        int r2 = a(r1);
    L9:
        r1 = r1 + r2;
        if ((this.h + r1) <= r0) goto L7;
        d(r1);
        return;
    L10:
        int r3 = a(this.j, r1);
        double r4 = r9;
        short[] r5 = this.j;
        if (r4 <= 1.0d) goto L13;
        r2 = r3 + b(r5, r1, r9, r3);
        goto L9
    L13:
        r2 = a(r5, r1, r9, r3);
        goto L9
    }

    private void a(float r9, int r10) {
        if (this.m != r10) goto L5;
        return;
    L5:
        int r0 = this.a;
        int r11 = (int) (r0 / r9);
    L7:
        if (r11 > 16384) goto L30;
        if (r0 > 16384) goto L30;
        b(r10);
        int r1 = 0;
    L11:
        boolean r3 = true;
        int r2 = this.o - 1;
        if (r1 >= r2) goto L28;
    L13:
        int r4 = this.p + 1;
        int r5 = r4 * r11;
        int r6 = this.q;
        if (r5 <= (r6 * r0)) goto L20;
        this.l = c(this.l, this.m, 1);
        int r7 = 0;
    L16:
        int r8 = this.b;
        if (r7 >= r8) goto L19;
        this.l[(this.m * r8) + r7] = b(this.n, (r8 * r1) + r7, r0, r11);
        r7 = r7 + 1;
        goto L16
    L19:
        this.q++;
        this.m++;
        goto L13
    L20:
        this.p = r4;
        if (r4 != r0) goto L27;
        this.p = 0;
        if (r6 == r11) goto L26;
        r3 = false;
    L26:
        a1.b(r3);
        this.q = 0;
    L27:
        r1 = r1 + 1;
        goto L11
    L28:
        c(r2);
        return;
    L30:
        r11 = r11 / 2;
        r0 = r0 / 2;
        goto L7
    }

    private static void a(int r8, int r9, short[] r10, int r11, short[] r12, int r13, short[] r14, int r15) {
        int r1 = 0;
    L3:
        if (r1 >= r9) goto L8;
        int r2 = (r11 * r9) + r1;
        int r3 = (r15 * r9) + r1;
        int r4 = (r13 * r9) + r1;
        int r5 = 0;
    L5:
        if (r5 >= r8) goto L7;
        r10[r2] = (short) (((r12[r4] * (r8 - r5)) + (r14[r3] * r5)) / r8);
        r2 = r2 + r9;
        r4 = r4 + r9;
        r3 = r3 + r9;
        r5 = r5 + 1;
        goto L5
    L7:
        r1 = r1 + 1;
        goto L3
    }

    private void a(short[] r4, int r5, int r6) {
        short[] r0 = c(this.l, this.m, r6);
        this.l = r0;
        int r1 = this.b;
        System.arraycopy(r4, r5 * r1, r0, this.m * r1, r1 * r6);
        this.m += r6;
    }

    private boolean a(int r3, int r4) {
        if (r3 != 0) goto L5;
    L15:
        return false;
    L5:
        if (this.s == 0) goto L15;
        if (r4 <= (r3 * 3)) goto L11;
        return false;
    L11:
        if ((r3 * 2) > (this.t * 3)) goto L13;
        return false;
    L13:
        return true;
    }

    private int b(short[] r9, int r10, float r11, int r12) {
        if (r11 < 2.0f) goto L5;
        int r13 = (int) (r12 / (r11 - 1.0f));
    L6:
        short[] r2 = c(this.l, this.m, r13);
        this.l = r2;
        a(r13, this.b, r2, this.m, r9, r10, r9, r10 + r12);
        this.m += r13;
        return r13;
    L5:
        this.r = (int) ((r12 * (2.0f - r11)) / (r11 - 1.0f));
        r13 = r12;
        goto L6
    }

    private short b(short[] r3, int r4, int r5, int r6) {
        short r0 = r3[r4];
        short r7 = r3[r4 + this.b];
        int r8 = this.q * r5;
        int r9 = this.p;
        int r1 = r9 * r6;
        int r10 = (r9 + 1) * r6;
        int r11 = r10 - r8;
        int r12 = r10 - r1;
        return (short) (((r0 * r11) + ((r12 - r11) * r7)) / r12);
    }

    private void b(int r7) {
        int r0 = this.m - r7;
        short[] r1 = c(this.n, this.o, r0);
        this.n = r1;
        short[] r2 = this.l;
        int r3 = this.b;
        System.arraycopy(r2, r7 * r3, r1, this.o * r3, r3 * r0);
        this.m = r7;
        this.o += r0;
    }

    private void b(short[] r7, int r8, int r9) {
        int r0 = this.h / r9;
        int r1 = this.b;
        int r10 = r9 * r1;
        int r11 = r8 * r1;
        int r2 = 0;
    L3:
        if (r2 >= r0) goto L8;
        int r3 = 0;
        int r4 = 0;
    L5:
        if (r3 >= r10) goto L7;
        r4 = r4 + r7[((r2 * r10) + r11) + r3];
        r3 = r3 + 1;
        goto L5
    L7:
        this.i[r2] = (short) (r4 / r10);
        r2 = r2 + 1;
        goto L3
    }

    private void c(int r5) {
        if (r5 != 0) goto L4;
        return;
    L4:
        short[] r0 = this.n;
        int r1 = this.b;
        System.arraycopy(r0, r5 * r1, r0, 0, (this.o - r5) * r1);
        this.o -= r5;
    }

    private short[] c(short[] r3, int r4, int r5) {
        int r0 = r3.length;
        int r1 = this.b;
        int r2 = r0 / r1;
        if ((r4 + r5) > r2) goto L6;
        return r3;
    L6:
        return Arrays.copyOf(r3, (((r2 * 3) / 2) + r5) * r1);
    }

    private void d() {
        int r0 = this.m;
        float r1 = this.c;
        float r2 = this.d;
        float r3 = r1 / r2;
        float r4 = this.e * r2;
        double r5 = r3;
        if (r5 <= 1.00001d) goto L5;
    L8:
        a(r3);
    L10:
        if (r4 == 1.0f) goto L13;
        a(r4, r0);
        return;
    L13:
        return;
    L5:
        if (r5 < 0.99999d) goto L8;
        a(this.j, 0, this.k);
        this.k = 0;
        goto L10
    }

    private void d(int r5) {
        int r0 = this.k - r5;
        short[] r1 = this.j;
        int r2 = this.b;
        System.arraycopy(r1, r5 * r2, r1, 0, r2 * r0);
        this.k = r0;
    }

    public void a() {
        this.k = 0;
        this.m = 0;
        this.o = 0;
        this.p = 0;
        this.q = 0;
        this.r = 0;
        this.s = 0;
        this.t = 0;
        this.u = 0;
        this.v = 0;
    }

    public void a(ShortBuffer r5) {
        int r0 = Math.min(r5.remaining() / this.b, this.m);
        r5.put(this.l, 0, this.b * r0);
        int r6 = this.m - r0;
        this.m = r6;
        short[] r1 = this.l;
        int r2 = this.b;
        System.arraycopy(r1, r0 * r2, r1, 0, r6 * r2);
    }

    public int b() {
        return (this.m * this.b) * 2;
    }

    public void b(ShortBuffer r6) {
        int r0 = r6.remaining();
        int r1 = this.b;
        int r2 = r0 / r1;
        short[] r3 = c(this.j, this.k, r2);
        this.j = r3;
        r6.get(r3, this.k * this.b, ((r1 * r2) * 2) / 2);
        this.k += r2;
        d();
    }

    public int c() {
        return (this.k * this.b) * 2;
    }

    public void e() {
        int r0 = this.k;
        float r1 = this.c;
        float r2 = this.d;
        float r3 = this.e * r2;
        int r4 = this.m + ((int) ((((r0 / (r1 / r2)) + this.o) / r3) + 0.5f));
        this.j = c(this.j, r0, (this.h * 2) + r0);
        int r5 = 0;
    L3:
        int r6 = this.h * 2;
        int r7 = this.b;
        if (r5 >= (r6 * r7)) goto L6;
        this.j[(r7 * r0) + r5] = 0;
        r5 = r5 + 1;
        goto L3
    L6:
        this.k += r6;
        d();
        if (this.m <= r4) goto L9;
        this.m = r4;
    L9:
        this.k = 0;
        this.r = 0;
        this.o = 0;
    }
}
