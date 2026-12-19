package com.yy.mobile.framework.revenuesdk.payservice.revenueservice.protocol;

import com.huawei.hms.framework.common.hianalytics.CrashHianalyticsData;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes10.dex */
public class o {
    public int a;
    public long b;
    public String c;
    public int d;
    public String e;
    public int f;
    public String g;
    public String h;
    public boolean i;
    public String j;
    public int k;

    public o(String r2) {
        this.a = 2026;
        a(r2);
    }

    public void a(String r6) {
        if (r6 != null) goto L5;
    L17:
        com.yy.mobile.framework.revenuesdk.baseapi.log.b.e("GetHasChargeInActivityResponse", "parserResponse error, jsonMsg is empty.", new Object[0]);
        return;
    L5:
        if ("".equals(r6.trim()) == true) goto L17;
        JSONObject r2 = new JSONObject(r6);     // Catch: Throwable -> L12 JSONException -> L14
        int r7 = r2.optInt("cmd");     // Catch: Throwable -> L12 JSONException -> L14
        if (this.a != r7) goto L11;
        this.b = r2.optLong("uid");     // Catch: Throwable -> L12 JSONException -> L14
        this.c = r2.optString("seq");     // Catch: Throwable -> L12 JSONException -> L14
        this.d = r2.optInt("result");     // Catch: Throwable -> L12 JSONException -> L14
        this.e = r2.optString(CrashHianalyticsData.MESSAGE);     // Catch: Throwable -> L12 JSONException -> L14
        this.f = r2.optInt("activityId");     // Catch: Throwable -> L12 JSONException -> L14
        this.g = r2.optString("startTime");     // Catch: Throwable -> L12 JSONException -> L14
        this.h = r2.optString("endTime");     // Catch: Throwable -> L12 JSONException -> L14
        this.i = r2.optBoolean("hasCharge");     // Catch: Throwable -> L12 JSONException -> L14
        this.j = r2.optString("tip");     // Catch: Throwable -> L12 JSONException -> L14
        this.k = r2.optInt("chargeCount");     // Catch: Throwable -> L12 JSONException -> L14
        return;
    L11:
        throw new Exception(this.a + " != " + r7);     // Catch: Throwable -> L12 JSONException -> L14
    L12:
        e = move-exception;
        com.yy.mobile.framework.revenuesdk.baseapi.log.b.d("GetHasChargeInActivityResponse", "parserResponse error.", e);
    }
}
