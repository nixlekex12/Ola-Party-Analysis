package com.facebook.ads.redexgen.X;

import java.util.ArrayList;
import java.util.List;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.38, reason: invalid class name */
/* JADX INFO: loaded from: assets/audience_network.dex */
public final class AnonymousClass38 extends C30243r {
    public BQ A00;
    public List<C3552Pp> A01;

    public AnonymousClass38(C3780Yn r7) {
        super(r7);
        this.A00 = new BQ(this, 1, null, null, null);
    }

    public final void A1y(RE r2) {
        BQ r0 = this.A00;
        if (r0 == null) goto L6;
        r0.A0c(r2);
        return;
    }

    public BQ getCarouselCardBehaviorHelper() {
        return this.A00;
    }

    public void setCardsInfo(ArrayList r2) {
        this.A01 = r2;
        this.A00.A0d(r2);
    }
}
