package com.yy.mobile.framework.revenuesdk.payservice.revenueservice.protocol;

import com.huawei.hms.framework.common.hianalytics.CrashHianalyticsData;
import java.util.ArrayList;
import java.util.List;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes10.dex */
public class g {
    public int a;
    public long b;
    public String c;
    public int d;
    public int e;
    public String f;
    public int g;
    public List<com.yy.mobile.framework.revenuesdk.payapi.bean.d> h;

    public g(String r2) {
        this.a = 2052;
        this.h = new ArrayList();
        b(r2);
    }

    private List<com.yy.mobile.framework.revenuesdk.payapi.bean.d> a(JSONArray r11) {
        ArrayList r0 = new ArrayList();
        if (r11 != null) goto L5;
        return r0;
    L5:
        int r1 = r11.length();
        int r2 = 0;
    L6:
        if (r2 >= r1) goto L12;
        JSONObject r3 = r11.optJSONObject(r2);
        if (r3 == null) goto L11;
        com.yy.mobile.framework.revenuesdk.payapi.bean.d r4 = new com.yy.mobile.framework.revenuesdk.payapi.bean.d();
        r4.a = r3.optInt("cid");
        r4.b = r3.optBoolean("couponEnabled");
        r4.c = r3.optDouble("srcAmount", 0.0d);
        r4.d = r3.optDouble("discountAmount", 0.0d);
        r4.e = r3.optString("discountProductId");
        r4.f = r3.optString("srcCurrencySymbol");
        r0.add(r4);
    L11:
        r2 = r2 + 1;
        goto L6
    L12:
        return r0;
    }

    public void b(String r6) {
        if (r6 != null) goto L5;
    L17:
        com.yy.mobile.framework.revenuesdk.baseapi.log.b.e("GetChargeCouponDiscountResponse", "parserResponse error, jsonMsg is empty.", new Object[0]);
        return;
    L5:
        if ("".equals(r6.trim()) == true) goto L17;
        JSONObject r2 = new JSONObject(r6);     // Catch: Throwable -> L12 JSONException -> L14
        int r7 = r2.optInt("cmd");     // Catch: Throwable -> L12 JSONException -> L14
        if (this.a != r7) goto L11;
        this.b = r2.optLong("uid");     // Catch: Throwable -> L12 JSONException -> L14
        this.c = r2.optString("seq");     // Catch: Throwable -> L12 JSONException -> L14
        this.d = r2.optInt("appId");     // Catch: Throwable -> L12 JSONException -> L14
        this.e = r2.optInt("result");     // Catch: Throwable -> L12 JSONException -> L14
        this.f = r2.optString(CrashHianalyticsData.MESSAGE);     // Catch: Throwable -> L12 JSONException -> L14
        this.g = r2.optInt("userCouponId");     // Catch: Throwable -> L12 JSONException -> L14
        this.h.addAll(a(r2.optJSONArray("discountList")));     // Catch: Throwable -> L12 JSONException -> L14
        return;
    L11:
        throw new Exception(this.a + " != " + r7);     // Catch: Throwable -> L12 JSONException -> L14
    L12:
        e = move-exception;
        com.yy.mobile.framework.revenuesdk.baseapi.log.b.d("GetChargeCouponDiscountResponse", "parserResponse error.", e);
    }
}
