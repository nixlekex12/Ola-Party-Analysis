package com.applovin.impl;

/* JADX INFO: loaded from: classes.dex */
public class td {
    public final Object a;
    public final int b;
    public final int c;
    public final long d;
    public final int e;

    protected td(td r3) {
        this.a = r3.a;
        this.b = r3.b;
        this.c = r3.c;
        this.d = r3.d;
        this.e = r3.e;
    }

    public td(Object r3) {
        this(r3, -1);
    }

    public td(Object r8, int r9, int r10, long r11) {
        this(r8, r9, r10, r11, -1);
    }

    private td(Object r1, int r2, int r3, long r4, int r6) {
        this.a = r1;
        this.b = r2;
        this.c = r3;
        this.d = r4;
        this.e = r6;
    }

    public td(Object r8, long r9) {
        this(r8, -1, -1, r9, -1);
    }

    public td(Object r8, long r9, int r11) {
        this(r8, -1, -1, r9, r11);
    }

    public td a(Object r9) {
        if (this.a.equals(r9) == false) goto L6;
        return this;
    L6:
        return new td(r9, this.b, this.c, this.d, this.e);
    }

    public boolean a() {
        if (this.b == (-1)) goto L5;
        return true;
    L5:
        return false;
    }

    public boolean equals(Object r8) {
        if (this != r8) goto L6;
        return true;
    L6:
        if ((r8 instanceof td) == true) goto L8;
        return false;
    L8:
        td r9 = (td) r8;
        if (this.a.equals(r9.a) == true) goto L11;
    L19:
        return false;
    L11:
        if (this.b != r9.b) goto L19;
        if (this.c != r9.c) goto L19;
        if (this.d != r9.d) goto L19;
        if (this.e != r9.e) goto L19;
        return true;
    }

    public int hashCode() {
        return ((((((((this.a.hashCode() + 527) * 31) + this.b) * 31) + this.c) * 31) + ((int) this.d)) * 31) + this.e;
    }
}
