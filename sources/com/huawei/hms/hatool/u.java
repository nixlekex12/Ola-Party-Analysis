package com.huawei.hms.hatool;

import android.text.TextUtils;
import java.io.UnsupportedEncodingException;
import java.util.Iterator;
import java.util.List;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes4.dex */
public class u {
    public String a;
    public String b;
    public String c;
    public List<q> d;
    public String e;

    public u(String r1, String r2, String r3, List<q> r4, String r5) {
        this.a = r1;
        this.b = r2;
        this.c = r3;
        this.d = r4;
        this.e = r5;
    }

    public final String a(String r4, String r5) {
        String r0 = c.f(r4, r5);
        if (TextUtils.isEmpty(r0) == false) goto L7;
        y.a("hmsSdk", "No report address,TAG : %s,TYPE: %s ", new Object[]{r4, r5});
        return "";
    L7:
        if ("oper".equals(r5) == false) goto L11;
        String r6 = "{url}/common/hmshioperqrt";
    L16:
        return r6.replace("{url}", r0);
    L11:
        if ("maint".equals(r5) == false) goto L14;
        r6 = "{url}/common/hmshimaintqrt";
        goto L16
    L14:
        if ("diffprivacy".equals(r5) == false) goto L17;
        r6 = "{url}/common/common2";
        goto L16
    L17:
        return "";
    }

    public void a() {
        String r4 = a(this.a, this.b);
        if (TextUtils.isEmpty(r4) == false) goto L10;
        if ("preins".equals(this.b) == true) goto L10;
        String r0 = "collectUrl is empty";
    L7:
        y.e("hmsSdk", r0);
        return;
    L10:
        if ("_hms_config_tag".equals(this.a) == false) goto L12;
    L14:
        r r1 = d();
        if (r1 == null) goto L20;
        byte[] r3 = a(r1);
        if (r3.length != 0) goto L19;
        r0 = "request body is empty";
        goto L7
    L19:
        n0 r2 = new i0(r3, r4, this.a, this.b, this.e, this.d);
        o0 r5 = o0.b();
    L21:
        r5.a(r2);
        return;
    L20:
        r2 = new l0(this.d, this.a, this.e, this.b);
        r5 = o0.c();
        goto L21
    L12:
        if ("_openness_config_tag".equals(this.a) == true) goto L14;
        b();
        goto L14
    }

    public final byte[] a(r r4) {
        JSONObject r5 = r4.a();     // Catch: UnsupportedEncodingException -> L9 JSONException -> L10
        if (r5 != null) goto L8;
        y.e("hmsSdk", "uploadEvents is null");     // Catch: UnsupportedEncodingException -> L9 JSONException -> L10
        return new byte[0];
    L8:
        return t0.a(r5.toString().getBytes("UTF-8"));
    L9:
        String r6 = "sendData(): getBytes - Unsupported coding format!!";
    L11:
        y.e("hmsSdk", r6);
        return new byte[0];
    L10:
        r6 = "uploadEvents to json error";
        goto L11
    }

    public final void b() {
        if (q0.a(b.i(), "backup_event", 5242880) == false) goto L6;
        y.d("hmsSdk", "backup file reach max limited size, discard new event ");
        return;
    L6:
        JSONArray r0 = c();
        String r3 = u0.a(this.a, this.b, this.e);
        y.c("hmsSdk", "Update data cached into backup,spKey: " + r3);
        g0.b(b.i(), "backup_event", r3, r0.toString());
    }

    public final JSONArray c() {
        JSONArray r0 = new JSONArray();
        Iterator<q> r1 = this.d.iterator();
    L4:
        if (r1.hasNext() == false) goto L9;
        r0.put(r1.next().d());
    L8:
        y.c("hmsSdk", "handleEvents: json error,Abandon this data");
        goto L4
    L9:
        return r0;
    }

    public final r d() {
        return d1.a(this.d, this.a, this.b, this.e, this.c);
    }
}
