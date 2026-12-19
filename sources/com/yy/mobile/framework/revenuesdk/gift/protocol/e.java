package com.yy.mobile.framework.revenuesdk.gift.protocol;

import com.huawei.hms.framework.common.hianalytics.CrashHianalyticsData;
import com.huawei.hms.push.constant.RemoteMessageConst;
import java.util.ArrayList;
import java.util.List;
import org.json.JSONArray;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes10.dex */
public class e {
    private String a;
    private int b;
    private String c;
    private int d;
    private boolean e;
    private boolean f;
    private int g;
    private List<com.yy.mobile.framework.revenuesdk.gift.bean.c> h;
    private String i;
    private String j;
    private String k;

    public e(String r1) {
        k(r1);
    }

    public String a() {
        return this.i;
    }

    public String b() {
        return this.k;
    }

    public String c() {
        return this.j;
    }

    public boolean d() {
        return this.e;
    }

    public List<com.yy.mobile.framework.revenuesdk.gift.bean.c> e() {
        return this.h;
    }

    public boolean f() {
        return this.f;
    }

    public String g() {
        return this.c;
    }

    public int h() {
        return this.g;
    }

    public int i() {
        return this.b;
    }

    public String j() {
        return this.a;
    }

    public void k(String r8) {
        JSONObject r1 = new JSONObject(r8);     // Catch: Exception -> L16
        this.a = r1.optString("seq", "");     // Catch: Exception -> L16
        this.d = r1.optInt("cmd", 0);     // Catch: Exception -> L16
        this.b = r1.optInt("result", 0);     // Catch: Exception -> L16
        this.c = r1.optString(CrashHianalyticsData.MESSAGE, "");     // Catch: Exception -> L16
        this.e = r1.optBoolean("firstCharge");     // Catch: Exception -> L16
        this.f = r1.optBoolean("hasBuy");     // Catch: Exception -> L16
        this.g = r1.optInt("purchasedNum");     // Catch: Exception -> L16
        this.h = new ArrayList();     // Catch: Exception -> L16
        JSONArray r9 = r1.optJSONArray("giftBags");     // Catch: Exception -> L16
        if (r9 != null) goto L6;
    L14:
        this.i = r1.optString("beginTime", "");     // Catch: Exception -> L16
        this.j = r1.optString("endTime", "");     // Catch: Exception -> L16
        this.k = r1.optString("currentActivityConf", "");     // Catch: Exception -> L16
        return;
    L6:
        if (r9.length() <= 0) goto L14;
        int r3 = 0;
    L9:
        if (r3 >= r9.length()) goto L14;
        JSONObject r4 = r9.optJSONObject(r3);     // Catch: Exception -> L16
        if (r4 == null) goto L13;
        com.yy.mobile.framework.revenuesdk.gift.bean.c r5 = new com.yy.mobile.framework.revenuesdk.gift.bean.c();     // Catch: Exception -> L16
        r5.a = r4.optString("name");     // Catch: Exception -> L16
        r5.b = r4.optString("tips");     // Catch: Exception -> L16
        r5.c = r4.optString(RemoteMessageConst.Notification.URL);     // Catch: Exception -> L16
        r5.d = r4.optInt("weight", 0);     // Catch: Exception -> L16
        r5.e = r4.optInt("propCnt", 0);     // Catch: Exception -> L16
        r5.f = r4.optString("currencyAmount");     // Catch: Exception -> L16
        this.h.add(r5);     // Catch: Exception -> L16
    L13:
        r3 = r3 + 1;     // Catch: Exception -> L16
    L16:
        e = move-exception;
        com.yy.mobile.framework.revenuesdk.baseapi.log.b.d("GetGiftBagResponse", "parserResponse error.", e);
    }
}
