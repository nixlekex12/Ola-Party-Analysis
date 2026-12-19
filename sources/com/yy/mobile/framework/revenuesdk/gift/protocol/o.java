package com.yy.mobile.framework.revenuesdk.gift.protocol;

import com.huawei.hms.framework.common.hianalytics.CrashHianalyticsData;
import java.util.ArrayList;
import org.json.JSONArray;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes10.dex */
public class o {
    private String a;
    private long b;
    private int c;
    private String d;
    private int e;
    private com.yy.mobile.framework.revenuesdk.gift.bean.k f;
    private int g;

    public o(String r1) {
        h(r1);
    }

    public int a() {
        return this.e;
    }

    public String b() {
        return this.d;
    }

    public int c() {
        return this.c;
    }

    public String d() {
        return this.a;
    }

    public long e() {
        return this.b;
    }

    public int f() {
        return this.g;
    }

    public com.yy.mobile.framework.revenuesdk.gift.bean.k g() {
        return this.f;
    }

    public void h(String r8) {
        JSONObject r1 = new JSONObject(r8);     // Catch: Exception -> L16
        this.a = r1.optString("seq", "");     // Catch: Exception -> L16
        this.b = r1.optLong("uid", 0);     // Catch: Exception -> L16
        this.c = r1.optInt("result", 0);     // Catch: Exception -> L16
        this.d = r1.optString(CrashHianalyticsData.MESSAGE, "");     // Catch: Exception -> L16
        this.e = r1.optInt("appId", 0);     // Catch: Exception -> L16
        this.g = r1.optInt("usedChannel", 0);     // Catch: Exception -> L16
        this.f = new com.yy.mobile.framework.revenuesdk.gift.bean.k();     // Catch: Exception -> L16
        JSONArray r9 = r1.optJSONArray("propsList");     // Catch: Exception -> L16
        ArrayList r2 = new ArrayList();     // Catch: Exception -> L16
        if (r9 != null) goto L6;
    L14:
        com.yy.mobile.framework.revenuesdk.gift.bean.k r10 = this.f;     // Catch: Exception -> L16
        r10.a = this.e;     // Catch: Exception -> L16
        r10.b = r2;     // Catch: Exception -> L16
        return;
    L6:
        if (r9.length() <= 0) goto L14;
        int r3 = 0;
    L9:
        if (r3 >= r9.length()) goto L14;
        JSONObject r4 = r9.optJSONObject(r3);     // Catch: Exception -> L16
        if (r4 == null) goto L13;
        com.yy.mobile.framework.revenuesdk.gift.bean.k.a r5 = new com.yy.mobile.framework.revenuesdk.gift.bean.k.a();     // Catch: Exception -> L16
        r5.a = r4.optInt("propsId", 0);     // Catch: Exception -> L16
        r5.b = r4.optInt("count", 0);     // Catch: Exception -> L16
        r5.c = r4.optInt("expireCount", 0);     // Catch: Exception -> L16
        r2.add(r5);     // Catch: Exception -> L16
    L13:
        r3 = r3 + 1;     // Catch: Exception -> L16
    L16:
        e = move-exception;
        com.yy.mobile.framework.revenuesdk.baseapi.log.b.d("", "parserResponse error.", e);
    }
}
