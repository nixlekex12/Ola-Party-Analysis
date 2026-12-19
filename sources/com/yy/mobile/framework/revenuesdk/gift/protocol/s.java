package com.yy.mobile.framework.revenuesdk.gift.protocol;

import com.huawei.hms.framework.common.hianalytics.CrashHianalyticsData;
import java.util.ArrayList;
import java.util.List;
import org.json.JSONArray;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes10.dex */
public class s {
    private String a;
    private int b;
    private String c;
    private int d;
    private List<com.yy.mobile.framework.revenuesdk.gift.bean.h> e;

    public s(String r1) {
        e(r1);
    }

    public String a() {
        return this.c;
    }

    public List<com.yy.mobile.framework.revenuesdk.gift.bean.h> b() {
        return this.e;
    }

    public int c() {
        return this.b;
    }

    public String d() {
        return this.a;
    }

    public void e(String r10) {
        JSONObject r1 = new JSONObject(r10);     // Catch: Exception -> L14
        this.a = r1.optString("seq", "");     // Catch: Exception -> L14
        this.b = r1.optInt("result", 0);     // Catch: Exception -> L14
        this.c = r1.optString(CrashHianalyticsData.MESSAGE, "");     // Catch: Exception -> L14
        this.d = r1.optInt("cmd", 0);     // Catch: Exception -> L14
        this.e = new ArrayList();     // Catch: Exception -> L14
        JSONArray r11 = r1.optJSONArray("ranks");     // Catch: Exception -> L14
        if (r11 != null) goto L6;
        return;
    L6:
        if (r11.length() <= 0) goto L23;
        int r0 = 0;
    L9:
        if (r0 >= r11.length()) goto L24;
        JSONObject r2 = r11.optJSONObject(r0);     // Catch: Exception -> L14
        if (r2 == null) goto L13;
        com.yy.mobile.framework.revenuesdk.gift.bean.h r3 = new com.yy.mobile.framework.revenuesdk.gift.bean.h();     // Catch: Exception -> L14
        r3.a = r2.optLong("uid", 0);     // Catch: Exception -> L14
        r3.b = r2.optLong("value", 0);     // Catch: Exception -> L14
        r3.c = r2.optInt("rank", 0);     // Catch: Exception -> L14
        this.e.add(r3);     // Catch: Exception -> L14
    L13:
        r0 = r0 + 1;
        goto L9
    L24:
        return;
    L23:
        return;
    L14:
        e = move-exception;
        com.yy.mobile.framework.revenuesdk.baseapi.log.b.d("RankEntranceResponse", "parserResponse error.", e);
    }
}
