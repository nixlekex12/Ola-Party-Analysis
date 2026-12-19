package com.applovin.impl;

import com.applovin.sdk.AppLovinAdLoadListener;
import java.util.HashMap;
import java.util.Map;

/* JADX INFO: loaded from: classes.dex */
public class pm extends nm {
    private final w k;

    public pm(w r3, AppLovinAdLoadListener r4, com.applovin.impl.sdk.k r5) {
        super(h0.a("adtoken_zone"), r4, "TaskFetchTokenAd", r5);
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
