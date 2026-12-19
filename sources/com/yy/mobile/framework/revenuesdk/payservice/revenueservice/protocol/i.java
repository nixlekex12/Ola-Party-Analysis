package com.yy.mobile.framework.revenuesdk.payservice.revenueservice.protocol;

import java.util.ArrayList;
import java.util.List;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes10.dex */
public class i {
    public int a;
    public long b;
    public String c;
    public String d;
    public int e;
    public List<com.yy.mobile.framework.revenuesdk.payapi.bean.h> f;

    public i(String r2) {
        this.a = 2060;
        this.f = new ArrayList();
        d(r2);
    }

    private List<com.yy.mobile.framework.revenuesdk.payapi.bean.f> a(JSONArray r8) {
        ArrayList r0 = new ArrayList();
        if (r8 != null) goto L5;
        return r0;
    L5:
        int r1 = r8.length();
        int r2 = 0;
    L6:
        if (r2 >= r1) goto L12;
        JSONObject r3 = r8.optJSONObject(r2);
        if (r3 == null) goto L11;
        com.yy.mobile.framework.revenuesdk.payapi.bean.f r4 = new com.yy.mobile.framework.revenuesdk.payapi.bean.f();
        r4.a = r3.optInt("offers_currency_type");
        r4.b = r3.optLong("offers_currency_amount");
        r4.c = r3.optString("offers_currency_name");
        r0.add(r4);
    L11:
        r2 = r2 + 1;
        goto L6
    L12:
        return r0;
    }

    private List<com.yy.mobile.framework.revenuesdk.payapi.bean.i> c(JSONArray r7) {
        ArrayList r0 = new ArrayList();
        if (r7 != null) goto L5;
        return r0;
    L5:
        int r1 = r7.length();
        int r2 = 0;
    L6:
        if (r2 >= r1) goto L12;
        JSONObject r3 = r7.optJSONObject(r2);
        if (r3 == null) goto L11;
        com.yy.mobile.framework.revenuesdk.payapi.bean.i r4 = new com.yy.mobile.framework.revenuesdk.payapi.bean.i();
        r4.a = r3.optInt("propid");
        r4.b = r3.optInt("count");
        r4.c = r3.optInt("type");
        r0.add(r4);
    L11:
        r2 = r2 + 1;
        goto L6
    L12:
        return r0;
    }

    public List<com.yy.mobile.framework.revenuesdk.payapi.bean.h> b(JSONArray r8) {
        ArrayList r0 = new ArrayList();
        if (r8 != null) goto L5;
        return r0;
    L5:
        int r1 = r8.length();
        int r2 = 0;
    L6:
        if (r2 >= r1) goto L12;
        JSONObject r3 = r8.optJSONObject(r2);
        if (r3 == null) goto L11;
        com.yy.mobile.framework.revenuesdk.payapi.bean.h r4 = new com.yy.mobile.framework.revenuesdk.payapi.bean.h();
        r4.a = r3.optInt("cid");
        r4.b = r3.optString("offersTips");
        r4.c = r3.optString("name");
        r4.d = r3.optInt("level");
        r4.e = Double.valueOf(r3.optDouble("srcAmount"));
        r4.f = r3.optString("srcCurrencySymbol");
        r4.g = r3.optLong("destAmount");
        r4.h = r3.optInt("offersType");
        r4.i = r3.optInt("offersRate");
        r4.j = r3.optBoolean("offers_currency_same");
        r4.l = r3.optString("offers_currency_name");
        r4.k = r3.optInt("offers_currency_type");
        r4.m = r3.optBoolean("hasAct");
        r4.n = r3.optBoolean("hasCurrencyAct");
        r4.o = r3.optBoolean("hasDestCurrencyAct");
        r4.p = r3.optLong("spAmount");
        r4.q = r3.optLong("spSumAmount");
        r4.r = r3.optBoolean("hasOtherCurrencyAct");
        r4.s = r3.optInt("otherCurrenciesSum");
        r4.t.addAll(a(r3.optJSONArray("otherCurrencies")));
        r4.u = r3.optBoolean("hasFirstRush");
        r4.v = r3.optLong("firstRushAmount");
        r4.w = r3.optBoolean("hasPropsAct");
        r4.x = r3.optInt("propsSum");
        r4.y.addAll(c(r3.optJSONArray("props")));
        r4.z = Double.valueOf(r3.optDouble("chargeRate"));
        r4.A = r3.optString("productId");
        r4.B = r3.optString("expand");
        r4.C = r3.optString("currencyCode");
        r4.D = r3.optString("otherPrice");
        r4.E = r3.optString("payChannel");
        r4.F = r3.optString("payMethod");
        r4.G = r3.optString("subChannel");
        r4.H = r3.optString("payType");
        r4.I = r3.optInt("usedChannelType");
        r0.add(r4);
    L11:
        r2 = r2 + 1;
        goto L6
    L12:
        return r0;
    }

    public void d(String r6) {
        if (r6 != null) goto L5;
    L17:
        com.yy.mobile.framework.revenuesdk.baseapi.log.b.e("GetChargeCurrencyConfigChannelsResponse", "parserResponse error, jsonMsg is empty.", new Object[0]);
        return;
    L5:
        if ("".equals(r6.trim()) == true) goto L17;
        JSONObject r2 = new JSONObject(r6);     // Catch: Throwable -> L12 JSONException -> L14
        int r7 = r2.optInt("cmd");     // Catch: Throwable -> L12 JSONException -> L14
        if (this.a != r7) goto L11;
        this.b = r2.optLong("uid");     // Catch: Throwable -> L12 JSONException -> L14
        this.c = r2.optString("seq");     // Catch: Throwable -> L12 JSONException -> L14
        this.d = r2.optString("expand");     // Catch: Throwable -> L12 JSONException -> L14
        this.e = r2.optInt("currencyType");     // Catch: Throwable -> L12 JSONException -> L14
        this.f.addAll(b(r2.optJSONArray("confList")));     // Catch: Throwable -> L12 JSONException -> L14
        return;
    L11:
        throw new Exception(this.a + " != " + r7);     // Catch: Throwable -> L12 JSONException -> L14
    L12:
        e = move-exception;
        com.yy.mobile.framework.revenuesdk.baseapi.log.b.d("GetChargeCurrencyConfigChannelsResponse", "parserResponse error.", e);
    }

    public String toString() {
        return "GetChargeCurrencyConfigChannelsResponse{cmd=" + this.a + ", uid=" + this.b + ", seq='" + this.c + "', expand='" + this.d + "', currencyType=" + this.e + ", confList=" + this.f + '}';
    }
}
