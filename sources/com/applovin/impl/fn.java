package com.applovin.impl;

import com.applovin.impl.sdk.utils.JsonUtils;
import com.applovin.impl.sdk.utils.StringUtils;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes.dex */
public class fn extends hn {
    private final com.applovin.impl.sdk.ad.b h;

    public fn(com.applovin.impl.sdk.ad.b r2, com.applovin.impl.sdk.k r3) {
        super("TaskReportAppLovinReward", r3);
        this.h = r2;
    }

    @Override // com.applovin.impl.jn
    protected void a(int r5) {
        super.a(r5);
        if (com.applovin.impl.sdk.t.a() == false) goto L6;
        this.c.b(this.b, "Failed to report reward for ad: " + this.h + " - error code: " + r5);
        return;
    }

    @Override // com.applovin.impl.jn
    protected void a(JSONObject r3) {
        JsonUtils.putString(r3, "zone_id", this.h.getAdZone().e());
        JsonUtils.putInt(r3, "fire_percent", this.h.V());
        String r0 = this.h.getClCode();
        if (StringUtils.isValidString(r0) == true) goto L6;
        r0 = "NO_CLCODE";
    L6:
        JsonUtils.putString(r3, "clcode", r0);
    }

    @Override // com.applovin.impl.hn
    protected void b(JSONObject r4) {
        if (com.applovin.impl.sdk.t.a() == false) goto L6;
        this.c.a(this.b, "Reported reward successfully for ad: " + this.h);
        return;
    }

    @Override // com.applovin.impl.jn
    protected String f() {
        return "2.0/cr";
    }

    @Override // com.applovin.impl.hn
    protected ch h() {
        return this.h.f();
    }

    @Override // com.applovin.impl.hn
    protected void i() {
        if (com.applovin.impl.sdk.t.a() == false) goto L6;
        this.c.b(this.b, "No reward result was found for ad: " + this.h);
        return;
    }
}
