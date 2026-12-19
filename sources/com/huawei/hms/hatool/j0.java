package com.huawei.hms.hatool;

import android.content.Context;
import android.text.TextUtils;
import okio.Segment;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes4.dex */
public class j0 implements n0 {
    public Context a;
    public String b;
    public JSONObject c;
    public String d;
    public String e;
    public String f;
    public String g;
    public Boolean h;

    public j0(String r2, JSONObject r3, String r4, String r5, long r6) {
        this.a = b.i();
        this.b = r2;
        this.c = r3;
        this.d = r4;
        this.e = r5;
        this.f = String.valueOf(r6);
        if (a.i(r4, "oper") == false) goto L6;
        f0 r7 = e0.a().a(r4, r6);
        this.g = r7.a();
        this.h = Boolean.valueOf(r7.b());
        return;
    }

    @Override // java.lang.Runnable
    public void run() {
        y.c("hmsSdk", "Begin to run EventRecordTask...");
        int r1 = b.h();
        int r2 = c.k(this.d, this.e);
        if (q0.a(this.a, "stat_v2_1", r1 * 1048576) == false) goto L6;
        y.c("hmsSdk", "stat sp file reach max limited size, discard new event");
        h0.a().a("", "alltype");
        return;
    L6:
        q r3 = new q();
        r3.b(this.b);
        r3.a(this.c.toString());
        r3.d(this.e);
        r3.c(this.f);
        r3.f(this.g);
        Boolean r5 = this.h;
        if (r5 != null) goto L9;
        String r6 = null;
    L10:
        r3.e(r6);
        JSONObject r4 = r3.d();     // Catch: JSONException -> L23
        String r7 = u0.a(this.d, this.e);
        String r8 = g0.a(this.a, "stat_v2_1", r7, "");
    L18:
        y.d("hmsSdk", "Cached data corrupted: stat_v2_1");
        JSONArray r9 = new JSONArray();
    L19:
        r9.put(r4);
        g0.b(this.a, "stat_v2_1", r7, r9.toString());
        if (r9.toString().length() <= (r2 * Segment.SHARE_MINIMUM)) goto L30;
        h0.a().a(this.d, this.e);
        return;
    L30:
        return;
    L14:
        if (TextUtils.isEmpty(r8) == true) goto L16;
        r9 = new JSONArray(r8);     // Catch: JSONException -> L18
    L27:
        goto L19
    L16:
        r9 = new JSONArray();     // Catch: JSONException -> L18
    L23:
        y.e("hmsSdk", "eventRecord toJson error! The record failed.");
        return;
    L9:
        r6 = String.valueOf(r5);
        goto L10
    }
}
