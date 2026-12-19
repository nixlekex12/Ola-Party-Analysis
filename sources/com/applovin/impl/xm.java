package com.applovin.impl;

import com.applovin.impl.sdk.AppLovinError;
import com.applovin.impl.sdk.nativeAd.AppLovinNativeAdLoadListener;
import com.applovin.impl.sdk.utils.JsonUtils;
import com.applovin.mediation.MaxAdFormat;
import org.json.JSONArray;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes.dex */
public class xm extends xl {
    private final JSONObject h;
    private final AppLovinNativeAdLoadListener i;

    public xm(JSONObject r2, AppLovinNativeAdLoadListener r3, com.applovin.impl.sdk.k r4) {
        super("TaskProcessNativeAdResponse", r4);
        this.h = r2;
        this.i = r3;
    }

    @Override // java.lang.Runnable
    public void run() {
        JSONArray r0 = JsonUtils.getJSONArray(this.h, "ads", new JSONArray());
        if (r0.length() <= 0) goto L9;
        if (com.applovin.impl.sdk.t.a() == false) goto L7;
        this.c.a(this.b, "Processing ad...");
    L7:
        com.applovin.impl.sdk.nativeAd.b r1 = new com.applovin.impl.sdk.nativeAd.b(JsonUtils.getJSONObject(r0, 0, new JSONObject()), this.h, this.i, this.a);
        this.a.l0().a(r1);
        return;
    L9:
        if (com.applovin.impl.sdk.t.a() == false) goto L11;
        this.c.k(this.b, "No ads were returned from the server");
    L11:
        zp.a("native_native", MaxAdFormat.NATIVE, this.h, this.a);
        this.i.onNativeAdLoadFailed(AppLovinError.NO_FILL);
    }
}
