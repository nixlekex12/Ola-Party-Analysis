package com.applovin.impl;

import com.applovin.impl.sdk.utils.JsonUtils;
import com.applovin.sdk.AppLovinSdk;
import com.huawei.hms.framework.common.hianalytics.HianalyticsBaseData;
import java.util.HashMap;
import java.util.Map;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes.dex */
public class lm extends xl {
    private final b4.e h;

    class a extends en {
        final /* synthetic */ lm n;

        a(lm r1, com.applovin.impl.sdk.network.a r2, com.applovin.impl.sdk.k r3, boolean r4) {
            this.n = r1;
            super(r2, r3, r4);
        }

        @Override // com.applovin.impl.en, com.applovin.impl.b4.e
        public /* bridge */ /* synthetic */ void a(String r1, int r2, String r3, Object r4) {
            a(r1, r2, r3, (JSONObject) r4);
        }

        public void a(String r2, int r3, String r4, JSONObject r5) {
            lm.a(this.n).a(r2, r3, r4, r5);
        }

        @Override // com.applovin.impl.en, com.applovin.impl.b4.e
        public /* bridge */ /* synthetic */ void a(String r1, Object r2, int r3) {
            a(r1, (JSONObject) r2, r3);
        }

        public void a(String r2, JSONObject r3, int r4) {
            lm.a(this.n).a(r2, r3, r4);
        }
    }

    public lm(b4.e r3, com.applovin.impl.sdk.k r4) {
        super("TaskFetchMediationDebuggerInfo", r4, true);
        this.h = r3;
    }

    static /* synthetic */ b4.e a(lm r0) {
        return r0.h;
    }

    private JSONObject e() {
        JSONObject r0 = new JSONObject();
        JsonUtils.putJsonArrayIfValid(r0, "installed_mediation_adapters", ve.a(this.a));
        if (this.a.y() == null) goto L5;
        l0.a r1 = this.a.z().d();
    L6:
        JsonUtils.putStringIfValid(r0, "dnt_code", r1.b().b());
        Boolean r2 = y3.c().b(a());
        if (((Boolean) this.a.a(oj.S3)).booleanValue() == true) goto L9;
    L11:
        return r0;
    L9:
        if (Boolean.TRUE.equals(r2) == true) goto L11;
        JsonUtils.putStringIfValid(r0, "idfa", r1.a());
        goto L11
    L5:
        r1 = this.a.x().f();
        goto L6
    }

    protected Map f() {
        HashMap r0 = new HashMap();
        r0.put(HianalyticsBaseData.SDK_VERSION, AppLovinSdk.VERSION);
        if (((Boolean) this.a.a(oj.j5)).booleanValue() == true) goto L6;
        r0.put("sdk_key", this.a.d0());
    L6:
        if (this.a.y() == null) goto L8;
        Map r1 = this.a.y().b();
        Map r2 = this.a.y().k();
    L9:
        r0.put("package_name", String.valueOf(r1.get("package_name")));
        r0.put("app_version", String.valueOf(r1.get("app_version")));
        r0.put("platform", String.valueOf(r2.get("platform")));
        r0.put("os", String.valueOf(r2.get("os")));
        return r0;
    L8:
        r1 = this.a.x().A();
        r2 = this.a.x().G();
        goto L9
    }

    @Override // java.lang.Runnable
    public void run() {
        Map r0 = f();
        JSONObject r1 = e();
        if (((Boolean) this.a.a(oj.z5)).booleanValue() == false) goto L5;
    L6:
        JsonUtils.putAll(r1, r0);
        r0 = null;
    L7:
        a r2 = new a(this, com.applovin.impl.sdk.network.a.a(this.a).c("POST").b(le.j(this.a)).a(le.i(this.a)).b(r0).a(r1).a(new JSONObject()).c(((Long) this.a.a(qe.M6)).intValue()).a(qi.a.a(((Integer) this.a.a(oj.q5)).intValue())).a(), this.a, d());
        r2.c(qe.I6);
        r2.b(qe.J6);
        this.a.l0().a(r2);
        return;
    L5:
        if (((Boolean) this.a.a(oj.w5)).booleanValue() == false) goto L7;
        goto L6
    }
}
