package com.yy.mobile.framework.revenuesdk.payservice.revenueservice.protocol;

import androidx.annotation.NonNull;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes10.dex */
public class a implements com.yy.mobile.framework.revenuesdk.payservice.revenueservice.request.b {
    public long a;
    public int b;
    public int c;
    public int d;
    public int e;
    public String f;
    public String g;
    public String h;
    public double i;
    public int j;
    public boolean k;
    public String l;
    public String m;
    public String n;

    public a(long r4, int r6, int r7, int r8, int r9, String r10, String r11, String r12, double r13, int r15, boolean r16, String r17, String r18, String r19, String r20) {
        this.a = r4;
        this.b = r6;
        this.c = r7;
        this.d = r8;
        this.e = r9;
        this.f = r10;
        this.g = r11;
        this.h = r12;
        this.i = r13;
        this.j = r15;
        this.k = r16;
        this.l = r17;
        this.m = r18;
        this.n = r19;
    }

    @Override // com.yy.mobile.framework.revenuesdk.payservice.revenueservice.request.b
    @NonNull
    public String getProtocol() {
        JSONObject r0 = new JSONObject();
        r0.put("cmd", 1022);     // Catch: JSONException -> L5
        r0.put("uid", this.a);     // Catch: JSONException -> L5
        r0.put("sid", this.b);     // Catch: JSONException -> L5
        r0.put("appId", this.c);     // Catch: JSONException -> L5
        r0.put("usedChannel", this.d);     // Catch: JSONException -> L5
        r0.put("currencyType", this.e);     // Catch: JSONException -> L5
        r0.put("seq", this.f);     // Catch: JSONException -> L5
        r0.put("payChannel", this.g);     // Catch: JSONException -> L5
        r0.put("payMethod", this.h);     // Catch: JSONException -> L5
        r0.put("amount", this.i);     // Catch: JSONException -> L5
        r0.put("chargeCurrencyConfigId", this.j);     // Catch: JSONException -> L5
        r0.put("needUnicast", this.k);     // Catch: JSONException -> L5
        r0.put("returnUrl", this.l);     // Catch: JSONException -> L5
        r0.put("expand", this.m);     // Catch: JSONException -> L5
        r0.put("clientVersion", this.n);     // Catch: JSONException -> L5
        return r0.toString();
    L5:
        e = move-exception;
        com.yy.mobile.framework.revenuesdk.baseapi.log.b.d("ChargeCurrencyRequest", "constructPSCIMessageRequest", e);
        return "";
    }
}
