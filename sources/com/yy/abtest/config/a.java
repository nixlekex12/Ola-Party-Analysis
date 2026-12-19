package com.yy.abtest.config;

import com.yy.abtest.utils.d;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes5.dex */
public class a {
    public final String a;
    public final String b;
    public final JSONObject c;

    public a(String r1, String r2) {
        this.a = r1;
        this.b = r2;
        this.c = new JSONObject();
    }

    public a(String r1, String r2, JSONObject r3) {
        this.a = r1;
        this.b = r2;
        this.c = r3;
    }

    public a(JSONObject r2) {
        this.a = r2.optString("key");
        this.b = r2.optString("value");
        this.c = r2.optJSONObject("groudValue");
    }

    public String toString() {
        JSONObject r0 = new JSONObject();
        r0.put("key", this.a);     // Catch: Exception -> L5
        r0.put("value", this.b);     // Catch: Exception -> L5
        r0.put("groudValue", this.c);     // Catch: Exception -> L5
    L8:
        return r0.toString();
    L5:
        e = move-exception;
        d.e("ExptConfig toString exception " + e.getMessage());
        goto L8
    }
}
