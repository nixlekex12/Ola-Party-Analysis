package com.apm.insight.entity;

import android.os.Environment;
import com.apm.insight.i;
import com.apm.insight.l.l;
import java.io.IOException;
import java.util.Iterator;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes.dex */
public class d {
    private static String a;
    private static JSONObject b;

    static {
    }

    private static void a() {
        if (a != null) goto L6;
        a = Environment.getExternalStorageDirectory().getAbsolutePath() + "/Android/data/" + i.g().getPackageName() + "/AutomationTestInfo.json";
    L6:
        if (b != null) goto L15;
        b = new JSONObject(com.apm.insight.l.i.c(a));     // Catch: IOException -> L9 JSONException -> L10
    L16:
        return;
    L9:
        JSONObject r0 = new JSONObject();
    L11:
        b = r0;
        return;
    L10:
        r0 = new JSONObject();
        goto L11
    }

    public static void a(JSONObject r0) {
        if (r0 != null) goto L7;
        return;
    L7:
        c(r0);     // Catch: Throwable -> L6
        return;
    }

    public static void b(JSONObject r0) {
        if (r0 != null) goto L7;
        return;
    L7:
        d(r0);     // Catch: Throwable -> L6
        return;
    }

    private static void c(JSONObject r3) {
        a();
        JSONObject r0 = b;
        if (r0 != null) goto L5;
        return;
    L5:
        Iterator<String> r1 = r0.keys();
    L7:
        if (r1.hasNext() == false) goto L16;
        String r2 = r1.next();
        if ("slardar_filter".equals(r2) == true) goto L7;
        Object r4 = b.opt(r2);
        if (r4 == null) goto L7;
        r3.put(r2, r4);     // Catch: JSONException -> L15
        goto L7
    }

    private static void d(JSONObject r3) {
        a();
        JSONObject r0 = b;
        if (r0 != null) goto L5;
        return;
    L5:
        JSONObject r1 = r0.optJSONObject("slardar_filter");
        if (l.a(r1) == false) goto L8;
        return;
    L8:
        JSONObject r2 = r3.optJSONObject("filters");
        if (r2 != null) goto L12;
        r2 = new JSONObject();
        r3.put("filters", r2);     // Catch: JSONException -> L14
    L12:
        a.b(r2, r1);
    }
}
