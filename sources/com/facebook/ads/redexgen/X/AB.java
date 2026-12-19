package com.facebook.ads.redexgen.X;

/* JADX INFO: loaded from: assets/audience_network.dex */
public final class AB {
    public static final AB A01 = null;
    public final int A00;

    static {
        A01 = new AB(0);
    }

    public AB(int r1) {
        this.A00 = r1;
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
        if (this.A00 != ((AB) r5).A00) goto L13;
        return true;
    L13:
        return false;
    }

    public final int hashCode() {
        return this.A00;
    }
}
