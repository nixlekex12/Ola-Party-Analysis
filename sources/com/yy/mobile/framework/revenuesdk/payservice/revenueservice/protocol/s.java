package com.yy.mobile.framework.revenuesdk.payservice.revenueservice.protocol;

import com.huawei.hms.framework.common.hianalytics.CrashHianalyticsData;
import java.util.HashMap;
import java.util.Map;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes10.dex */
public class s {
    public String a;
    public long b;
    public int c;
    public String d;
    public long e;
    public Map<Integer, com.yy.mobile.framework.revenuesdk.payapi.bean.g.a> f;
    public Map<Integer, com.yy.mobile.framework.revenuesdk.payapi.bean.g.b> g;

    public s(String r1) {
        a(r1);
    }

    public void a(String r12) {
        JSONObject r1 = new JSONObject(r12);     // Catch: JSONException -> L26
        this.a = r1.optString("seq", "");     // Catch: JSONException -> L26
        this.b = r1.optLong("uid", 0);     // Catch: JSONException -> L26
        this.c = r1.optInt("result", 0);     // Catch: JSONException -> L26
        this.d = r1.optString(CrashHianalyticsData.MESSAGE, "");     // Catch: JSONException -> L26
        this.e = r1.optLong("minAmountLimit", 0);     // Catch: JSONException -> L26
        JSONArray r13 = r1.optJSONArray("accountList");     // Catch: JSONException -> L26
        this.f = new HashMap();     // Catch: JSONException -> L26
        if (r13 != null) goto L7;
    L15:
        JSONArray r14 = r1.optJSONArray("accountPeriodList");     // Catch: JSONException -> L26
        this.g = new HashMap();     // Catch: JSONException -> L26
        if (r14 != null) goto L18;
        return;
    L18:
        if (r14.length() <= 0) goto L38;
        int r2 = 0;
    L20:
        if (r2 >= r14.length()) goto L39;
        JSONObject r6 = r14.optJSONObject(r2);     // Catch: JSONException -> L26
        if (r6 == null) goto L25;
        com.yy.mobile.framework.revenuesdk.payapi.bean.g.b r7 = new com.yy.mobile.framework.revenuesdk.payapi.bean.g.b();     // Catch: JSONException -> L26
        r7.a = r6.optInt("currencyType", 0);     // Catch: JSONException -> L26
        r7.b = r6.optInt("amount", 0);     // Catch: JSONException -> L26
        r7.c = r6.optLong("startTime", 0);     // Catch: JSONException -> L26
        r7.d = r6.optLong("endTime", 0);     // Catch: JSONException -> L26
        this.g.put(Integer.valueOf(r7.a), r7);     // Catch: JSONException -> L26
    L25:
        r2 = r2 + 1;
        goto L20
    L39:
        return;
    L38:
        return;
    L7:
        if (r13.length() <= 0) goto L15;
        int r8 = 0;
    L10:
        if (r8 >= r13.length()) goto L15;
        JSONObject r9 = r13.optJSONObject(r8);     // Catch: JSONException -> L26
        if (r9 == null) goto L14;
        com.yy.mobile.framework.revenuesdk.payapi.bean.g.a r10 = new com.yy.mobile.framework.revenuesdk.payapi.bean.g.a();     // Catch: JSONException -> L26
        r10.a = r9.optInt("currencyType", 0);     // Catch: JSONException -> L26
        r10.b = r9.optLong("amount", 0);     // Catch: JSONException -> L26
        r10.c = r9.optLong("freezed", 0);     // Catch: JSONException -> L26
        r10.d = r9.optInt("accountFrozen", 0);     // Catch: JSONException -> L26
        this.f.put(Integer.valueOf(r10.a), r10);     // Catch: JSONException -> L26
    L14:
        r8 = r8 + 1;     // Catch: JSONException -> L26
    L26:
        e = move-exception;
        com.yy.mobile.framework.revenuesdk.baseapi.log.b.d("GetUserAccountResponse", "parserResponse error.", e);
    }
}
