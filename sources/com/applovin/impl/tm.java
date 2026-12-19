package com.applovin.impl;

import com.applovin.impl.sdk.AppLovinError;
import com.applovin.impl.sdk.utils.JsonUtils;
import com.applovin.sdk.AppLovinAd;
import com.applovin.sdk.AppLovinAdLoadListener;
import org.json.JSONArray;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes.dex */
public class tm extends xl implements mb {
    private final JSONObject h;
    private final h0 i;
    private final AppLovinAdLoadListener j;

    public tm(JSONObject r2, h0 r3, AppLovinAdLoadListener r4, com.applovin.impl.sdk.k r5) {
        super("TaskProcessAdResponse", r5);
        if (r2 == null) goto L10;
        if (r3 == null) goto L8;
        this.h = r2;
        this.i = r3;
        this.j = r4;
        return;
    L8:
        throw new IllegalArgumentException("No zone specified");
    L10:
        throw new IllegalArgumentException("No response specified");
    }

    private void a(JSONObject r5) {
        String r0 = JsonUtils.getString(r5, "type", "undefined");
        if ("applovin".equalsIgnoreCase(r0) == false) goto L10;
        if (com.applovin.impl.sdk.t.a() == false) goto L7;
        this.c.a(this.b, "Starting task for AppLovin ad...");
    L7:
        xl r1 = new cn(r5, this.h, this, this.a);
    L8:
        this.a.l0().a(r1);
        return;
    L10:
        if ("vast".equalsIgnoreCase(r0) == false) goto L16;
        if (com.applovin.impl.sdk.t.a() == false) goto L14;
        this.c.a(this.b, "Starting task for VAST ad...");
    L14:
        this.a.l0().a(bn.a(r5, this.h, this, this.a));
        return;
    L16:
        if ("js_tag".equalsIgnoreCase(r0) == false) goto L22;
        if (com.applovin.impl.sdk.t.a() == false) goto L20;
        this.c.a(this.b, "Starting task for JS tag ad...");
    L20:
        r1 = new um(r5, this.h, this, this.a);
        goto L8
    L22:
        if (com.applovin.impl.sdk.t.a() == false) goto L24;
        this.c.b(this.b, "Unable to process ad of unknown type: " + r0);
    L24:
        failedToReceiveAdV2(new AppLovinError(-800, "Unknown ad type: " + r0));
    }

    @Override // com.applovin.sdk.AppLovinAdLoadListener
    public void adReceived(AppLovinAd r2) {
        AppLovinAdLoadListener r0 = this.j;
        if (r0 == null) goto L6;
        r0.adReceived(r2);
        return;
    }

    @Override // com.applovin.sdk.AppLovinAdLoadListener
    public void failedToReceiveAd(int r3) {
        failedToReceiveAdV2(new AppLovinError(r3, ""));
    }

    @Override // com.applovin.impl.mb
    public void failedToReceiveAdV2(AppLovinError r3) {
        AppLovinAdLoadListener r0 = this.j;
        if (r0 != null) goto L6;
        return;
    L6:
        if ((r0 instanceof mb) == false) goto L8;
        ((mb) r0).failedToReceiveAdV2(r3);
        return;
    L8:
        r0.failedToReceiveAd(r3.getCode());
    }

    @Override // java.lang.Runnable
    public void run() {
        JSONArray r0 = JsonUtils.getJSONArray(this.h, "ads", new JSONArray());
        if (r0.length() <= 0) goto L9;
        if (com.applovin.impl.sdk.t.a() == false) goto L7;
        this.c.a(this.b, "Processing ad...");
    L7:
        a(JsonUtils.getJSONObject(r0, 0, new JSONObject()));
        return;
    L9:
        if (com.applovin.impl.sdk.t.a() == false) goto L11;
        this.c.k(this.b, "No ads were returned from the server");
    L11:
        zp.a(this.i.e(), this.i.d(), this.h, this.a);
        failedToReceiveAdV2(AppLovinError.NO_FILL);
    }
}
