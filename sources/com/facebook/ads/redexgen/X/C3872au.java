package com.facebook.ads.redexgen.X;

import com.facebook.ads.AdError;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.au, reason: case insensitive filesystem */
/* JADX INFO: loaded from: assets/audience_network.dex */
public class C3872au implements InterfaceC29711q {
    public final /* synthetic */ C29631i A00;

    public C3872au(C29631i r1) {
        this.A00 = r1;
    }

    @Override // com.facebook.ads.redexgen.X.InterfaceC29711q
    public final void ACZ(AdError r3) {
        C29631i.A02(this.A00).AAe(AdError.CACHE_ERROR);
    }

    @Override // com.facebook.ads.redexgen.X.InterfaceC29711q
    public final void ACa() {
        C29631i.A02(this.A00).AAf();
    }
}
