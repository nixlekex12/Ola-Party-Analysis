package com.facebook.ads.redexgen.X;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.an, reason: case insensitive filesystem */
/* JADX INFO: loaded from: assets/audience_network.dex */
public class C3865an extends KT {
    public final /* synthetic */ AbstractC3864am A00;
    public final /* synthetic */ C3386Jb A01;

    public C3865an(AbstractC3864am r1, C3386Jb r2) {
        this.A00 = r1;
        this.A01 = r2;
    }

    @Override // com.facebook.ads.redexgen.X.KT
    public final void A06() {
        this.A00.A0B.A0E().A4t(this.A01.A03().getErrorCode(), this.A01.A04());
        if (this.A00.A06 == null) goto L6;
        this.A00.A06.A0G(this.A01);
        return;
    }
}
