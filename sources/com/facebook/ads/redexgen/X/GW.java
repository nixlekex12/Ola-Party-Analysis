package com.facebook.ads.redexgen.X;

import android.text.TextUtils;

/* JADX INFO: loaded from: assets/audience_network.dex */
public final class GW {
    public final int A00;
    public final int A01;
    public final String A02;

    public GW(int r1, int r2, String r3) {
        this.A00 = r1;
        this.A01 = r2;
        this.A02 = r3;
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
        GW r6 = (GW) r5;
        if (this.A00 == r6.A00) goto L13;
    L17:
        return false;
    L13:
        if (this.A01 != r6.A01) goto L17;
        if (TextUtils.equals(this.A02, r6.A02) == false) goto L17;
        return true;
    }

    public final int hashCode() {
        int result = this.A00;
        int r1 = result * 31;
        int result2 = this.A01;
        int result3 = (r1 + result2) * 31;
        String r0 = this.A02;
        if (r0 == null) goto L7;
        int result4 = r0.hashCode();
    L6:
        return result3 + result4;
    L7:
        result4 = 0;
        goto L6
    }
}
