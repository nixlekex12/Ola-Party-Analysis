package com.facebook.ads.redexgen.X;

/* JADX INFO: loaded from: assets/audience_network.dex */
public final class GQ implements Comparable<GQ> {
    public final int A00;
    public final GM A01;

    public GQ(int r1, GM r2) {
        this.A00 = r1;
        this.A01 = r2;
    }

    private final int A00(GQ r3) {
        return this.A00 - r3.A00;
    }

    @Override // java.lang.Comparable
    public final /* bridge */ /* synthetic */ int compareTo(GQ r2) {
        return A00(r2);
    }
}
