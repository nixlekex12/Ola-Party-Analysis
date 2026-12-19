package com.applovin.impl;

/* JADX INFO: loaded from: classes.dex */
final class ud {
    public final wd.a a;
    public final long b;
    public final long c;
    public final long d;
    public final long e;
    public final boolean f;
    public final boolean g;
    public final boolean h;
    public final boolean i;

    ud(wd.a r9, long r10, long r12, long r14, long r16, boolean r18, boolean r19, boolean r20, boolean r21) {
        boolean r5 = false;
        if (r21 == false) goto L7;
        if (r19 == true) goto L7;
        boolean r7 = false;
    L8:
        a1.a(r7);
        if (r20 == false) goto L13;
        if (r19 == true) goto L13;
        boolean r8 = false;
    L14:
        a1.a(r8);
        if (r18 == false) goto L19;
        if (r19 == true) goto L20;
        if (r20 == true) goto L20;
        if (r21 == false) goto L19;
    L20:
        a1.a(r5);
        this.a = r9;
        this.b = r10;
        this.c = r12;
        this.d = r14;
        this.e = r16;
        this.f = r18;
        this.g = r19;
        this.h = r20;
        this.i = r21;
        return;
    L19:
        r5 = true;
    L13:
        r8 = true;
    L7:
        r7 = true;
        goto L8
    }

    public ud a(long r18) {
        if (r18 != this.c) goto L6;
        return this;
    L6:
        return new ud(this.a, this.b, r18, this.d, this.e, this.f, this.g, this.h, this.i);
    }

    public ud b(long r18) {
        if (r18 != this.b) goto L6;
        return this;
    L6:
        return new ud(this.a, r18, this.c, this.d, this.e, this.f, this.g, this.h, this.i);
    }

    public boolean equals(Object r8) {
        if (this != r8) goto L6;
        return true;
    L6:
        if (r8 != null) goto L8;
    L31:
        return false;
    L8:
        if (ud.class != r8.getClass()) goto L31;
        ud r9 = (ud) r8;
        if (this.b == r9.b) goto L13;
    L29:
        return false;
    L13:
        if (this.c != r9.c) goto L29;
        if (this.d != r9.d) goto L29;
        if (this.e != r9.e) goto L29;
        if (this.f != r9.f) goto L29;
        if (this.g != r9.g) goto L29;
        if (this.h != r9.h) goto L29;
        if (this.i != r9.i) goto L29;
        if (yp.a(this.a, r9.a) == false) goto L29;
        return true;
    }

    public int hashCode() {
        return ((((((((((((((((this.a.hashCode() + 527) * 31) + ((int) this.b)) * 31) + ((int) this.c)) * 31) + ((int) this.d)) * 31) + ((int) this.e)) * 31) + (this.f ? 1 : 0)) * 31) + (this.g ? 1 : 0)) * 31) + (this.h ? 1 : 0)) * 31) + (this.i ? 1 : 0);
    }
}
