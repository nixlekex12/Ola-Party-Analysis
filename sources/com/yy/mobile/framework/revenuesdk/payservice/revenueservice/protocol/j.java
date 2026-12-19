package com.yy.mobile.framework.revenuesdk.payservice.revenueservice.protocol;

import androidx.annotation.NonNull;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes10.dex */
public class j implements com.yy.mobile.framework.revenuesdk.payservice.revenueservice.request.b {
    public long a;
    public int b;
    public int c;
    public int d;
    public String e;
    public String f;

    public j(long r1, int r3, int r4, int r5, String r6, String r7, String r8) {
        this.a = r1;
        this.b = r3;
        this.c = r4;
        this.d = r5;
        this.e = r6;
        this.f = r8;
    }

    @Override // com.yy.mobile.framework.revenuesdk.payservice.revenueservice.request.b
    @NonNull
    public String getProtocol() {
        JSONObject r0 = new JSONObject();
        r0.put("cmd", 1021);     // Catch: JSONException -> L5
        r0.put("uid", this.a);     // Catch: JSONException -> L5
        r0.put("appId", this.b);     // Catch: JSONException -> L5
        r0.put("usedChannel", this.c);     // Catch: JSONException -> L5
        r0.put("currencyType", this.d);     // Catch: JSONException -> L5
        r0.put("seq", this.e);     // Catch: JSONException -> L5
        r0.put("expand", this.f);     // Catch: JSONException -> L5
        return r0.toString();
    L5:
        e = move-exception;
        com.yy.mobile.framework.revenuesdk.baseapi.log.b.d("GetChargeCurrencyConfigRequest", "constructPSCIMessageRequest error.", e);
        return "";
    }
}
