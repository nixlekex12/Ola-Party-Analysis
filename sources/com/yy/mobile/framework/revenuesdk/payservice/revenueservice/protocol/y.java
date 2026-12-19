package com.yy.mobile.framework.revenuesdk.payservice.revenueservice.protocol;

import com.huawei.hms.framework.common.hianalytics.CrashHianalyticsData;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes10.dex */
public class y {
    public int a;
    public long b;
    public String c;
    public int d;
    public String e;
    public String f;
    public String g;
    public String h;

    public y(String r2) {
        this.a = 2045;
        a(r2);
    }

    public void a(String r6) {
        if (r6 != null) goto L5;
    L17:
        com.yy.mobile.framework.revenuesdk.baseapi.log.b.e("ReportPurchaseResponse", "parserResponse error, jsonMsg is empty.", new Object[0]);
        return;
    L5:
        if ("".equals(r6.trim()) == true) goto L17;
        JSONObject r2 = new JSONObject(r6);     // Catch: Exception -> L12 Throwable -> L14
        int r7 = r2.optInt("cmd");     // Catch: Exception -> L12 Throwable -> L14
        if (this.a != r7) goto L11;
        this.b = r2.optLong("uid");     // Catch: Exception -> L12 Throwable -> L14
        this.c = r2.optString("seq");     // Catch: Exception -> L12 Throwable -> L14
        this.d = r2.optInt("result");     // Catch: Exception -> L12 Throwable -> L14
        this.e = r2.optString(CrashHianalyticsData.MESSAGE);     // Catch: Exception -> L12 Throwable -> L14
        this.f = r2.optString("purchaseData");     // Catch: Exception -> L12 Throwable -> L14
        this.g = r2.optString("purchaseSign");     // Catch: Exception -> L12 Throwable -> L14
        this.h = r2.optString("orderId");     // Catch: Exception -> L12 Throwable -> L14
        return;
    L11:
        throw new Exception(this.a + " != " + r7);     // Catch: Exception -> L12 Throwable -> L14
    L14:
        e = move-exception;
        com.yy.mobile.framework.revenuesdk.baseapi.log.b.d("ReportPurchaseResponse", "parserResponse error.", e);
    }
}
