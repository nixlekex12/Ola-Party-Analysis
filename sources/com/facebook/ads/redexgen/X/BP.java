package com.facebook.ads.redexgen.X;

/* JADX INFO: loaded from: assets/audience_network.dex */
public class BP extends MV {
    public final /* synthetic */ BK A00;

    public BP(BK r1) {
        this.A00 = r1;
    }

    private final void A00(MW r3) {
        if (this.A00.getVideoView() == null) goto L6;
        this.A00.A07.A0P().setVolume(this.A00.getVideoView().getVolume());
        return;
    }

    @Override // com.facebook.ads.redexgen.X.AbstractC31428s
    public final /* bridge */ /* synthetic */ void A03(C31408q r1) {
        A00((MW) r1);
    }
}
