package com.facebook.ads.redexgen.X;

/* JADX INFO: loaded from: assets/audience_network.dex */
public final class AK {
    public final int A00;
    public final C3276Eo A01;

    public AK(int r1, C3276Eo r2) {
        this.A00 = r1;
        this.A01 = r2;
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
        AK r6 = (AK) r5;
        if (this.A00 == r6.A00) goto L13;
    L15:
        return false;
    L13:
        if (this.A01.equals(r6.A01) == false) goto L15;
        return true;
    }

    public final int hashCode() {
        return (this.A00 * 31) + this.A01.hashCode();
    }
}
