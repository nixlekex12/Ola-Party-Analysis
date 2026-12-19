package com.applovin.impl;

import com.applovin.impl.sdk.AppLovinError;
import com.applovin.impl.sdk.nativeAd.AppLovinNativeAdLoadListener;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes.dex */
public abstract class om extends gm {
    private final AppLovinNativeAdLoadListener j;

    public om(h0 r1, String r2, AppLovinNativeAdLoadListener r3, com.applovin.impl.sdk.k r4) {
        super(r1, r2, r4);
        this.j = r3;
    }

    @Override // com.applovin.impl.gm
    protected xl a(JSONObject r4) {
        return new xm(r4, this.j, this.a);
    }

    @Override // com.applovin.impl.gm
    protected void a(int r3, String r4) {
        super.a(r3, r4);
        this.j.onNativeAdLoadFailed(new AppLovinError(r3, r4));
    }

    @Override // com.applovin.impl.gm
    protected String e() {
        return c4.d(this.a);
    }

    @Override // com.applovin.impl.gm
    protected String f() {
        return c4.e(this.a);
    }
}
