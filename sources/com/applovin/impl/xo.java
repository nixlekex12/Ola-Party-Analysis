package com.applovin.impl;

/* JADX INFO: loaded from: classes.dex */
public final class xo {
    public final int a;
    public final ni[] b;
    public final f8[] c;
    public final Object d;

    public xo(ni[] r1, f8[] r2, Object r3) {
        this.b = r1;
        this.c = (f8[]) r2.clone();
        this.d = r3;
        this.a = r1.length;
    }

    public boolean a(int r2) {
        if (this.b[r2] == null) goto L5;
        return true;
    L5:
        return false;
    }

    public boolean a(xo r4) {
        if (r4 != null) goto L5;
    L16:
        return false;
    L5:
        if (r4.c.length != this.c.length) goto L16;
        int r1 = 0;
    L9:
        if (r1 >= this.c.length) goto L14;
        if (a(r4, r1) == false) goto L12;
        r1 = r1 + 1;
        goto L9
    L12:
        return false;
    L14:
        return true;
    }

    public boolean a(xo r4, int r5) {
        if (r4 != null) goto L6;
        return false;
    L6:
        if (yp.a(this.b[r5], r4.b[r5]) == true) goto L8;
        return false;
    L8:
        if (yp.a(this.c[r5], r4.c[r5]) == false) goto L12;
        return true;
    L12:
        return false;
    }
}
