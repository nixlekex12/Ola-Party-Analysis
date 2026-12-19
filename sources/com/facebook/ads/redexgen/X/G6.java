package com.facebook.ads.redexgen.X;

import android.util.SparseArray;

/* JADX INFO: loaded from: assets/audience_network.dex */
public final class G6 {
    public G0 A00;
    public G2 A01;
    public final int A02;
    public final int A03;
    public final SparseArray<C3311Fz> A04;
    public final SparseArray<G1> A05;
    public final SparseArray<C3311Fz> A06;
    public final SparseArray<G1> A07;
    public final SparseArray<G4> A08;

    public G6(int r2, int r3) {
        this.A08 = new SparseArray();
        this.A06 = new SparseArray();
        this.A07 = new SparseArray();
        this.A04 = new SparseArray();
        this.A05 = new SparseArray();
        this.A03 = r2;
        this.A02 = r3;
    }

    public final void A00() {
        this.A08.clear();
        this.A06.clear();
        this.A07.clear();
        this.A04.clear();
        this.A05.clear();
        this.A00 = null;
        this.A01 = null;
    }
}
