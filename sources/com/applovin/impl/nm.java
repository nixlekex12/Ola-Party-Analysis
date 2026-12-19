package com.applovin.impl;

import com.applovin.impl.sdk.AppLovinError;
import com.applovin.sdk.AppLovinAdLoadListener;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes.dex */
public class nm extends gm {
    private final AppLovinAdLoadListener j;

    public nm(h0 r2, AppLovinAdLoadListener r3, com.applovin.impl.sdk.k r4) {
        this(r2, r3, "TaskFetchNextAd", r4);
    }

    public nm(h0 r1, AppLovinAdLoadListener r2, String r3, com.applovin.impl.sdk.k r4) {
        super(r1, r3, r4);
        this.j = r2;
    }

    @Override // com.applovin.impl.gm
    protected xl a(JSONObject r5) {
        return new tm(r5, this.h, this.j, this.a);
    }

    @Override // com.applovin.impl.gm
    protected void a(int r3, String r4) {
        super.a(r3, r4);
        AppLovinAdLoadListener r0 = this.j;
        if ((r0 instanceof mb) == false) goto L5;
        AppLovinError r1 = new AppLovinError(r3, r4);
        ((mb) this.j).failedToReceiveAdV2(r1);
        return;
    L5:
        r0.failedToReceiveAd(r3);
    }

    @Override // com.applovin.impl.gm
    protected String e() {
        return c4.a(this.a);
    }

    @Override // com.applovin.impl.gm
    protected String f() {
        return c4.b(this.a);
    }
}
