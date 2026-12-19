package com.yy.mobile.framework.revenuesdk.payservice.revenueservice.protocol;

import androidx.annotation.NonNull;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes10.dex */
public class p implements com.yy.mobile.framework.revenuesdk.payservice.revenueservice.request.b {
    public long a;
    public int b;
    public int c;
    public int d;
    public String e;
    public long f;
    public String g;

    public p(long r12, int r14, int r15, int r16, String r17, String r18, long r19) {
        this(r12, r14, r15, r16, r17, r18, r19, "");
    }

    public p(long r1, int r3, int r4, int r5, String r6, String r7, long r8, String r10) {
        this.a = r1;
        this.b = r3;
        this.c = r4;
        this.d = r5;
        this.e = r6;
        this.f = r8;
        this.g = r10;
    }

    @Override // com.yy.mobile.framework.revenuesdk.payservice.revenueservice.request.b
    @NonNull
    public String getProtocol() {
        JSONObject r0 = new JSONObject();
        r0.put("cmd", 1046);     // Catch: JSONException -> L5
        r0.put("uid", this.a);     // Catch: JSONException -> L5
        r0.put("appId", this.b);     // Catch: JSONException -> L5
        r0.put("usedChannel", this.c);     // Catch: JSONException -> L5
        r0.put("currencyType", this.d);     // Catch: JSONException -> L5
        r0.put("seq", this.e);     // Catch: JSONException -> L5
        r0.put("lastId", this.f);     // Catch: JSONException -> L5
        r0.put("expand", this.g);     // Catch: JSONException -> L5
        return r0.toString();
    L5:
        e = move-exception;
        com.yy.mobile.framework.revenuesdk.baseapi.log.b.d("GetUserAccountHistoryRequest", "constructPSCIMessageRequest", e);
        return "";
    }
}
