package com.facebook.ads.redexgen.X;

import android.util.SparseArray;

/* JADX INFO: loaded from: assets/audience_network.dex */
public final class G4 {
    public final int A00;
    public final int A01;
    public final int A02;
    public final int A03;
    public final int A04;
    public final int A05;
    public final int A06;
    public final int A07;
    public final int A08;
    public final SparseArray<G5> A09;
    public final boolean A0A;

    public G4(int r1, boolean r2, int r3, int r4, int r5, int r6, int r7, int r8, int r9, int r10, SparseArray<G5> r11) {
        this.A03 = r1;
        this.A0A = r2;
        this.A08 = r3;
        this.A02 = r4;
        this.A04 = r5;
        this.A01 = r6;
        this.A00 = r7;
        this.A07 = r8;
        this.A06 = r9;
        this.A05 = r10;
        this.A09 = r11;
    }

    public final void A00(G4 r6) {
        if (r6 != null) goto L4;
        return;
    L4:
        SparseArray<G5> r4 = r6.A09;
        int r3 = 0;
    L6:
        if (r3 >= r4.size()) goto L8;
        SparseArray<G5> r2 = this.A09;
        int i = r4.keyAt(r3);
        r2.put(i, r4.valueAt(r3));
        r3 = r3 + 1;
        goto L6
    }
}
