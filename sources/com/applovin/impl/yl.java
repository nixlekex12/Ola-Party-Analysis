package com.applovin.impl;

import com.applovin.impl.sdk.utils.JsonUtils;
import com.huawei.hms.framework.common.hianalytics.HianalyticsBaseData;
import com.huawei.hms.push.constant.RemoteMessageConst;
import java.util.Map;
import org.json.JSONArray;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes.dex */
class yl extends xl {

    class a extends en {
        final /* synthetic */ yl n;

        a(yl r1, com.applovin.impl.sdk.network.a r2, com.applovin.impl.sdk.k r3) {
            this.n = r1;
            super(r2, r3);
        }

        @Override // com.applovin.impl.en, com.applovin.impl.b4.e
        public /* bridge */ /* synthetic */ void a(String r1, int r2, String r3, Object r4) {
            a(r1, r2, r3, (JSONObject) r4);
        }

        public void a(String r1, int r2, String r3, JSONObject r4) {
            c4.a(r2, this.a);
        }

        @Override // com.applovin.impl.en, com.applovin.impl.b4.e
        public /* bridge */ /* synthetic */ void a(String r1, Object r2, int r3) {
            a(r1, (JSONObject) r2, r3);
        }

        public void a(String r1, JSONObject r2, int r3) {
            yl.a(this.n, r2);
        }
    }

    yl(com.applovin.impl.sdk.k r2) {
        super("TaskApiSubmitData", r2);
    }

    static /* synthetic */ void a(yl r0, JSONObject r1) {
        r0.a(r1);
    }

    private void a(Map r4, JSONObject r5) {
        a r6 = new a(this, com.applovin.impl.sdk.network.a.a(this.a).b(c4.b("2.0/device", this.a)).a(c4.a("2.0/device", this.a)).b(r4).a(r5).c("POST").b(((Boolean) this.a.a(oj.J5)).booleanValue()).a(new JSONObject()).a(((Integer) this.a.a(oj.i3)).intValue()).a(qi.a.a(((Integer) this.a.a(oj.u5)).intValue())).a(), this.a);
        r6.c(oj.K0);
        r6.b(oj.L0);
        this.a.l0().a(r6);
    }

    private void a(JSONObject r5) {
        JSONObject r6 = JsonUtils.getJSONObject(JsonUtils.getJSONArray(r5, "results", new JSONArray()), 0, new JSONObject());
        this.a.h0().a(oj.g, JsonUtils.getString(r6, "device_id", ""));
        this.a.h0().a(oj.k, JsonUtils.getString(r6, RemoteMessageConst.DEVICE_TOKEN, ""));
        c4.a(r6, this.a);
        this.a.F().b();
    }

    private void b(JSONObject r3) {
        if (((Boolean) this.a.a(oj.L4)).booleanValue() == false) goto L6;
        JsonUtils.putJSONObjectIfValid(r3, "stats", this.a.F().c());
        return;
    }

    private void c(JSONObject r5) {
        if (this.a.y() == null) goto L5;
        com.applovin.impl.sdk.m r0 = this.a.y();
        Map r1 = r0.d();
        Map r2 = r0.b();
    L6:
        zp.a("platform", "type", r1);
        zp.a("api_level", HianalyticsBaseData.SDK_VERSION, r1);
        JsonUtils.putObject(r5, "device_info", new JSONObject(r1));
        zp.a(HianalyticsBaseData.SDK_VERSION, "applovin_sdk_version", r2);
        zp.a("ia", "installed_at", r2);
        JsonUtils.putObject(r5, "app_info", new JSONObject(r2));
        return;
    L5:
        com.applovin.impl.sdk.l r3 = this.a.x();
        r1 = r3.l();
        r2 = r3.A();
        goto L6
    }

    @Override // java.lang.Runnable
    public void run() {
        if (com.applovin.impl.sdk.t.a() == false) goto L5;
        this.c.d(this.b, "Submitting user data...");
    L5:
        Map r0 = c4.c(this.a);
        JSONObject r1 = new JSONObject();
        c(r1);
        b(r1);
        if (((Boolean) this.a.a(oj.C5)).booleanValue() == false) goto L8;
    L9:
        JsonUtils.putAll(r1, r0);
        r0 = null;
    L10:
        a(r0, r1);
        return;
    L8:
        if (((Boolean) this.a.a(oj.w5)).booleanValue() == false) goto L10;
        goto L9
    }
}
