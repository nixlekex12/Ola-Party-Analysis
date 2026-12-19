package com.applovin.impl;

import com.applovin.impl.sdk.utils.JsonUtils;
import com.applovin.impl.sdk.utils.StringUtils;
import com.applovin.sdk.AppLovinAdRewardListener;
import java.util.Collections;
import java.util.Map;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes.dex */
public class ln extends nn {
    private final com.applovin.impl.sdk.ad.b h;
    private final AppLovinAdRewardListener i;

    public ln(com.applovin.impl.sdk.ad.b r2, AppLovinAdRewardListener r3, com.applovin.impl.sdk.k r4) {
        super("TaskValidateAppLovinReward", r4);
        this.h = r2;
        this.i = r3;
    }

    @Override // com.applovin.impl.jn
    protected void a(int r3) {
        super.a(r3);
        if (r3 >= 400) goto L5;
    L7:
        this.i.validationRequestFailed(this.h, r3);
        String r4 = "network_timeout";
    L8:
        this.h.a(ch.a(r4));
        return;
    L5:
        if (r3 >= 500) goto L7;
        this.i.userRewardRejected(this.h, Collections.emptyMap());
        r4 = "rejected";
        goto L8
    }

    @Override // com.applovin.impl.nn
    protected void a(ch r3) {
        this.h.a(r3);
        String r0 = r3.b();
        Map<String, String> r4 = r3.a();
        if (r0.equals("accepted") == false) goto L6;
        this.i.userRewardVerified(this.h, r4);
        return;
    L6:
        if (r0.equals("quota_exceeded") == false) goto L9;
        this.i.userOverQuota(this.h, r4);
        return;
    L9:
        if (r0.equals("rejected") == false) goto L11;
        this.i.userRewardRejected(this.h, r4);
        return;
    L11:
        this.i.validationRequestFailed(this.h, -400);
    }

    @Override // com.applovin.impl.jn
    protected void a(JSONObject r3) {
        JsonUtils.putString(r3, "zone_id", this.h.getAdZone().e());
        String r0 = this.h.getClCode();
        if (StringUtils.isValidString(r0) == true) goto L6;
        r0 = "NO_CLCODE";
    L6:
        JsonUtils.putString(r3, "clcode", r0);
    }

    @Override // com.applovin.impl.jn
    public String f() {
        return "2.0/vr";
    }

    @Override // com.applovin.impl.nn
    protected boolean h() {
        return this.h.O0();
    }
}
