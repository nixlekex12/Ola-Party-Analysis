package com.yy.mobile.framework.revenuesdk.baseapi.protocolbase;

import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes10.dex */
public class b extends e {
    private String b;
    private int c;
    private int d;
    private int e;
    private String f;
    private String g;
    private String h;

    public b(int r2, int r3, int r4, String r5, String r6, String r7) {
        this.c = r2;
        this.d = r3;
        this.e = r4;
        this.f = r5;
        this.g = r6;
        this.h = r7;
        com.yy.mobile.framework.revenuesdk.baseapi.log.b.c("PSCIMessageRequest", "request info: cmd = %d, appId = %d, version = %d, traceid = %s,jsonMsg = %s", new Object[]{Integer.valueOf(r2), Integer.valueOf(r3), Integer.valueOf(r4), r6, r7});
        j();
    }

    private void j() {
        JSONObject r0 = new JSONObject();
        r0.put("cmd", this.c);     // Catch: JSONException -> L5
        r0.put("appId", this.d);     // Catch: JSONException -> L5
        r0.put("version", this.e);     // Catch: JSONException -> L5
        r0.put("ticket", this.f);     // Catch: JSONException -> L5
        r0.put("traceid", this.g);     // Catch: JSONException -> L5
        r0.put("jsonMsg", this.h);     // Catch: JSONException -> L5
        this.b = r0.toString();     // Catch: JSONException -> L5
        return;
    L5:
        e = move-exception;
        com.yy.mobile.framework.revenuesdk.baseapi.log.b.d("PSCIMessageRequest", "packageRequestJson error", e);
    }

    @Override // com.yy.mobile.framework.revenuesdk.baseapi.protocolbase.e
    public int g() {
        return this.b.getBytes().length;
    }

    @Override // com.yy.mobile.framework.revenuesdk.baseapi.protocolbase.e
    public void i() {
        f(this.b);
    }

    public String toString() {
        return "PSCIMessageRequest{cmd=" + this.c + ", appId=" + this.d + ", version=" + this.e + ", ticket=" + this.f + ", traceid=" + this.g + ", jsonMsg='" + this.h + "'}";
    }
}
