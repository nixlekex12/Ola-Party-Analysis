package com.huawei.hms.hatool;

import org.json.JSONObject;

/* JADX INFO: loaded from: classes4.dex */
public class e1 extends n {
    public String b;
    public String c;
    public String d;
    public String e;
    public String f;
    public String g;

    public e1() {
        this.b = "";
        this.c = "";
        this.d = "";
        this.e = "";
        this.f = "";
    }

    @Override // com.huawei.hms.hatool.s
    public JSONObject a() {
        JSONObject r0 = new JSONObject();
        r0.put("androidid", this.a);
        r0.put("oaid", this.g);
        r0.put("uuid", this.f);
        r0.put("upid", this.e);
        r0.put("imei", this.b);
        r0.put("sn", this.c);
        r0.put("udid", this.d);
        return r0;
    }

    public void b(String r1) {
        this.b = r1;
    }

    public void c(String r1) {
        this.g = r1;
    }

    public void d(String r1) {
        this.c = r1;
    }

    public void e(String r1) {
        this.d = r1;
    }

    public void f(String r1) {
        this.e = r1;
    }

    public void g(String r1) {
        this.f = r1;
    }
}
