package com.yy.mobile.framework.revenuesdk.gift.protocol;

import com.huawei.hms.framework.common.hianalytics.CrashHianalyticsData;
import java.util.ArrayList;
import java.util.List;
import org.json.JSONArray;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes10.dex */
public class t {
    private String a;
    private long b;
    private int c;
    private int d;
    private String e;
    private int f;
    private int g;
    private int h;
    private long i;
    private String j;
    private String k;
    private String l;
    private List<com.yy.mobile.framework.revenuesdk.gift.requestparam.p.a> m;

    public t(String r2) {
        this.m = new ArrayList();
        l(r2);
    }

    public int a() {
        return this.h;
    }

    public String b() {
        return this.l;
    }

    public int c() {
        return this.g;
    }

    public String d() {
        return this.k;
    }

    public String e() {
        return this.e;
    }

    public int f() {
        return this.f;
    }

    public int g() {
        return this.c;
    }

    public long h() {
        return this.i;
    }

    public String i() {
        return this.j;
    }

    public String j() {
        return this.a;
    }

    public long k() {
        return this.b;
    }

    public void l(String r10) {
        JSONObject r2 = new JSONObject(r10);     // Catch: Exception -> L14
        this.a = r2.optString("seq", "");     // Catch: Exception -> L14
        this.b = r2.optLong("uid", 0);     // Catch: Exception -> L14
        this.c = r2.optInt("result", -1);     // Catch: Exception -> L14
        this.d = r2.optInt("usedChannel", -1);     // Catch: Exception -> L14
        this.e = r2.optString(CrashHianalyticsData.MESSAGE, "");     // Catch: Exception -> L14
        int r5 = 0;
        this.f = r2.optInt("propsId", 0);     // Catch: Exception -> L14
        this.g = r2.optInt("count", 0);     // Catch: Exception -> L14
        this.h = r2.optInt("appId", 0);     // Catch: Exception -> L14
        if (r2.optJSONObject("senderUserInfo") == null) goto L7;
        this.i = r2.optLong("uid", 0);     // Catch: Exception -> L14
        this.j = r2.optString("nickName", "");     // Catch: Exception -> L14
    L7:
        JSONArray r11 = r2.optJSONArray("recverUserInfos");     // Catch: Exception -> L14
        if (r11 != null) goto L10;
    L12:
        this.k = r2.optString("expand", "");     // Catch: Exception -> L14
        this.l = r2.optString("confirmUrl", "");     // Catch: Exception -> L14
        return;
    L10:
        if (r5 >= r11.length()) goto L12;
        JSONObject r3 = r11.optJSONObject(r5);     // Catch: Exception -> L14
        com.yy.mobile.framework.revenuesdk.gift.requestparam.p.a r4 = new com.yy.mobile.framework.revenuesdk.gift.requestparam.p.a(r3.optLong("uid"));     // Catch: Exception -> L14
        r4.b = r3.optString("yyno", "");     // Catch: Exception -> L14
        r4.c = r3.optString("nickName", "");     // Catch: Exception -> L14
        this.m.add(r4);     // Catch: Exception -> L14
        r5 = r5 + 1;     // Catch: Exception -> L14
    L14:
        e = move-exception;
        com.yy.mobile.framework.revenuesdk.baseapi.log.b.d("SendGiftToMultiUserResponse", "parserResponse error.", e);
    }
}
