package com.yy.mobile.framework.revenuesdk.gift.protocol;

import com.huawei.hms.framework.common.hianalytics.CrashHianalyticsData;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes10.dex */
public class l {
    private String a;
    private long b;
    private int c;
    private String d;

    public l(String r1) {
        c(r1);
    }

    public String a() {
        return this.d;
    }

    public int b() {
        return this.c;
    }

    public void c(String r5) {
        JSONObject r1 = new JSONObject(r5);     // Catch: Exception -> L5
        this.a = r1.optString("seq", "");     // Catch: Exception -> L5
        this.b = r1.optLong("uid", 0);     // Catch: Exception -> L5
        this.c = r1.optInt("result", -1);     // Catch: Exception -> L5
        this.d = r1.optString(CrashHianalyticsData.MESSAGE, "");     // Catch: Exception -> L5
        com.yy.mobile.framework.revenuesdk.baseapi.log.b.f("GetPropsResponse", "parserResponse seq:" + this.a + ",uid:" + this.b);     // Catch: Exception -> L5
        return;
    L5:
        e = move-exception;
        com.yy.mobile.framework.revenuesdk.baseapi.log.b.d("GetPropsByAppIdResponse", "parserResponse error.", e);
    }
}
