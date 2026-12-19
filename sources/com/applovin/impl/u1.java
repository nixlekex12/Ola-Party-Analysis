package com.applovin.impl;

/* JADX INFO: loaded from: classes.dex */
public final class u1 {
    public final int a;
    public final float b;

    public u1(int r1, float r2) {
        this.a = r1;
        this.b = r2;
    }

    public boolean equals(Object r5) {
        if (this != r5) goto L6;
        return true;
    L6:
        if (r5 != null) goto L8;
    L17:
        return false;
    L8:
        if (u1.class != r5.getClass()) goto L17;
        u1 r6 = (u1) r5;
        if (this.a == r6.a) goto L13;
    L15:
        return false;
    L13:
        if (Float.compare(r6.b, this.b) != 0) goto L15;
        return true;
    }

    public int hashCode() {
        return ((this.a + 527) * 31) + Float.floatToIntBits(this.b);
    }
}
