package com.applovin.impl;

import com.applovin.impl.sdk.utils.JsonUtils;
import com.applovin.sdk.AppLovinAdLoadListener;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes.dex */
public class cn extends xl {
    private final JSONObject h;
    private final JSONObject i;
    private final AppLovinAdLoadListener j;

    public cn(JSONObject r2, JSONObject r3, AppLovinAdLoadListener r4, com.applovin.impl.sdk.k r5) {
        super("TaskRenderAppLovinAd", r5);
        this.h = r2;
        this.i = r3;
        this.j = r4;
    }

    @Override // java.lang.Runnable
    public void run() {
        if (com.applovin.impl.sdk.t.a() == false) goto L5;
        this.c.a(this.b, "Rendering ad...");
    L5:
        com.applovin.impl.sdk.ad.a r0 = new com.applovin.impl.sdk.ad.a(this.h, this.i, this.a);
        boolean r1 = JsonUtils.getBoolean(this.h, "gs_load_immediately", Boolean.FALSE).booleanValue();
        boolean r2 = JsonUtils.getBoolean(this.h, "vs_load_immediately", Boolean.TRUE).booleanValue();
        bm r3 = new bm(r0, this.a, this.j);
        r3.c(r2);
        r3.b(r1);
        this.a.l0().a(r3, sm.b.b);
    }
}
