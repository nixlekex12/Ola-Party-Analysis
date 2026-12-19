package com.applovin.impl;

import com.applovin.impl.sdk.utils.JsonUtils;
import com.applovin.impl.sdk.utils.StringUtils;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes.dex */
public class mn extends nn {
    private final de h;

    public mn(de r2, com.applovin.impl.sdk.k r3) {
        super("TaskValidateMaxReward", r3);
        this.h = r2;
    }

    @Override // com.applovin.impl.jn
    protected void a(int r2) {
        super.a(r2);
        if (r2 >= 400) goto L5;
    L7:
        String r3 = "network_timeout";
    L8:
        this.h.a(ch.a(r3));
        return;
    L5:
        if (r2 >= 500) goto L7;
        r3 = "rejected";
        goto L8
    }

    @Override // com.applovin.impl.nn
    protected void a(ch r2) {
        this.h.a(r2);
    }

    @Override // com.applovin.impl.jn
    protected void a(JSONObject r3) {
        JsonUtils.putString(r3, "ad_unit_id", this.h.getAdUnitId());
        JsonUtils.putString(r3, "placement", this.h.getPlacement());
        JsonUtils.putString(r3, "custom_data", this.h.e());
        JsonUtils.putString(r3, "ad_format", this.h.getFormat().getLabel());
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

    @Override // com.applovin.impl.jn
    protected String f() {
        return "2.0/mvr";
    }

    @Override // com.applovin.impl.nn
    protected boolean h() {
        return this.h.o0();
    }
}
