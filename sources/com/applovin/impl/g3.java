package com.applovin.impl;

import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes.dex */
abstract class g3 {
    private static String a(String r2) {
        return r2.replace('+', '-').replace('/', '_');
    }

    public static byte[] a(byte[] r2) {
        if (yp.a < 27) goto L6;
        return r2;
    L6:
        return yp.c(a(yp.a(r2)));
    }

    private static String b(String r2) {
        return r2.replace('-', '+').replace('_', '/');
    }

    public static byte[] b(byte[] r5) {
        if (yp.a < 27) goto L16;
        return r5;
    L16:
        JSONObject r0 = new JSONObject(yp.a(r5));     // Catch: JSONException -> L13
        StringBuilder r1 = new StringBuilder("{\"keys\":[");     // Catch: JSONException -> L13
        JSONArray r2 = r0.getJSONArray("keys");     // Catch: JSONException -> L13
        int r3 = 0;
    L7:
        if (r3 >= r2.length()) goto L11;
        if (r3 == 0) goto L10;
        r1.append(",");     // Catch: JSONException -> L13
    L10:
        JSONObject r4 = r2.getJSONObject(r3);     // Catch: JSONException -> L13
        r1.append("{\"k\":\"");     // Catch: JSONException -> L13
        r1.append(b(r4.getString("k")));     // Catch: JSONException -> L13
        r1.append("\",\"kid\":\"");     // Catch: JSONException -> L13
        r1.append(b(r4.getString("kid")));     // Catch: JSONException -> L13
        r1.append("\",\"kty\":\"");     // Catch: JSONException -> L13
        r1.append(r4.getString("kty"));     // Catch: JSONException -> L13
        r1.append("\"}");     // Catch: JSONException -> L13
        r3 = r3 + 1;     // Catch: JSONException -> L13
        goto L7
    L11:
        r1.append("]}");     // Catch: JSONException -> L13
        return yp.c(r1.toString());
    L13:
        e = move-exception;
        kc.a("ClearKeyUtil", "Failed to adjust response data: " + yp.a(r5), e);
        return r5;
    }
}
