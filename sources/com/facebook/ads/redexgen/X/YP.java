package com.facebook.ads.redexgen.X;

import com.facebook.ads.internal.bridge.gms.AdvertisingId;

/* JADX INFO: loaded from: assets/audience_network.dex */
public class YP implements InterfaceC31117j {
    public final /* synthetic */ AdvertisingId A00;
    public final /* synthetic */ YO A01;

    public YP(YO r1, AdvertisingId r2) {
        this.A01 = r1;
        this.A00 = r2;
    }

    @Override // com.facebook.ads.redexgen.X.InterfaceC31117j
    public final boolean A97() {
        return this.A00.isLimitAdTracking();
    }

    @Override // com.facebook.ads.redexgen.X.InterfaceC31117j
    public final String getId() {
        return this.A00.getId();
    }
}
