package com.applovin.impl;

import java.util.Arrays;

/* JADX INFO: loaded from: classes.dex */
public abstract class e2 implements f8 {
    protected final po a;
    protected final int b;
    protected final int[] c;
    private final int d;
    private final d9[] e;
    private final long[] f;
    private int g;

    public e2(po r4, int[] r5, int r6) {
        int r1 = 0;
        if (r5.length <= 0) goto L5;
        boolean r0 = true;
    L6:
        a1.b(r0);
        this.d = r6;
        this.a = (po) a1.a(r4);
        int r7 = r5.length;
        this.b = r7;
        this.e = new d9[r7];
        int r8 = 0;
    L8:
        if (r8 >= r5.length) goto L10;
        this.e[r8] = r4.a(r5[r8]);
        r8 = r8 + 1;
        goto L8
    L10:
        Arrays.sort(this.e, new jw());
        this.c = new int[this.b];
    L11:
        int r9 = this.b;
        if (r1 >= r9) goto L14;
        this.c[r1] = r4.a(this.e[r1]);
        r1 = r1 + 1;
        goto L11
    L14:
        this.f = new long[r9];
        return;
    L5:
        r0 = false;
        goto L6
    }

    private static /* synthetic */ int a(d9 r0, d9 r1) {
        return r1.i - r0.i;
    }

    public static /* synthetic */ int b(d9 r0, d9 r1) {
        return a(r0, r1);
    }

    @Override // com.applovin.impl.to
    public final d9 a(int r2) {
        return this.e[r2];
    }

    @Override // com.applovin.impl.to
    public final po a() {
        return this.a;
    }

    @Override // com.applovin.impl.f8
    public void a(float r1) {
    }

    @Override // com.applovin.impl.f8
    public /* synthetic */ void a(boolean r1) {
        bx.a(this, r1);
    }

    @Override // com.applovin.impl.to
    public final int b() {
        return this.c.length;
    }

    @Override // com.applovin.impl.to
    public final int b(int r2) {
        return this.c[r2];
    }

    public boolean equals(Object r5) {
        if (this != r5) goto L6;
        return true;
    L6:
        if (r5 != null) goto L8;
    L17:
        return false;
    L8:
        if (getClass() != r5.getClass()) goto L17;
        e2 r6 = (e2) r5;
        if (this.a == r6.a) goto L13;
    L15:
        return false;
    L13:
        if (Arrays.equals(this.c, r6.c) == false) goto L15;
        return true;
    }

    @Override // com.applovin.impl.f8
    public void f() {
    }

    @Override // com.applovin.impl.f8
    public final d9 g() {
        return this.e[h()];
    }

    public int hashCode() {
        if (this.g != 0) goto L6;
        this.g = (System.identityHashCode(this.a) * 31) + Arrays.hashCode(this.c);
    L6:
        return this.g;
    }

    @Override // com.applovin.impl.f8
    public void i() {
    }

    @Override // com.applovin.impl.f8
    public /* synthetic */ void j() {
        bx.b(this);
    }

    @Override // com.applovin.impl.f8
    public /* synthetic */ void k() {
        bx.c(this);
    }
}
