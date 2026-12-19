package com.bytedance.sdk.component.adexpress.dynamic.Jd;

import java.util.Iterator;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes.dex */
public class Jd {
    private static JSONArray pvs(JSONArray r5, JSONArray r6) {
        if (r6 != null) goto L4;
        return r5;
    L4:
        if (r6.length() <= 0) goto L38;
        if (r5 != null) goto L8;
    L29:
        return null;
    L8:
        if (r5.length() <= 0) goto L29;
        JSONArray r0 = new JSONArray();
        int r1 = 0;
    L32:
        if (r1 >= r5.length()) goto L28;
        Object r2 = r5.opt(r1);     // Catch: JSONException -> L31
        Object r3 = r6.opt(r1);     // Catch: JSONException -> L31
        if (r3 != null) goto L17;
    L15:
        r0.put(r1, r2);     // Catch: JSONException -> L31
    L27:
        r1 = r1 + 1;
        goto L32
    L17:
        if ((r2 instanceof JSONObject) == false) goto L22;
        if ((r3 instanceof JSONObject) == false) goto L22;
        r2 = pvs((JSONObject) r2, (JSONObject) r3);     // Catch: JSONException -> L31
    L22:
        if ((r2 instanceof JSONArray) == true) goto L24;
    L26:
        r0.put(r1, r3);     // Catch: JSONException -> L31
        goto L27
    L24:
        if ((r3 instanceof JSONArray) == false) goto L26;
        r2 = pvs((JSONArray) r2, (JSONArray) r3);     // Catch: JSONException -> L31
    L28:
        return r0;
    L38:
        return r5;
    }

    public static JSONObject pvs(JSONObject r6, JSONObject r7) {
        JSONObject r0 = new JSONObject();
        if (r7 != null) goto L5;
    L33:
        return r6;
    L5:
        if (r7.length() <= 0) goto L33;
        if (r6 == null) goto L33;
        Iterator<String> r1 = r6.keys();     // Catch: JSONException -> L34
    L10:
        if (r1.hasNext() == false) goto L25;
        String r2 = r1.next();     // Catch: JSONException -> L34
        Object r3 = r6.opt(r2);     // Catch: JSONException -> L34
        Object r4 = r7.opt(r2);     // Catch: JSONException -> L34
        if (r4 == null) goto L13;
        if ((r3 instanceof JSONObject) == false) goto L20;
        if ((r4 instanceof JSONObject) == false) goto L20;
        r3 = pvs((JSONObject) r3, (JSONObject) r4);     // Catch: JSONException -> L34
    L20:
        if ((r3 instanceof JSONArray) == false) goto L24;
        if ((r4 instanceof JSONArray) == false) goto L24;
        r3 = pvs((JSONArray) r3, (JSONArray) r4);     // Catch: JSONException -> L34
    L24:
        r0.put(r2, r4);     // Catch: JSONException -> L34
    L13:
        r0.put(r2, r3);     // Catch: JSONException -> L34
        goto L10
    L25:
        Iterator<String> r5 = r7.keys();     // Catch: JSONException -> L34
    L26:
        if (r5.hasNext() == false) goto L32;
        String r8 = r5.next();     // Catch: JSONException -> L34
        if (r6.has(r8) == true) goto L26;
        r0.put(r8, r7.opt(r8));     // Catch: JSONException -> L34
    L32:
        return r0;
    }
}
