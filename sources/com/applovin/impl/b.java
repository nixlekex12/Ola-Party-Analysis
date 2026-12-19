package com.applovin.impl;

import android.util.Pair;

/* JADX INFO: loaded from: classes.dex */
public abstract class b extends go {
    private final int c;
    private final tj d;
    private final boolean f;

    public b(boolean r1, tj r2) {
        this.f = r1;
        this.d = r2;
        this.c = r2.a();
    }

    private int a(int r1, boolean r2) {
        if (r2 == false) goto L5;
        return this.d.a(r1);
    L5:
        if (r1 < (this.c - 1)) goto L10;
        return -1;
    L10:
        return r1 + 1;
    }

    public static Object a(Object r0, Object r1) {
        return Pair.create(r0, r1);
    }

    private int b(int r1, boolean r2) {
        if (r2 == true) goto L8;
        if (r1 > 0) goto L9;
        return -1;
    L9:
        return r1 - 1;
    L8:
        return this.d.b(r1);
    }

    public static Object c(Object r0) {
        return ((Pair) r0).second;
    }

    public static Object d(Object r0) {
        return ((Pair) r0).first;
    }

    @Override // com.applovin.impl.go
    public int a(int r6, int r7, boolean r8) {
        int r1 = 0;
        if (this.f == true) goto L5;
    L8:
        int r0 = e(r6);
        int r3 = h(r0);
        go r4 = i(r0);
        int r9 = r6 - r3;
        if (r7 == 2) goto L12;
        r1 = r7;
    L12:
        int r10 = r4.a(r9, r1, r8);
        if (r10 != (-1)) goto L15;
        int r11 = a(r0, r8);
    L17:
        if (r11 == (-1)) goto L21;
        if (i(r11).c() == false) goto L21;
        r11 = a(r11, r8);
    L21:
        if (r11 != (-1)) goto L23;
        if (r7 == 2) goto L26;
        return -1;
    L26:
        return a(r8);
    L23:
        return h(r11) + i(r11).a(r8);
    L15:
        return r3 + r10;
    L5:
        if (r7 != 1) goto L7;
        r7 = 2;
    L7:
        r8 = false;
        goto L8
    }

    @Override // com.applovin.impl.go
    public final int a(Object r4) {
        if ((r4 instanceof Pair) == true) goto L5;
        return -1;
    L5:
        Object r0 = d(r4);
        Object r5 = c(r4);
        int r1 = b(r0);
        if (r1 != (-1)) goto L8;
        return -1;
    L8:
        int r6 = i(r1).a(r5);
        if (r6 != (-1)) goto L12;
        return -1;
    L12:
        return g(r1) + r6;
    }

    @Override // com.applovin.impl.go
    public int a(boolean r4) {
        if (this.c != 0) goto L5;
        return -1;
    L5:
        int r2 = 0;
        if (this.f == false) goto L8;
        r4 = false;
    L8:
        if (r4 == false) goto L11;
        r2 = this.d.b();
    L11:
        if (i(r2).c() == false) goto L16;
        r2 = a(r2, r4);
        if (r2 != (-1)) goto L11;
        return -1;
    L16:
        return h(r2) + i(r2).a(r4);
    }

    @Override // com.applovin.impl.go
    public final go.b a(int r5, go.b r6, boolean r7) {
        int r0 = d(r5);
        int r1 = h(r0);
        i(r0).a(r5 - g(r0), r6, r7);
        r6.c += r1;
        if (r7 == false) goto L5;
        r6.b = a(f(r0), a1.a(r6.b));
    L5:
        return r6;
    }

    @Override // com.applovin.impl.go
    public final go.b a(Object r4, go.b r5) {
        Object r0 = d(r4);
        Object r1 = c(r4);
        int r2 = b(r0);
        int r3 = h(r2);
        i(r2).a(r1, r5);
        r5.c += r3;
        r5.b = r4;
        return r5;
    }

    @Override // com.applovin.impl.go
    public final go.d a(int r5, go.d r6, long r7) {
        int r0 = e(r5);
        int r1 = h(r0);
        int r2 = g(r0);
        i(r0).a(r5 - r1, r6, r7);
        Object r8 = f(r0);
        if (go.d.s.equals(r6.a) == true) goto L6;
        r8 = a(r8, r6.a);
    L6:
        r6.a = r8;
        r6.p += r2;
        r6.q += r2;
        return r6;
    }

    @Override // com.applovin.impl.go
    public int b(int r6, int r7, boolean r8) {
        int r1 = 0;
        if (this.f == true) goto L5;
    L8:
        int r0 = e(r6);
        int r3 = h(r0);
        go r4 = i(r0);
        int r9 = r6 - r3;
        if (r7 == 2) goto L12;
        r1 = r7;
    L12:
        int r10 = r4.b(r9, r1, r8);
        if (r10 != (-1)) goto L15;
        int r11 = b(r0, r8);
    L17:
        if (r11 == (-1)) goto L21;
        if (i(r11).c() == false) goto L21;
        r11 = b(r11, r8);
    L21:
        if (r11 != (-1)) goto L23;
        if (r7 == 2) goto L26;
        return -1;
    L26:
        return b(r8);
    L23:
        return h(r11) + i(r11).b(r8);
    L15:
        return r3 + r10;
    L5:
        if (r7 != 1) goto L7;
        r7 = 2;
    L7:
        r8 = false;
        goto L8
    }

    protected abstract int b(Object r1);

    @Override // com.applovin.impl.go
    public int b(boolean r4) {
        int r0 = this.c;
        if (r0 != 0) goto L6;
        return -1;
    L6:
        if (this.f == false) goto L8;
        r4 = false;
    L8:
        if (r4 == false) goto L10;
        int r1 = this.d.c();
    L12:
        if (i(r1).c() == false) goto L17;
        r1 = b(r1, r4);
        if (r1 != (-1)) goto L12;
        return -1;
    L17:
        return h(r1) + i(r1).b(r4);
    L10:
        r1 = r0 - 1;
        goto L12
    }

    @Override // com.applovin.impl.go
    public final Object b(int r4) {
        int r0 = d(r4);
        int r1 = g(r0);
        Object r5 = i(r0).b(r4 - r1);
        return a(f(r0), r5);
    }

    protected abstract int d(int r1);

    protected abstract int e(int r1);

    protected abstract Object f(int r1);

    protected abstract int g(int r1);

    protected abstract int h(int r1);

    protected abstract go i(int r1);
}
