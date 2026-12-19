package com.applovin.impl;

/* JADX INFO: loaded from: classes.dex */
public final class gj {
    public static final gj c = null;
    public final long a;
    public final long b;

    static {
        c = new gj(0, 0);
    }

    public gj(long r1, long r3) {
        this.a = r1;
        this.b = r3;
    }

    public boolean equals(Object r8) {
        if (this != r8) goto L6;
        return true;
    L6:
        if (r8 != null) goto L8;
    L17:
        return false;
    L8:
        if (gj.class != r8.getClass()) goto L17;
        gj r9 = (gj) r8;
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

    public String toString() {
        return "[timeUs=" + this.a + ", position=" + this.b + "]";
    }
}
