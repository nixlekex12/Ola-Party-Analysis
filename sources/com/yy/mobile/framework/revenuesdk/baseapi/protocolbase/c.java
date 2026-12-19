package com.yy.mobile.framework.revenuesdk.baseapi.protocolbase;

import org.json.JSONObject;

/* JADX INFO: loaded from: classes10.dex */
public class c extends f {
    private String b;
    public int c;
    public int d;
    public int e;
    public int f;
    public String g;
    public final String h;

    public c(String r1, byte[] r2) {
        super(r2);
        this.h = r1;
    }

    @Override // com.yy.mobile.framework.revenuesdk.baseapi.protocolbase.f
    public void g() {
        this.b = e();     // Catch: Exception -> L4
        JSONObject r0 = new JSONObject(this.b);     // Catch: Exception -> L4
        this.c = r0.optInt("result");     // Catch: Exception -> L4
        this.d = r0.optInt("cmd");     // Catch: Exception -> L4
        this.e = r0.optInt("appId");     // Catch: Exception -> L4
        this.f = r0.optInt("version");     // Catch: Exception -> L4
        this.g = r0.optString("jsonMsg");     // Catch: Exception -> L4
        return;
    L4:
        e = move-exception;
        com.yy.mobile.framework.revenuesdk.baseapi.log.b.d("PSCIMessageResponse", "popPacketData error", e);
    }

    public String toString() {
        return "PSCIMessageResponse{result=" + this.c + ", cmd=" + this.d + ", appId=" + this.e + ", version=" + this.f + ", jsonMsg=" + this.g + '}';
    }
}
