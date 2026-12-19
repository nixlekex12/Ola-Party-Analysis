package com.facebook.ads.redexgen.X;

import android.text.TextUtils;

/* JADX INFO: loaded from: assets/audience_network.dex */
public final class DO {
    public final String A00;
    public final boolean A01;

    public DO(String r1, boolean r2) {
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
        if (r5.getClass() != DO.class) goto L9;
        DO r6 = (DO) r5;
        if (TextUtils.equals(this.A00, r6.A00) == true) goto L13;
    L15:
        return false;
    L13:
        if (this.A01 != r6.A01) goto L15;
        return true;
    }

    public final int hashCode() {
        int result = 1 * 31;
        String r0 = this.A00;
        if (r0 != null) goto L11;
        int prime = 0;
    L5:
        int result2 = (result + prime) * 31;
        if (this.A01 == false) goto L10;
        int prime2 = 1231;
    L9:
        return result2 + prime2;
    L10:
        prime2 = 1237;
        goto L9
    L11:
        prime = r0.hashCode();
        goto L5
    }
}
