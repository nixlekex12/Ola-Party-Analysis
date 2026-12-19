package com.facebook.ads.redexgen.X;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.9x, reason: invalid class name and case insensitive filesystem */
/* JADX INFO: loaded from: assets/audience_network.dex */
public final class C31719x {
    public static final C31719x A04 = null;
    public final float A00;
    public final float A01;
    public final boolean A02;
    public final int A03;

    static {
        A04 = new C31719x(1.0f);
    }

    public C31719x(float r3) {
        this(r3, 1.0f, false);
    }

    public C31719x(float r4, float r5, boolean r6) {
        boolean r2 = true;
        if (r4 <= 0.0f) goto L10;
        boolean r0 = true;
    L5:
        AbstractC3336Ha.A03(r0);
        if (r5 <= 0.0f) goto L9;
    L7:
        AbstractC3336Ha.A03(r2);
        this.A01 = r4;
        this.A00 = r5;
        this.A02 = r6;
        this.A03 = Math.round(1000.0f * r4);
        return;
    L9:
        r2 = false;
        goto L7
    L10:
        r0 = false;
        goto L5
    }

    public final long A00(long r3) {
        return ((long) this.A03) * r3;
    }

    public final boolean equals(Object r5) {
        if (this != r5) goto L6;
        return true;
    L6:
        if (r5 != null) goto L8;
    L9:
        return false;
    L8:
        if (getClass() != r5.getClass()) goto L9;
        C31719x r6 = (C31719x) r5;
        if (this.A01 == r6.A01) goto L13;
    L17:
        return false;
    L13:
        if (this.A00 != r6.A00) goto L17;
        if (this.A02 != r6.A02) goto L17;
        return true;
    }

    public final int hashCode() {
        return (((((17 * 31) + Float.floatToRawIntBits(this.A01)) * 31) + Float.floatToRawIntBits(this.A00)) * 31) + (this.A02 ? 1 : 0);
    }
}
