package com.facebook.ads.redexgen.X;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.bR, reason: case insensitive filesystem */
/* JADX INFO: loaded from: assets/audience_network.dex */
public class C3905bR extends KT {
    public final /* synthetic */ C3904bQ A00;
    public final /* synthetic */ B0 A01;

    public C3905bR(C3904bQ r1, B0 r2) {
        this.A00 = r1;
        this.A01 = r2;
    }

    @Override // com.facebook.ads.redexgen.X.KT
    public final void A06() {
        C3901bN.A0D(this.A00.A00);
        if (C3901bN.A06(this.A00.A00) == null) goto L6;
        this.A01.setAdViewabilityChecker(C3901bN.A06(this.A00.A00));
        C3901bN.A06(this.A00.A00).A0U();
        return;
    }
}
