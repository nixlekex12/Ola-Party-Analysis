package com.facebook.ads.redexgen.X;

import com.facebook.ads.NativeAdBase;
import com.facebook.ads.NativeAdListener;

/* JADX INFO: loaded from: assets/audience_network.dex */
public final class JV implements NativeAdBase.NativeAdLoadConfigBuilder, NativeAdBase.NativeLoadAdConfig {
    public int A00;
    public int A01;
    public NativeAdBase.MediaCacheFlag A02;
    public String A03;
    public boolean A04;
    public final NativeAdBase A05;
    public final V2 A06;

    public JV(V2 r2, NativeAdBase r3) {
        this.A01 = -1;
        this.A00 = -1;
        this.A06 = r2;
        this.A05 = r3;
    }

    public final void A00() {
        if (this.A02 != null) goto L5;
        this.A02 = NativeAdBase.MediaCacheFlag.ALL;
    L5:
        JL r4 = JL.A00(this.A02);
        C6i r2 = new C6i(this.A04, this.A01, this.A00);
        this.A06.A1V(r4, this.A03, r2);
    }

    @Override // com.facebook.ads.NativeAdBase.NativeAdLoadConfigBuilder, com.facebook.ads.Ad.LoadConfigBuilder
    public final /* bridge */ /* synthetic */ com.facebook.ads.Ad.LoadAdConfig build() {
        return build();
    }

    @Override // com.facebook.ads.NativeAdBase.NativeAdLoadConfigBuilder, com.facebook.ads.Ad.LoadConfigBuilder
    public final NativeAdBase.NativeLoadAdConfig build() {
        return this;
    }

    @Override // com.facebook.ads.NativeAdBase.NativeAdLoadConfigBuilder
    public final NativeAdBase.NativeAdLoadConfigBuilder withAdListener(NativeAdListener r3) {
        this.A06.A1R(this.A05, r3);
        return this;
    }

    @Override // com.facebook.ads.NativeAdBase.NativeAdLoadConfigBuilder, com.facebook.ads.Ad.LoadConfigBuilder
    public final /* bridge */ /* synthetic */ com.facebook.ads.Ad.LoadConfigBuilder withBid(String r2) {
        return withBid(r2);
    }

    @Override // com.facebook.ads.NativeAdBase.NativeAdLoadConfigBuilder, com.facebook.ads.Ad.LoadConfigBuilder
    public final NativeAdBase.NativeAdLoadConfigBuilder withBid(String r1) {
        this.A03 = r1;
        return this;
    }

    @Override // com.facebook.ads.NativeAdBase.NativeAdLoadConfigBuilder
    public final NativeAdBase.NativeAdLoadConfigBuilder withMediaCacheFlag(NativeAdBase.MediaCacheFlag r1) {
        this.A02 = r1;
        return this;
    }

    @Override // com.facebook.ads.NativeAdBase.NativeAdLoadConfigBuilder
    public final NativeAdBase.NativeAdLoadConfigBuilder withPreloadedIconView(int r2, int r3) {
        this.A04 = true;
        this.A01 = r2;
        this.A00 = r3;
        return this;
    }
}
