package com.huawei.hms.hatool;

import android.text.TextUtils;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes4.dex */
public class q implements s {
    public String a;
    public String b;
    public String c;
    public String d;
    public String e;
    public String f;

    public q() {
    }

    @Override // com.huawei.hms.hatool.s
    public JSONObject a() {
        JSONObject r0 = new JSONObject();
        r0.put("type", this.a);
        r0.put("eventtime", this.d);
        r0.put("event", this.b);
        r0.put("event_session_name", this.e);
        r0.put("first_session_event", this.f);
        if (TextUtils.isEmpty(this.c) == false) goto L6;
        return null;
    L6:
        r0.put("properties", new JSONObject(this.c));
        return r0;
    }

    public void a(String r1) {
        this.c = r1;
    }

    public void a(JSONObject r3) {
        if (r3 != null) goto L4;
        return;
    L4:
        this.b = r3.optString("event");
        this.c = r3.optString("properties");
        String r0 = d0.f().a();
        this.c = d.a(this.c, r0);
        this.a = r3.optString("type");
        this.d = r3.optString("eventtime");
        this.e = r3.optString("event_session_name");
        this.f = r3.optString("first_session_event");
    }

    public String b() {
        return this.d;
    }

    public void b(String r1) {
        this.b = r1;
    }

    public String c() {
        return this.a;
    }

    public void c(String r1) {
        this.d = r1;
    }

    public JSONObject d() {
        JSONObject r0 = a();
        String r1 = d0.f().a();
        r0.put("properties", d.b(this.c, r1));
        return r0;
    }

    public void d(String r1) {
        this.a = r1;
    }

    public void e(String r1) {
        this.f = r1;
    }

    public void f(String r1) {
        this.e = r1;
    }
}
