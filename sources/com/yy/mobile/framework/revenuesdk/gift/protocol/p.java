package com.yy.mobile.framework.revenuesdk.gift.protocol;

import com.huawei.hms.framework.common.hianalytics.CrashHianalyticsData;
import com.huawei.hms.push.constant.RemoteMessageConst;
import java.util.ArrayList;
import java.util.List;
import org.json.JSONArray;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes10.dex */
public class p {
    private String a;
    private long b;
    private int c;
    private String d;
    private int e;
    private int f;
    private List<com.yy.mobile.framework.revenuesdk.gift.bean.i> g;

    public p(String r1) {
        h(r1);
    }

    public int a() {
        return this.e;
    }

    public String b() {
        return this.d;
    }

    public List<com.yy.mobile.framework.revenuesdk.gift.bean.i> c() {
        return this.g;
    }

    public int d() {
        return this.c;
    }

    public String e() {
        return this.a;
    }

    public long f() {
        return this.b;
    }

    public int g() {
        return this.f;
    }

    public void h(String r7) {
        JSONObject r1 = new JSONObject(r7);     // Catch: Exception -> L14
        this.a = r1.optString("seq", "");     // Catch: Exception -> L14
        this.b = r1.optLong("uid", 0);     // Catch: Exception -> L14
        this.c = r1.optInt("result", 0);     // Catch: Exception -> L14
        this.d = r1.optString(CrashHianalyticsData.MESSAGE, "");     // Catch: Exception -> L14
        this.e = r1.optInt("appId", 0);     // Catch: Exception -> L14
        this.f = r1.optInt("usedChannel", 0);     // Catch: Exception -> L14
        this.g = new ArrayList();     // Catch: Exception -> L14
        JSONArray r8 = r1.optJSONArray("recvPropsList");     // Catch: Exception -> L14
        if (r8 != null) goto L6;
        return;
    L6:
        if (r8.length() <= 0) goto L23;
        int r2 = 0;
    L9:
        if (r2 >= r8.length()) goto L24;
        JSONObject r3 = r8.optJSONObject(r2);     // Catch: Exception -> L14
        if (r3 == null) goto L13;
        com.yy.mobile.framework.revenuesdk.gift.bean.i r4 = new com.yy.mobile.framework.revenuesdk.gift.bean.i();     // Catch: Exception -> L14
        r4.a = r3.optInt("propsId", 0);     // Catch: Exception -> L14
        r4.b = r3.optInt("count", 0);     // Catch: Exception -> L14
        r4.c = r3.optString("propName", "");     // Catch: Exception -> L14
        r4.d = r3.optString("iconUrl", "");     // Catch: Exception -> L14
        r4.e = r3.optString(RemoteMessageConst.Notification.PRIORITY, "");     // Catch: Exception -> L14
        r4.f = r3.optString("tagBgImgUrl", "");     // Catch: Exception -> L14
        r4.g = r3.optString("tagName", "");     // Catch: Exception -> L14
        this.g.add(r4);     // Catch: Exception -> L14
    L13:
        r2 = r2 + 1;
        goto L9
    L24:
        return;
    L23:
        return;
    L14:
        e = move-exception;
        com.yy.mobile.framework.revenuesdk.baseapi.log.b.d("", "parserResponse error.", e);
    }
}
