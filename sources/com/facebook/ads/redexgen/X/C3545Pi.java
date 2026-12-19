package com.facebook.ads.redexgen.X;

import android.util.SparseArray;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.Pi, reason: case insensitive filesystem */
/* JADX INFO: loaded from: assets/audience_network.dex */
public final class C3545Pi {
    public final SparseArray<int[]> A00;

    public C3545Pi() {
        this.A00 = new SparseArray();
    }

    public final void A00(int r2, int[] r3) {
        this.A00.put(r2, r3);
    }

    public final boolean A01(int r2) {
        if (this.A00.indexOfKey(r2) < 0) goto L6;
        return true;
    L6:
        return false;
    }

    public final int[] A02(int r2) {
        return this.A00.get(r2);
    }
}
