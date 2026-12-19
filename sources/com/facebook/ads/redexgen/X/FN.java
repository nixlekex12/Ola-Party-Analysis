package com.facebook.ads.redexgen.X;

import android.net.Uri;

/* JADX INFO: loaded from: assets/audience_network.dex */
public final class FN {
    public final int A00;
    public final int[] A01;
    public final long[] A02;
    public final Uri[] A03;

    public FN() {
        this(-1, new int[0], new Uri[0], new long[0]);
    }

    public FN(int r3, int[] r4, Uri[] r5, long[] r6) {
        if (r4.length != r5.length) goto L7;
        boolean r0 = true;
    L5:
        AbstractC3336Ha.A03(r0);
        this.A00 = r3;
        this.A01 = r4;
        this.A03 = r5;
        this.A02 = r6;
        return;
    L7:
        r0 = false;
        goto L5
    }

    public final int A00() {
        return A01(-1);
    }

    public final int A01(int r4) {
        int r2 = r4 + 1;
    L3:
        int[] r1 = this.A01;
        int nextAdIndexToPlay = r1.length;
        if (r2 >= nextAdIndexToPlay) goto L9;
        int r3 = r1[r2];
        if (r3 == 0) goto L9;
        if (r3 == 1) goto L9;
        r2 = r2 + 1;
    L9:
        return r2;
    }

    public final boolean A02() {
        if (this.A00 != (-1)) goto L5;
    L6:
        return true;
    L5:
        if (A00() < this.A00) goto L6;
        return false;
    }
}
