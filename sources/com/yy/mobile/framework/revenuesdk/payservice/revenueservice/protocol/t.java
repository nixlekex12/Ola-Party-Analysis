package com.yy.mobile.framework.revenuesdk.payservice.revenueservice.protocol;

import androidx.annotation.NonNull;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes10.dex */
public class t implements com.yy.mobile.framework.revenuesdk.payservice.revenueservice.request.b {
    public String a;
    public long b;
    public int c;
    public int d;
    public boolean e;
    public int f;
    public int g;
    public boolean h;

    public t(String r1, long r2, int r4, String r5, int r6, boolean r7, int r8, int r9, boolean r10) {
        this.a = r1;
        this.b = r2;
        this.c = r4;
        this.d = r6;
        this.e = r7;
        this.f = r8;
        this.g = r9;
        this.h = r10;
    }

    @Override // com.yy.mobile.framework.revenuesdk.payservice.revenueservice.request.b
    @NonNull
    public String getProtocol() {
        JSONObject r0 = new JSONObject();
        r0.put("cmd", 1047);     // Catch: JSONException -> L5
        r0.put("seq", this.a);     // Catch: JSONException -> L5
        r0.put("uid", this.b);     // Catch: JSONException -> L5
        r0.put("appId", this.c);     // Catch: JSONException -> L5
        r0.put("goodsType", this.d);     // Catch: JSONException -> L5
        r0.put("hasUsed", this.e);     // Catch: JSONException -> L5
        r0.put("page", this.f);     // Catch: JSONException -> L5
        r0.put("pageSize", this.g);     // Catch: JSONException -> L5
        r0.put("includeExpire", this.h);     // Catch: JSONException -> L5
        return r0.toString();
    L5:
        e = move-exception;
        com.yy.mobile.framework.revenuesdk.baseapi.log.b.d("GetUserCouponStoreRequest", "constructPSCIMessageRequest error.", e);
        return "";
    }
}
