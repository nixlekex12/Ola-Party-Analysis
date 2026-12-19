package com.facebook.ads.redexgen.X;

import com.facebook.ads.NativeAd;
import com.facebook.ads.internal.api.MediaViewVideoRendererApi;

/* JADX INFO: loaded from: assets/audience_network.dex */
public class VI implements JM {
    public final /* synthetic */ MediaViewVideoRendererApi A00;
    public final /* synthetic */ VE A01;

    public VI(VE r1, MediaViewVideoRendererApi r2) {
        this.A01 = r1;
        this.A00 = r2;
    }

    @Override // com.facebook.ads.redexgen.X.JM
    public final void AG3() {
        this.A00.setVolume(0.0f);
    }

    @Override // com.facebook.ads.redexgen.X.JM
    public final void AG8(NativeAd r4) {
        VE.A0G(this.A01, V2.A0L(r4.getInternalNativeAd()), null);
    }

    @Override // com.facebook.ads.redexgen.X.JM
    public final void AGn() {
        VE.A0F(this.A01);
    }
}
