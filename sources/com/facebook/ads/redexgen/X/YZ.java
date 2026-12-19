package com.facebook.ads.redexgen.X;

import com.facebook.ads.internal.dynamicloading.DynamicLoader;
import com.facebook.ads.internal.dynamicloading.DynamicLoaderFactory;

/* JADX INFO: loaded from: assets/audience_network.dex */
public class YZ extends KT {
    public final /* synthetic */ C3779Ym A00;

    public YZ(C3779Ym r1) {
        this.A00 = r1;
    }

    @Override // com.facebook.ads.redexgen.X.KT
    public final void A06() {
        DynamicLoader dynamicLoader = DynamicLoaderFactory.getDynamicLoader();
        if (dynamicLoader == null) goto L6;
        dynamicLoader.createBidderTokenProviderApi().getBidderToken(this.A00);
        return;
    }
}
