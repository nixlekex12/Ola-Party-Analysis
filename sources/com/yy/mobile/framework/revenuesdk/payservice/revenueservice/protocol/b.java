package com.yy.mobile.framework.revenuesdk.payservice.revenueservice.protocol;

import com.huawei.hms.framework.common.hianalytics.CrashHianalyticsData;
import com.huawei.hms.support.hianalytics.HiAnalyticsConstant;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes10.dex */
public class b {
    public int a;
    public int b;
    public long c;
    public String d;
    public int e;
    public int f;
    public String g;
    public String h;
    public String i;
    public String j;
    public String k;
    public String l;
    public String m;
    public String n;

    public b(String r2) {
        this.a = 2022;
        a(r2);
    }

    public void a(String r5) {
        if (r5 != null) goto L5;
    L15:
        com.yy.mobile.framework.revenuesdk.baseapi.log.b.e("ChargeCurrencyResponse", "parserResponse error, jsonMsg is empty.", new Object[0]);
        return;
    L5:
        if ("".equals(r5.trim()) == true) goto L15;
        JSONObject r1 = new JSONObject(r5);     // Catch: Exception -> L12
        int r6 = r1.optInt("cmd");     // Catch: Exception -> L12
        if (this.a != r6) goto L11;
        this.b = r1.optInt(HiAnalyticsConstant.HaKey.BI_KEY_APPID);     // Catch: Exception -> L12
        this.c = r1.optLong("uid");     // Catch: Exception -> L12
        this.d = r1.optString("seq");     // Catch: Exception -> L12
        this.e = r1.optInt("usedChannel");     // Catch: Exception -> L12
        this.f = r1.optInt("result");     // Catch: Exception -> L12
        this.g = r1.optString("orderId");     // Catch: Exception -> L12
        this.h = r1.optString("payUrl");     // Catch: Exception -> L12
        this.i = r1.optString("traceId");     // Catch: Exception -> L12
        this.j = r1.optString("expand");     // Catch: Exception -> L12
        this.k = r1.optString("payChannel");     // Catch: Exception -> L12
        this.l = r1.optString("payMethod");     // Catch: Exception -> L12
        this.m = r1.optString("closeRiskEnhance");     // Catch: Exception -> L12
        this.n = r1.optString(CrashHianalyticsData.MESSAGE);     // Catch: Exception -> L12
        return;
    L11:
        throw new Exception(this.a + " != " + r6);     // Catch: Exception -> L12
    L12:
        e = move-exception;
        com.yy.mobile.framework.revenuesdk.baseapi.log.b.d("ChargeCurrencyResponse", "parserResponse error.", e);
    }
}
