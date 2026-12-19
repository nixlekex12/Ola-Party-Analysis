package com.facebook.ads.redexgen.X;

import com.facebook.ads.internal.protocol.AdErrorType;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.af, reason: case insensitive filesystem */
/* JADX INFO: loaded from: assets/audience_network.dex */
public class C3857af extends KT {
    public final /* synthetic */ FY A00;
    public final /* synthetic */ C29761v A01;
    public final /* synthetic */ FG A02;

    public C3857af(FG r1, C29761v r2, FY r3) {
        this.A02 = r1;
        this.A01 = r2;
        this.A00 = r3;
    }

    @Override // com.facebook.ads.redexgen.X.KT
    public final void A06() {
        this.A02.A0Q(this.A01);
        this.A02.A0N(this.A00);
        this.A02.A00 = null;
        AdErrorType r3 = AdErrorType.RV_AD_TIMEOUT;
        this.A02.A0B.A0E().A4t(r3.getErrorCode(), r3.getDefaultErrorMessage());
        this.A02.A06.A0G(new C3386Jb(r3, ""));
    }
}
