package com.yy.mobile.framework.revenuesdk.payservice.revenueservice.protocol;

import com.huawei.hms.framework.common.hianalytics.CrashHianalyticsData;
import com.huawei.hms.support.hianalytics.HiAnalyticsConstant;
import java.util.ArrayList;
import java.util.List;
import org.json.JSONArray;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes10.dex */
public class u {
    public int a;
    public long b;
    public String c;
    public int d;
    public int e;
    public String f;
    public long g;
    public List<com.yy.mobile.framework.revenuesdk.payapi.bean.m> h;
    public boolean i;

    public u(String r2) {
        this.a = 2047;
        this.h = new ArrayList();
        b(r2);
    }

    private List<com.yy.mobile.framework.revenuesdk.payapi.bean.m> a(JSONArray r8) {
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
        com.yy.mobile.framework.revenuesdk.payapi.bean.m r4 = new com.yy.mobile.framework.revenuesdk.payapi.bean.m();
        r4.a = r3.optInt("id");
        r4.b = r3.optLong("uid");
        r4.c = r3.optInt(HiAnalyticsConstant.HaKey.BI_KEY_APPID);
        r4.d = r3.optLong("acquireTime");
        r4.e = r3.optLong("validStartTime");
        r4.f = r3.optLong("validEndTime");
        r4.g = r3.optLong("lockReleaseTime");
        r4.h = r3.optInt("status");
        r4.i = r3.optInt("couponId");
        r4.j = r3.optInt("couponType");
        r4.k = r3.optString("couponName");
        r4.l = r3.optDouble("couponLimitAmount");
        r4.m = r3.optDouble("couponAmount");
        r4.n = r3.optInt("couponUseWay");
        r4.o = r3.optString("couponUseWayInfo");
        r4.p = r3.optInt("srcType");
        r4.q = r3.optString("humanId");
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
        com.yy.mobile.framework.revenuesdk.baseapi.log.b.e("GetUserCouponStoreResponse", "parserResponse error, jsonMsg is empty.", new Object[0]);
        return;
    L5:
        if ("".equals(r6.trim()) == true) goto L17;
        JSONObject r2 = new JSONObject(r6);     // Catch: Exception -> L12 Throwable -> L14
        int r7 = r2.optInt("cmd");     // Catch: Exception -> L12 Throwable -> L14
        if (this.a != r7) goto L11;
        this.b = r2.optLong("uid");     // Catch: Exception -> L12 Throwable -> L14
        this.c = r2.optString("seq");     // Catch: Exception -> L12 Throwable -> L14
        this.d = r2.optInt("appId");     // Catch: Exception -> L12 Throwable -> L14
        this.e = r2.optInt("result");     // Catch: Exception -> L12 Throwable -> L14
        this.f = r2.optString(CrashHianalyticsData.MESSAGE);     // Catch: Exception -> L12 Throwable -> L14
        this.g = r2.optLong("serverCurrentTime");     // Catch: Exception -> L12 Throwable -> L14
        this.h.addAll(a(r2.optJSONArray("userCouponList")));     // Catch: Exception -> L12 Throwable -> L14
        this.i = r2.optBoolean("hasMore");     // Catch: Exception -> L12 Throwable -> L14
        return;
    L11:
        throw new Exception(this.a + " != " + r7);     // Catch: Exception -> L12 Throwable -> L14
    L14:
        e = move-exception;
        com.yy.mobile.framework.revenuesdk.baseapi.log.b.d("GetUserAccountHistoryResponse", "parserResponse error.", e);
    }
}
