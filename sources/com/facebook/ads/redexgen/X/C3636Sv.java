package com.facebook.ads.redexgen.X;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.Sv, reason: case insensitive filesystem */
/* JADX INFO: loaded from: assets/audience_network.dex */
public class C3636Sv implements L8 {
    public final /* synthetic */ int A00;
    public final /* synthetic */ KT A01;
    public final /* synthetic */ AbstractC3633Ss A02;

    public C3636Sv(AbstractC3633Ss r1, int r2, KT r3) {
        this.A02 = r1;
        this.A00 = r2;
        this.A01 = r3;
    }

    @Override // com.facebook.ads.redexgen.X.L8
    public final void ABA() {
        this.A01.run();
    }

    @Override // com.facebook.ads.redexgen.X.L8
    public final void ACm(float r4) {
        this.A02.A07.setProgress(100.0f * (1.0f - (r4 / this.A00)));
    }
}
