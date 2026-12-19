package com.xiaomi.push;

/* JADX INFO: loaded from: classes4.dex */
public final class a {
    public static final a a = null;

    /* JADX INFO: renamed from: a, reason: collision with other field name */
    private volatile int f75a;

    /* JADX INFO: renamed from: a, reason: collision with other field name */
    private final byte[] f76a;

    static {
        a = new a(new byte[0]);
    }

    private a(byte[] r1) {
        this.f76a = r1;
    }

    public static a a(byte[] r2) {
        return a(r2, 0, r2.length);
    }

    public static a a(byte[] r2, int r3, int r4) {
        byte[] r0 = new byte[r4];
        System.arraycopy(r2, r3, r0, 0, r4);
        return new a(r0);
    }

    public int a() {
        return this.f76a.length;
    }

    /* JADX INFO: renamed from: a, reason: collision with other method in class */
    public byte[] m246a() {
        byte[] r0 = this.f76a;
        int r1 = r0.length;
        byte[] r2 = new byte[r1];
        System.arraycopy(r0, 0, r2, 0, r1);
        return r2;
    }

    public boolean equals(Object r8) {
        if (r8 != this) goto L6;
        return true;
    L6:
        if ((r8 instanceof a) == true) goto L8;
        return false;
    L8:
        byte[] r1 = this.f76a;
        int r3 = r1.length;
        byte[] r9 = ((a) r8).f76a;
        if (r3 == r9.length) goto L11;
        return false;
    L11:
        int r4 = 0;
    L12:
        if (r4 >= r3) goto L17;
        if (r1[r4] != r9[r4]) goto L15;
        r4 = r4 + 1;
        goto L12
    L15:
        return false;
    L17:
        return true;
    }

    public int hashCode() {
        int r0 = this.f75a;
        if (r0 != 0) goto L11;
        byte[] r1 = this.f76a;
        int r2 = r1.length;
        int r3 = 0;
        int r4 = r2;
    L5:
        if (r3 >= r2) goto L7;
        r4 = (r4 * 31) + r1[r3];
        r3 = r3 + 1;
        goto L5
    L7:
        if (r4 != 0) goto L9;
        r0 = 1;
    L10:
        this.f75a = r0;
        goto L11
    L9:
        r0 = r4;
    L11:
        return r0;
    }
}
