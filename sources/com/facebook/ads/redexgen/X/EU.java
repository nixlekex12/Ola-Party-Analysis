package com.facebook.ads.redexgen.X;

import com.facebook.ads.VideoStartReason;

/* JADX INFO: loaded from: assets/audience_network.dex */
public class EU extends AbstractC3557Pu {
    public final /* synthetic */ C30645h A00;

    public EU(C30645h r1) {
        this.A00 = r1;
    }

    private final void A00(C9H r3) {
        C30645h.A00(this.A00).onCompleted();
        if (C3369Ih.A1H(C30645h.A00(this.A00).getContext()) == false) goto L6;
        C30645h.A00(this.A00).play(VideoStartReason.AUTO_STARTED);
        return;
    }

    @Override // com.facebook.ads.redexgen.X.AbstractC31428s
    public final /* bridge */ /* synthetic */ void A03(C31408q r1) {
        A00((C9H) r1);
    }
}
