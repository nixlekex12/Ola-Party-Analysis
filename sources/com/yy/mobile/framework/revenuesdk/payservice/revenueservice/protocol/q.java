package com.yy.mobile.framework.revenuesdk.payservice.revenueservice.protocol;

import com.huawei.hms.framework.common.hianalytics.CrashHianalyticsData;
import java.util.ArrayList;
import java.util.List;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes10.dex */
public class q {
    public int a;
    public long b;
    public String c;
    public int d;
    public int e;
    public String f;
    public List<com.yy.mobile.framework.revenuesdk.payapi.bean.k> g;
    public boolean h;

    public q(String r2) {
        this.a = 2046;
        this.g = new ArrayList();
        b(r2);
    }

    private List<com.yy.mobile.framework.revenuesdk.payapi.bean.k> a(JSONArray r8) {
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
        com.yy.mobile.framework.revenuesdk.payapi.bean.k r4 = new com.yy.mobile.framework.revenuesdk.payapi.bean.k();
        r4.a = r3.optInt("id");
        r4.b = r3.optLong("uid");
        r4.c = r3.optLong("currencyType");
        r4.d = r3.optLong("amountChange");
        r4.e = r3.optLong("amountRemain");
        r4.f = r3.optLong("freezedChange");
        r4.g = r3.optLong("freezedRemain");
        r4.h = r3.optInt("optType");
        r4.i = r3.optLong("optTime");
        r4.k = r3.optString("optName");
        r4.j = r3.optString("description");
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
        com.yy.mobile.framework.revenuesdk.baseapi.log.b.e("GetUserAccountHistoryResponse", "parserResponse error, jsonMsg is empty.", new Object[0]);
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
        this.g.addAll(a(r2.optJSONArray("userAccountHistoryInfos")));     // Catch: Throwable -> L12 JSONException -> L14
        this.h = r2.optBoolean("hasMore");     // Catch: Throwable -> L12 JSONException -> L14
        return;
    L11:
        throw new Exception(this.a + " != " + r7);     // Catch: Throwable -> L12 JSONException -> L14
    L12:
        e = move-exception;
        com.yy.mobile.framework.revenuesdk.baseapi.log.b.d("GetUserAccountHistoryResponse", "parserResponse error.", e);
    }
}
