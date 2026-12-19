package com.facebook.ads.redexgen.X;

import android.content.Context;
import com.facebook.ads.internal.api.BidderTokenProviderApi;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.5b, reason: invalid class name and case insensitive filesystem */
/* JADX INFO: loaded from: assets/audience_network.dex */
public final class C30585b implements BidderTokenProviderApi {
    public final C6T A00;

    public C30585b() {
        this.A00 = new C6T();
    }

    public final C6T A00() {
        return this.A00;
    }

    @Override // com.facebook.ads.internal.api.BidderTokenProviderApi
    public final String getBidderToken(Context r3) {
        return this.A00.A06(C30595c.A09(r3));
    }
}
