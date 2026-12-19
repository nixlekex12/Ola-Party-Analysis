package com.applovin.impl;

import java.util.Arrays;

/* JADX INFO: loaded from: classes.dex */
final class eg {
    private final fg a;
    private final yg b;
    private int c;
    private int d;
    private boolean e;

    eg() {
        this.a = new fg();
        this.b = new yg(new byte[65025], 0);
        this.c = -1;
    }

    private int a(int r6) {
        int r0 = 0;
        this.d = 0;
    L3:
        int r1 = this.d;
        int r2 = r6 + r1;
        fg r3 = this.a;
        if (r2 >= r3.g) goto L7;
        int[] r4 = r3.j;
        this.d = r1 + 1;
        int r5 = r4[r2];
        r0 = r0 + r5;
        if (r5 == 255) goto L3;
    L7:
        return r0;
    }

    public fg a() {
        return this.a;
    }

    public boolean a(j8 r7) {
        if (r7 == null) goto L5;
        boolean r2 = true;
    L6:
        a1.b(r2);
        if (this.e == false) goto L10;
        this.e = false;
        this.b.d(0);
    L10:
        if (this.e == true) goto L43;
        if (this.c < 0) goto L14;
    L29:
        int r3 = a(this.c);
        int r4 = this.c + this.d;
        if (r3 <= 0) goto L40;
        yg r5 = this.b;
        r5.a(r5.e() + r3);
        if (l8.b(r7, this.b.c(), this.b.e(), r3) == false) goto L33;
        yg r6 = this.b;
        r6.e(r6.e() + r3);
        if (this.a.j[r4 - 1] == 255) goto L37;
        boolean r8 = true;
    L38:
        this.e = r8;
        goto L40
    L37:
        r8 = false;
        goto L38
    L33:
        return false;
    L40:
        if (r4 != this.a.g) goto L42;
        r4 = -1;
    L42:
        this.c = r4;
        goto L10
    L14:
        if (this.a.a(r7) == false) goto L28;
        if (this.a.a(r7, true) == false) goto L28;
        fg r9 = this.a;
        int r10 = r9.h;
        if ((r9.b & 1) == 1) goto L21;
    L23:
        int r11 = 0;
    L25:
        if (l8.a(r7, r10) == false) goto L26;
        this.c = r11;
        goto L29
    L26:
        return false;
    L21:
        if (this.b.e() != 0) goto L23;
        r10 = r10 + a(0);
        r11 = this.d;
    L28:
        return false;
    L43:
        return true;
    L5:
        r2 = false;
        goto L6
    }

    public yg b() {
        return this.b;
    }

    public void c() {
        this.a.a();
        this.b.d(0);
        this.c = -1;
        this.e = false;
    }

    public void d() {
        if (this.b.c().length != 65025) goto L5;
        return;
    L5:
        yg r0 = this.b;
        r0.a(Arrays.copyOf(r0.c(), Math.max(65025, this.b.e())), this.b.e());
    }
}
