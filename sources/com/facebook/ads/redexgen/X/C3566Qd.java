package com.facebook.ads.redexgen.X;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.Qd, reason: case insensitive filesystem */
/* JADX INFO: loaded from: assets/audience_network.dex */
public class C3566Qd extends AbstractC31428s<C9H> {
    public final /* synthetic */ C9I A00;

    public C3566Qd(C9I r1) {
        this.A00 = r1;
    }

    private final void A00(C9H r4) {
        int r2 = r4.A00();
        int duration = r4.A01();
        int currentPosition = this.A00.A00;
        if (currentPosition <= 0) goto L8;
        if (r2 != duration) goto L8;
        int currentPosition2 = this.A00.A00;
        if (duration <= currentPosition2) goto L8;
        return;
    L8:
        int currentPosition3 = r2 + 500;
        if (duration >= currentPosition3) goto L14;
        if (duration != 0) goto L13;
        C9I r1 = this.A00;
        int currentPosition4 = r1.A00;
        r1.A0e(currentPosition4);
        return;
    L13:
        this.A00.A0e(duration);
        return;
    L14:
        this.A00.A0e(r2);
    }

    @Override // com.facebook.ads.redexgen.X.AbstractC31428s
    public final Class<C9H> A01() {
        return C9H.class;
    }

    @Override // com.facebook.ads.redexgen.X.AbstractC31428s
    public final /* bridge */ /* synthetic */ void A03(C31408q r1) {
        A00((C9H) r1);
    }
}
