package com.yy.mobile.framework.revenuesdk.gift.protocol;

import com.huawei.hms.framework.common.hianalytics.CrashHianalyticsData;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes10.dex */
public class v {
    private String a;
    private long b;
    private int c;
    private String d;
    private int e;
    private int f;
    private int g;
    private long h;
    private String i;
    private long j;
    private String k;
    private long l;
    private String m;
    private String n;
    private String o;
    private int p;

    public v(String r1) {
        q(r1);
    }

    public int a() {
        return this.g;
    }

    public int b() {
        return this.p;
    }

    public String c() {
        return this.o;
    }

    public int d() {
        return this.f;
    }

    public String e() {
        return this.n;
    }

    public String f() {
        return this.d;
    }

    public int g() {
        return this.e;
    }

    public String h() {
        return this.m;
    }

    public long i() {
        return this.l;
    }

    public String j() {
        return this.k;
    }

    public long k() {
        return this.j;
    }

    public int l() {
        return this.c;
    }

    public long m() {
        return this.h;
    }

    public String n() {
        return this.i;
    }

    public String o() {
        return this.a;
    }

    public long p() {
        return this.b;
    }

    public void q(String r8) {
        JSONObject r1 = new JSONObject(r8);     // Catch: Exception -> L5
        this.a = r1.optString("seq", "");     // Catch: Exception -> L5
        this.b = r1.optLong("uid", 0);     // Catch: Exception -> L5
        this.c = r1.optInt("result", -1);     // Catch: Exception -> L5
        this.d = r1.optString(CrashHianalyticsData.MESSAGE, "");     // Catch: Exception -> L5
        this.e = r1.optInt("propsId", 0);     // Catch: Exception -> L5
        this.f = r1.optInt("count", 0);     // Catch: Exception -> L5
        this.g = r1.optInt("appId", 0);     // Catch: Exception -> L5
        this.h = r1.optLong("senderUid", 0);     // Catch: Exception -> L5
        this.i = r1.optString("sendernickname", "");     // Catch: Exception -> L5
        this.j = r1.optLong("recveruid", 0);     // Catch: Exception -> L5
        this.k = r1.optString("recvernickname", "");     // Catch: Exception -> L5
        this.l = r1.optLong("realRecveruid", 0);     // Catch: Exception -> L5
        this.m = r1.optString("realRecvernickname", "");     // Catch: Exception -> L5
        this.n = r1.optString("expand", "");     // Catch: Exception -> L5
        this.o = r1.optString("confirmUrl", "");     // Catch: Exception -> L5
        this.p = r1.optInt("buyCount", 0);     // Catch: Exception -> L5
        return;
    L5:
        e = move-exception;
        com.yy.mobile.framework.revenuesdk.baseapi.log.b.d("UseItemResponse", "parserResponse error.", e);
    }
}
