package com.applovin.impl;

import com.applovin.impl.sdk.utils.JsonUtils;
import com.applovin.impl.sdk.utils.StringUtils;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes.dex */
public class gn extends hn {
    private final de h;

    public gn(de r2, com.applovin.impl.sdk.k r3) {
        super("TaskReportMaxReward", r3);
        this.h = r2;
    }

    @Override // com.applovin.impl.jn
    protected void a(int r5) {
        super.a(r5);
        if (com.applovin.impl.sdk.t.a() == false) goto L6;
        this.c.a(this.b, "Failed to report reward for mediated ad: " + this.h + " - error code: " + r5);
        return;
    }

    @Override // com.applovin.impl.jn
    protected void a(JSONObject r3) {
        JsonUtils.putString(r3, "ad_unit_id", this.h.getAdUnitId());
        JsonUtils.putString(r3, "placement", this.h.getPlacement());
        JsonUtils.putString(r3, "custom_data", this.h.e());
        String r0 = this.h.l0();
        if (StringUtils.isValidString(r0) == true) goto L6;
        r0 = "NO_MCODE";
    L6:
        JsonUtils.putString(r3, "mcode", r0);
        String r1 = this.h.A();
        if (StringUtils.isValidString(r1) == true) goto L10;
        r1 = "NO_BCODE";
    L10:
        JsonUtils.putString(r3, "bcode", r1);
    }

    @Override // com.applovin.impl.hn
    protected void b(JSONObject r4) {
        if (com.applovin.impl.sdk.t.a() == false) goto L6;
        this.c.a(this.b, "Reported reward successfully for mediated ad: " + this.h);
        return;
    }

    @Override // com.applovin.impl.jn
    protected String f() {
        return "2.0/mcr";
    }

    @Override // com.applovin.impl.hn
    protected ch h() {
        return this.h.h0();
    }

    @Override // com.applovin.impl.hn
    protected void i() {
        if (com.applovin.impl.sdk.t.a() == false) goto L6;
        this.c.b(this.b, "No reward result was found for mediated ad: " + this.h);
        return;
    }
}
