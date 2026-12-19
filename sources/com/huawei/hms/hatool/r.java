package com.huawei.hms.hatool;

import android.text.TextUtils;
import java.io.UnsupportedEncodingException;
import java.util.Iterator;
import java.util.List;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes4.dex */
public class r implements s {
    public List<q> a;
    public o b;
    public p c;
    public s d;
    public String e;
    public String f;

    public r(String r2) {
        this.e = "";
        this.f = r2;
    }

    @Override // com.huawei.hms.hatool.s
    public JSONObject a() {
        List<q> r1 = this.a;
        if (r1 != null) goto L5;
    L36:
        String r0 = "Not have actionEvent to send";
    L33:
        y.e("hmsSdk", r0);
        return null;
    L5:
        if (r1.size() == 0) goto L36;
        if (this.b != null) goto L10;
    L35:
        r0 = "model in wrong format";
        goto L33
    L10:
        if (this.c == null) goto L35;
        if (this.d == null) goto L35;
        JSONObject r2 = new JSONObject();
        r2.put("header", this.b.a());
        JSONObject r4 = new JSONObject();
        JSONObject r5 = this.d.a();
        r5.put("properties", this.c.a());
        r5.put("events_global_properties", new JSONObject(this.e));     // Catch: JSONException -> L17
    L18:
        r4.put("events_common", r5);
        JSONArray r3 = new JSONArray();
        Iterator<q> r6 = this.a.iterator();
    L20:
        if (r6.hasNext() == false) goto L25;
        JSONObject r7 = r6.next().a();
        if (r7 != null) goto L23;
        y.e("hmsSdk", "custom event is empty,delete this event");
        goto L20
    L23:
        r3.put(r7);
        goto L20
    L25:
        r4.put("events", r3);
        String r8 = d.a(t0.a(r4.toString().getBytes("UTF-8")), this.f);     // Catch: UnsupportedEncodingException -> L32
        if (TextUtils.isEmpty(r8) == false) goto L30;
        y.e("hmsSdk", "eventInfo encrypt failed,report over!");     // Catch: UnsupportedEncodingException -> L32
        return null;
    L30:
        r2.put("event", r8);     // Catch: UnsupportedEncodingException -> L32
        return r2;
    L32:
        r0 = "getBitZip(): Unsupported coding : utf-8";
    L17:
        r5.put("events_global_properties", this.e);
        goto L18
    }

    public void a(e1 r1) {
        this.d = r1;
    }

    public void a(o r1) {
        this.b = r1;
    }

    public void a(p r1) {
        this.c = r1;
    }

    public void a(String r1) {
        if (r1 == null) goto L5;
        this.e = r1;
        return;
    }

    public void a(List<q> r1) {
        this.a = r1;
    }
}
