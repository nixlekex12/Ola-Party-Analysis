package com.facebook.ads.redexgen.X;

import android.media.AudioAttributes;

/* JADX INFO: loaded from: assets/audience_network.dex */
public final class AT {
    public static final AT A04 = null;
    public AudioAttributes A00;
    public final int A01;
    public final int A02;
    public final int A03;

    static {
        A04 = new AS().A00();
    }

    public AT(int r1, int r2, int r3) {
        this.A01 = r1;
        this.A02 = r2;
        this.A03 = r3;
    }

    public /* synthetic */ AT(int r1, int r2, int r3, AR r4) {
        this(r1, r2, r3);
    }

    public final AudioAttributes A00() {
        if (this.A00 != null) goto L6;
        this.A00 = new AudioAttributes.Builder().setContentType(this.A01).setFlags(this.A02).setUsage(this.A03).build();
    L6:
        return this.A00;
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
        AT r6 = (AT) r5;
        if (this.A01 == r6.A01) goto L13;
    L17:
        return false;
    L13:
        if (this.A02 != r6.A02) goto L17;
        if (this.A03 != r6.A03) goto L17;
        return true;
    }

    public final int hashCode() {
        int result = this.A01;
        int result2 = ((((17 * 31) + result) * 31) + this.A02) * 31;
        int result3 = this.A03;
        return result2 + result3;
    }
}
