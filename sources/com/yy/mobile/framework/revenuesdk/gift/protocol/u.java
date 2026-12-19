package com.yy.mobile.framework.revenuesdk.gift.protocol;

import com.huawei.hms.framework.common.hianalytics.CrashHianalyticsData;
import java.util.ArrayList;
import java.util.List;
import org.json.JSONArray;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes10.dex */
public class u {
    private String a;
    private long b;
    private int c;
    private String d;
    private long e;
    private List<com.yy.mobile.framework.revenuesdk.gift.bean.a> f;
    private List<com.yy.mobile.framework.revenuesdk.gift.bean.k> g;
    private List<com.yy.mobile.framework.revenuesdk.gift.bean.b> h;

    public u(String r1) {
        h(r1);
    }

    public List<com.yy.mobile.framework.revenuesdk.gift.bean.a> a() {
        return this.f;
    }

    public List<com.yy.mobile.framework.revenuesdk.gift.bean.b> b() {
        return this.h;
    }

    public String c() {
        return this.d;
    }

    public long d() {
        return this.e;
    }

    public int e() {
        return this.c;
    }

    public String f() {
        return this.a;
    }

    public List<com.yy.mobile.framework.revenuesdk.gift.bean.k> g() {
        return this.g;
    }

    public void h(String r24) {
        JSONObject r3 = new JSONObject(r24);     // Catch: Exception -> L50
        this.a = r3.optString("seq", "");     // Catch: Exception -> L50
        this.b = r3.optLong("uid", 0);     // Catch: Exception -> L50
        this.c = r3.optInt("result", 0);     // Catch: Exception -> L50
        this.d = r3.optString(CrashHianalyticsData.MESSAGE, "");     // Catch: Exception -> L50
        this.e = r3.optLong("minAmountLimit", 0);     // Catch: Exception -> L50
        this.f = new ArrayList();     // Catch: Exception -> L50
        JSONArray r4 = r3.optJSONArray("accountList");     // Catch: Exception -> L50
        if (r4 != null) goto L7;
    L15:
        this.g = new ArrayList();     // Catch: Exception -> L50
        JSONArray r2 = r3.optJSONArray("userPropsList");     // Catch: Exception -> L50
        if (r2 != null) goto L18;
    L37:
        this.h = new ArrayList();     // Catch: Exception -> L50
        JSONArray r0 = r3.optJSONArray("accountPeriodList");     // Catch: Exception -> L50
        if (r0 != null) goto L40;
        return;
    L40:
        if (r0.length() <= 0) goto L68;
        int r5 = 0;
    L42:
        if (r5 >= r0.length()) goto L69;
        JSONObject r6 = r0.optJSONObject(r5);     // Catch: Exception -> L50
        if (r6 == null) goto L49;
        this.h.add(new com.yy.mobile.framework.revenuesdk.gift.bean.b(r6.optInt("currencyType", 0), r6.optInt("amount", 0), r6.optLong("startTime", 0), r6.optLong("endTime", 0)));     // Catch: Exception -> L50
    L49:
        r5 = r5 + 1;
        goto L42
    L69:
        return;
    L68:
        return;
    L18:
        if (r2.length() <= 0) goto L37;
        int r7 = 0;
    L21:
        if (r7 >= r2.length()) goto L37;
        JSONObject r11 = r2.optJSONObject(r7);     // Catch: Exception -> L50
        if (r11 == null) goto L36;
        com.yy.mobile.framework.revenuesdk.gift.bean.k r12 = new com.yy.mobile.framework.revenuesdk.gift.bean.k();     // Catch: Exception -> L50
        r12.a = r11.optInt("appId", 0);     // Catch: Exception -> L50
        ArrayList r13 = new ArrayList();     // Catch: Exception -> L50
        JSONArray r14 = r11.optJSONArray("userPropsList");     // Catch: Exception -> L50
        if (r14 != null) goto L27;
    L35:
        r12.b = r13;     // Catch: Exception -> L50
        this.g.add(r12);     // Catch: Exception -> L50
        goto L36
    L27:
        if (r14.length() <= 0) goto L35;
        int r15 = 0;
    L30:
        if (r15 >= r14.length()) goto L35;
        JSONObject r16 = r14.optJSONObject(r15);     // Catch: Exception -> L50
        if (r16 == null) goto L34;
        com.yy.mobile.framework.revenuesdk.gift.bean.k.a r8 = new com.yy.mobile.framework.revenuesdk.gift.bean.k.a();     // Catch: Exception -> L50
        r8.a = r16.optInt("propsId", 0);     // Catch: Exception -> L50
        r8.b = r16.optInt("count", 0);     // Catch: Exception -> L50
        r8.c = r16.optInt("expireCount", 0);     // Catch: Exception -> L50
        r8.d = r16.optString("expireDate");     // Catch: Exception -> L50
        r13.add(r8);     // Catch: Exception -> L50
    L34:
        r15 = r15 + 1;     // Catch: Exception -> L50
    L36:
        r7 = r7 + 1;     // Catch: Exception -> L50
        goto L21
    L7:
        if (r4.length() <= 0) goto L15;
        int r17 = 0;
    L10:
        if (r17 >= r4.length()) goto L15;
        JSONObject r18 = r4.optJSONObject(r17);     // Catch: Exception -> L50
        if (r18 == null) goto L14;
        com.yy.mobile.framework.revenuesdk.gift.bean.a r19 = new com.yy.mobile.framework.revenuesdk.gift.bean.a();     // Catch: Exception -> L50
        r19.a = r18.optInt("currencyType", 0);     // Catch: Exception -> L50
        r19.b = r18.optLong("amount", 0);     // Catch: Exception -> L50
        r19.c = r18.optLong("freezed", 0);     // Catch: Exception -> L50
        r19.d = r18.optInt("accountFrozen", 0);     // Catch: Exception -> L50
        r19.e = r18.optInt("expireAmount", 0);     // Catch: Exception -> L50
        r19.f = r18.optString("expireDate", "");     // Catch: Exception -> L50
        this.f.add(r19);     // Catch: Exception -> L50
    L14:
        r17 = r17 + 1;     // Catch: Exception -> L50
    L50:
        e = move-exception;
        com.yy.mobile.framework.revenuesdk.baseapi.log.b.d("ToInfoResponse", "parserResponse error.", e);
    }
}
