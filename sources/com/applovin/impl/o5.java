package com.applovin.impl;

/* JADX INFO: loaded from: classes.dex */
public final class o5 {
    public final String a;
    public final d9 b;
    public final d9 c;
    public final int d;
    public final int e;

    public o5(String r2, d9 r3, d9 r4, int r5, int r6) {
        if (r5 == 0) goto L7;
        if (r6 == 0) goto L7;
        boolean r0 = false;
    L8:
        a1.a(r0);
        this.a = a1.a(r2);
        this.b = (d9) a1.a(r3);
        this.c = (d9) a1.a(r4);
        this.d = r5;
        this.e = r6;
        return;
    L7:
        r0 = true;
        goto L8
    }

    public boolean equals(Object r5) {
        if (this != r5) goto L6;
        return true;
    L6:
        if (r5 != null) goto L8;
    L23:
        return false;
    L8:
        if (o5.class != r5.getClass()) goto L23;
        o5 r6 = (o5) r5;
        if (this.d == r6.d) goto L13;
    L21:
        return false;
    L13:
        if (this.e != r6.e) goto L21;
        if (this.a.equals(r6.a) == false) goto L21;
        if (this.b.equals(r6.b) == false) goto L21;
        if (this.c.equals(r6.c) == false) goto L21;
        return true;
    }

    public int hashCode() {
        return ((((((((this.d + 527) * 31) + this.e) * 31) + this.a.hashCode()) * 31) + this.b.hashCode()) * 31) + this.c.hashCode();
    }
}
