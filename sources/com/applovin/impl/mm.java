package com.applovin.impl;

import com.applovin.impl.sdk.nativeAd.AppLovinNativeAdLoadListener;
import java.util.HashMap;
import java.util.Map;

/* JADX INFO: loaded from: classes.dex */
public class mm extends om {
    private final w k;

    public mm(w r3, AppLovinNativeAdLoadListener r4, com.applovin.impl.sdk.k r5) {
        super(h0.a("adtoken_zone"), "TaskFetchNativeTokenAd", r4, r5);
        this.k = r3;
    }

    @Override // com.applovin.impl.gm
    protected Map h() {
        HashMap r0 = new HashMap(2);
        r0.put("adtoken", this.k.b());
        r0.put("adtoken_prefix", this.k.d());
        return r0;
    }
}
