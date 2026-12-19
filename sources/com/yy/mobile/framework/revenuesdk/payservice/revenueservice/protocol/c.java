package com.yy.mobile.framework.revenuesdk.payservice.revenueservice.protocol;

import com.huawei.hms.support.hianalytics.HiAnalyticsConstant;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes10.dex */
public class c {
    public int a;
    public int b;
    public long c;
    public String d;

    public c(String r1) {
        a(r1);
    }

    public void a(String r6) {
        if (r6 != null) goto L5;
    L14:
        com.yy.mobile.framework.revenuesdk.baseapi.log.b.e("ErrorResponse", "parserResponse error, jsonMsg is empty.", new Object[0]);
        return;
    L5:
        if ("".equals(r6.trim()) == true) goto L14;
        JSONObject r2 = new JSONObject(r6);     // Catch: Throwable -> L9 JSONException -> L11
        this.a = r2.optInt("cmd");     // Catch: Throwable -> L9 JSONException -> L11
        this.b = r2.optInt(HiAnalyticsConstant.HaKey.BI_KEY_APPID);     // Catch: Throwable -> L9 JSONException -> L11
        this.c = r2.optLong("uid");     // Catch: Throwable -> L9 JSONException -> L11
        this.d = r2.optString("seq");     // Catch: Throwable -> L9 JSONException -> L11
        return;
    L9:
        e = move-exception;
        com.yy.mobile.framework.revenuesdk.baseapi.log.b.d("ErrorResponse", "parserResponse error.", e);
    }
}
