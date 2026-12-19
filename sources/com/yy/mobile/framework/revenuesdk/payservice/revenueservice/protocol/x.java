package com.yy.mobile.framework.revenuesdk.payservice.revenueservice.protocol;

import androidx.annotation.NonNull;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes10.dex */
public class x implements com.yy.mobile.framework.revenuesdk.payservice.revenueservice.request.b {
    public long a;
    public int b;
    public int c;
    public int d;
    public int e;
    public String f;
    private final String g;
    private final String h;
    public String i;

    public x(long r1, int r3, int r4, int r5, int r6, String r7, String r8, String r9, String r10, String r11) {
        this.a = r1;
        this.b = r3;
        this.c = r4;
        this.d = r5;
        this.e = r6;
        this.f = r7;
        this.g = r9;
        this.h = r10;
        this.i = r11;
    }

    @Override // com.yy.mobile.framework.revenuesdk.payservice.revenueservice.request.b
    @NonNull
    public String getProtocol() {
        JSONObject r1 = new JSONObject();
        r1.put("cmd", 1045);     // Catch: JSONException -> L5
        r1.put("uid", this.a);     // Catch: JSONException -> L5
        r1.put("sid", this.b);     // Catch: JSONException -> L5
        r1.put("appId", this.c);     // Catch: JSONException -> L5
        r1.put("usedChannel", this.d);     // Catch: JSONException -> L5
        r1.put("currencyType", this.e);     // Catch: JSONException -> L5
        r1.put("seq", this.f);     // Catch: JSONException -> L5
        r1.put("purchaseData", this.g);     // Catch: JSONException -> L5
        r1.put("purchaseSign", this.h);     // Catch: JSONException -> L5
        r1.put("expand", this.i);     // Catch: JSONException -> L5
        return r1.toString().replaceAll("", "");
    L5:
        e = move-exception;
        com.yy.mobile.framework.revenuesdk.baseapi.log.b.d("ReportPurchaseRequest", "constructPSCIMessageRequest", e);
        return "";
    }
}
