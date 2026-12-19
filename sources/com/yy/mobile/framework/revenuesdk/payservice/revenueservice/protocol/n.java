package com.yy.mobile.framework.revenuesdk.payservice.revenueservice.protocol;

import androidx.annotation.NonNull;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes10.dex */
public class n implements com.yy.mobile.framework.revenuesdk.payservice.revenueservice.request.b {
    public String a;
    public long b;
    public int c;
    public int d;
    public int e;
    public int f;

    public n(String r1, long r2, int r4, int r5, int r6, int r7, String r8) {
        this.a = r1;
        this.b = r2;
        this.c = r4;
        this.d = r5;
        this.e = r6;
        this.f = r7;
    }

    @Override // com.yy.mobile.framework.revenuesdk.payservice.revenueservice.request.b
    @NonNull
    public String getProtocol() {
        JSONObject r0 = new JSONObject();
        r0.put("cmd", 1026);     // Catch: JSONException -> L5
        r0.put("seq", this.a);     // Catch: JSONException -> L5
        r0.put("uid", this.b);     // Catch: JSONException -> L5
        r0.put("appId", this.c);     // Catch: JSONException -> L5
        r0.put("usedChannel", this.d);     // Catch: JSONException -> L5
        r0.put("currencyType", this.e);     // Catch: JSONException -> L5
        r0.put("activityId", this.f);     // Catch: JSONException -> L5
        return r0.toString();
    L5:
        e = move-exception;
        com.yy.mobile.framework.revenuesdk.baseapi.log.b.d("GetHasChargeInActivityRequest", "constructPSCIMessageRequest error.", e);
        return "";
    }
}
