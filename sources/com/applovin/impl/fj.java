package com.applovin.impl;

/* JADX INFO: loaded from: classes.dex */
public final class fj {
    public static final fj c = null;
    public static final fj d = null;
    public static final fj e = null;
    public static final fj f = null;
    public static final fj g = null;
    public final long a;
    public final long b;

    static {
        fj r0 = new fj(0, 0);
        c = r0;
        d = new fj(Long.MAX_VALUE, Long.MAX_VALUE);
        e = new fj(Long.MAX_VALUE, 0);
        f = new fj(0, Long.MAX_VALUE);
        g = r0;
    }

    public fj(long r6, long r8) {
        boolean r0 = true;
        if (r6 < 0) goto L5;
        boolean r4 = true;
    L6:
        a1.a(r4);
        if (r8 >= 0) goto L10;
        r0 = false;
    L10:
        a1.a(r0);
        this.a = r6;
        this.b = r8;
        return;
    L5:
        r4 = false;
        goto L6
    }

    public long a(long r9, long r11, long r13) {
        long r2 = this.a;
        if (r2 == 0) goto L5;
    L7:
        long r0 = yp.d(r9, r2, Long.MIN_VALUE);
        long r3 = yp.a(r9, this.b, Long.MAX_VALUE);
        boolean r4 = true;
        if (r0 <= r11) goto L10;
    L12:
        boolean r6 = false;
    L14:
        if (r0 <= r13) goto L16;
    L18:
        r4 = false;
    L19:
        if (r6 == false) goto L25;
        if (r4 == false) goto L25;
        if (Math.abs(r11 - r9) > Math.abs(r13 - r9)) goto L24;
        return r11;
    L24:
        return r13;
    L25:
        if (r6 == false) goto L27;
        return r11;
    L27:
        if (r4 == false) goto L29;
        return r13;
    L29:
        return r0;
    L16:
        if (r13 > r3) goto L18;
    L10:
        if (r11 > r3) goto L12;
        r6 = true;
        goto L14
    L5:
        if (this.b != 0) goto L7;
        return r9;
    }

    public boolean equals(Object r8) {
        if (this != r8) goto L6;
        return true;
    L6:
        if (r8 != null) goto L8;
    L17:
        return false;
    L8:
        if (fj.class != r8.getClass()) goto L17;
        fj r9 = (fj) r8;
        if (this.a == r9.a) goto L13;
    L15:
        return false;
    L13:
        if (this.b != r9.b) goto L15;
        return true;
    }

    public int hashCode() {
        return (((int) this.a) * 31) + ((int) this.b);
    }
}
