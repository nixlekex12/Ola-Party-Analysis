package com.facebook.ads.redexgen.X;

/* JADX INFO: loaded from: assets/audience_network.dex */
public final class AD {
    public static final AD A02 = null;
    public static final AD A03 = null;
    public static final AD A04 = null;
    public static final AD A05 = null;
    public static final AD A06 = null;
    public final long A00;
    public final long A01;

    static {
        AD r5 = new AD(0, 0);
        A04 = r5;
        A02 = new AD(Long.MAX_VALUE, Long.MAX_VALUE);
        A06 = new AD(Long.MAX_VALUE, 0);
        A05 = new AD(0, Long.MAX_VALUE);
        A03 = r5;
    }

    public AD(long r5, long r7) {
        boolean r3 = true;
        if (r5 < 0) goto L10;
        boolean r0 = true;
    L5:
        AbstractC3336Ha.A03(r0);
        if (r7 < 0) goto L9;
    L7:
        AbstractC3336Ha.A03(r3);
        this.A01 = r5;
        this.A00 = r7;
        return;
    L9:
        r3 = false;
        goto L7
    L10:
        r0 = false;
        goto L5
    }

    public final boolean equals(Object r7) {
        if (this != r7) goto L6;
        return true;
    L6:
        if (r7 != null) goto L8;
    L9:
        return false;
    L8:
        if (getClass() != r7.getClass()) goto L9;
        AD r8 = (AD) r7;
        if (this.A01 == r8.A01) goto L13;
    L15:
        return false;
    L13:
        if (this.A00 != r8.A00) goto L15;
        return true;
    }

    public final int hashCode() {
        return (((int) this.A01) * 31) + ((int) this.A00);
    }
}
