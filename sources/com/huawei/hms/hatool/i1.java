package com.huawei.hms.hatool;

import android.content.Context;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.Map;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes4.dex */
public final class i1 {
    public static i1 c;
    public Context a;
    public final Object b;

    public i1() {
        this.b = new Object();
    }

    public static i1 a() {
        if (c != null) goto L6;
        b();
    L6:
        return c;
    }

    public static synchronized void b() {
        monitor-enter(i1.class);
    L9:
        th = move-exception;
        throw th;
    L5:
        if (c != null) goto L7;
        c = new i1();     // Catch: Throwable -> L9
    L7:
        monitor-exit(i1.class);
    }

    public final JSONObject a(Map<String, String> r4) {
        JSONObject r0 = new JSONObject();
        if (r4 != null) goto L11;
    L10:
        return r0;
    L11:
        Iterator<Map.Entry<String, String>> r5 = r4.entrySet().iterator();     // Catch: JSONException -> L9
    L6:
        if (r5.hasNext() == false) goto L10;
        Map.Entry<String, String> r1 = r5.next();     // Catch: JSONException -> L9
        r0.put(r1.getKey(), r1.getValue());     // Catch: JSONException -> L9
    L9:
        y.b("hmsSdk", "Exception occured when transferring bundle to json");
        goto L10
    }

    public void a(Context r3) {
        Object r0 = this.b;
        monitor-enter(r0);
    L11:
        th = move-exception;
        throw th;
    L5:
        if (this.a == null) goto L8;
        monitor-exit(r0);     // Catch: Throwable -> L11
        return;
    L8:
        this.a = r3;     // Catch: Throwable -> L11
        h0.a().a(r3);     // Catch: Throwable -> L11
        monitor-exit(r0);     // Catch: Throwable -> L11
    }

    public void a(String r2, int r3) {
        h0.a().a(r2, r3);
    }

    public void a(String r2, int r3, String r4, LinkedHashMap<String, String> r5) {
        JSONObject r6 = a(r5);
        h0.a().a(r2, r3, r4, r6);
    }

    public void a(String r2, Context r3, String r4, String r5) {
        JSONObject r6 = new JSONObject();
        r6.put("_constants", r5);     // Catch: JSONException -> L6
        h0.a().a(r2, 0, r4, r6);
        return;
    L6:
        y.f("hmsSdk", "onEvent():JSON structure Exception!");
    }
}
