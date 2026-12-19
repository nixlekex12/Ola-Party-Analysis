package com.ycloud.gpuimagefilter.utils;

import java.util.ArrayList;
import java.util.ListIterator;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes4.dex */
public class i {
    public String a;
    public ArrayList<n> b;

    public i() {
        this.a = new String("null");
        this.b = new ArrayList(0);
    }

    public void a(n r2) {
        this.b.add(r2);
    }

    public String b() {
        JSONObject r0 = new JSONObject();
        String r1 = p.a;     // Catch: JSONException -> L12
        Object r2 = this.a;     // Catch: JSONException -> L12
        if (r2 != null) goto L6;
        r2 = "null";
    L6:
        r0.put(r1, r2);     // Catch: JSONException -> L12
        JSONArray r3 = new JSONArray();     // Catch: JSONException -> L12
        ListIterator<n> r4 = this.b.listIterator();     // Catch: JSONException -> L12
    L8:
        if (r4.hasNext() == false) goto L10;
        n r5 = r4.next();     // Catch: JSONException -> L12
        JSONObject r6 = new JSONObject();     // Catch: JSONException -> L12
        r5.f(r6);     // Catch: JSONException -> L12
        r3.put(r6);     // Catch: JSONException -> L12
        goto L8
    L10:
        r0.put(p.b, r3);     // Catch: JSONException -> L12
        return r0.toString();
    L12:
        e = move-exception;
        com.ycloud.toolbox.log.c.e(this, "[exception] FilterConfig.marshall: " + e.toString());
        e.printStackTrace();
        return null;
    }

    public void c(String r5) {
        JSONObject r0 = new JSONObject(r5);     // Catch: JSONException -> L9
        this.a = r0.getString(p.a);     // Catch: JSONException -> L9
        int r2 = 0;
        this.b = new ArrayList(0);     // Catch: JSONException -> L9
        JSONArray r1 = r0.getJSONArray(p.b);     // Catch: JSONException -> L9
    L4:
        if (r2 >= r1.length()) goto L7;
        JSONObject r3 = r1.getJSONObject(r2);     // Catch: JSONException -> L9
        n r4 = new n();     // Catch: JSONException -> L9
        r4.i(r3);     // Catch: JSONException -> L9
        this.b.add(r4);     // Catch: JSONException -> L9
        r2 = r2 + 1;
        goto L4
    L7:
        com.ycloud.toolbox.log.c.j(this, "FilterConfig.unmarshall success: " + r5);
        return;
    L9:
        e = move-exception;
        com.ycloud.toolbox.log.c.e(this, "[exception] FilterConfig.unmarshal: " + e.toString());
        e.printStackTrace();
    }
}
