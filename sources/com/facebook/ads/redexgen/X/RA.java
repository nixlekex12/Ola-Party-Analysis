package com.facebook.ads.redexgen.X;

/* JADX INFO: loaded from: assets/audience_network.dex */
public class RA extends AbstractC31428s<AnonymousClass93> {
    public final /* synthetic */ C9I A00;

    public RA(C9I r1) {
        this.A00 = r1;
    }

    private final void A00(AnonymousClass93 r4) {
        int r2 = r4.A00();
        int currentPositionMS = this.A00.A00;
        if (currentPositionMS <= 0) goto L9;
        int currentPositionMS2 = C9I.A09(this.A00).getDuration();
        if (r2 != currentPositionMS2) goto L9;
        int r1 = C9I.A09(this.A00).getDuration();
        int currentPositionMS3 = this.A00.A00;
        if (r1 <= currentPositionMS3) goto L9;
        return;
    L9:
        this.A00.A0f(r2);
    }

    @Override // com.facebook.ads.redexgen.X.AbstractC31428s
    public final Class<AnonymousClass93> A01() {
        return AnonymousClass93.class;
    }

    @Override // com.facebook.ads.redexgen.X.AbstractC31428s
    public final /* bridge */ /* synthetic */ void A03(C31408q r1) {
        A00((AnonymousClass93) r1);
    }
}
