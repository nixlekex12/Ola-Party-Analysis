package com.huawei.hms.hatool;

import android.content.Context;
import android.text.TextUtils;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Set;
import org.json.JSONArray;
import org.json.JSONException;

/* JADX INFO: loaded from: classes4.dex */
public class w {
    public static Map<String, List<q>> a(Context r0, String r1) {
        if (r0 != null) goto L5;
        return null;
    L5:
        Map<String, ?> r2 = g0.a(r0, r1);
        b(r2);
        return a(r2);
    }

    public static Map<String, List<q>> a(Context r3, String r4, String r5) {
        if ("alltype".equals(r5) == false) goto L5;
    L8:
        y.c("hmsSdk", "read all event records");
        Map<String, List<q>> r6 = a(r3, "stat_v2_1");
        Map<String, List<q>> r7 = a(r3, "cached_v2_1");
    L10:
        return a(r6, r7);
    L5:
        if (TextUtils.isEmpty(r4) == true) goto L8;
        String r8 = u0.a(r4, r5);
        r6 = b(r3, "stat_v2_1", r8);
        r7 = b(r3, "cached_v2_1", r8);
        goto L10
    }

    public static Map<String, List<q>> a(Map<String, ?> r4) {
        HashMap r0 = new HashMap();
        Iterator<Map.Entry<String, ?>> r5 = r4.entrySet().iterator();
    L4:
        if (r5.hasNext() == false) goto L8;
        Map.Entry<String, ?> r1 = r5.next();
        String r2 = r1.getKey();
        if ((r1.getValue() instanceof String) == false) goto L4;
        a(r2, (String) r1.getValue(), r0);
        goto L4
    L8:
        return r0;
    }

    public static Map<String, List<q>> a(Map<String, List<q>> r1, Map<String, List<q>> r2) {
        if (r1.size() != 0) goto L9;
        if (r2.size() != 0) goto L9;
        return new HashMap();
    L9:
        if (r1.size() != 0) goto L12;
        return r2;
    L12:
        if (r2.size() != 0) goto L14;
        return r1;
    L14:
        HashMap r0 = new HashMap(r1);
        r0.putAll(r2);
        return r0;
    }

    public static void a(String r5, String r6, Map<String, List<q>> r7) {
        ArrayList r1 = new ArrayList();
    L20:
        y.e("hmsSdk", "When events turn to JSONArray,JSON Exception has happened");
        return;
    L4:
        if (TextUtils.isEmpty(r6) == false) goto L6;
        return;
    L6:
        JSONArray r2 = new JSONArray(r6);     // Catch: JSONException -> L20
        if (r2.length() != 0) goto L10;
        return;
    L10:
        int r8 = 0;
    L12:
        if (r8 >= r2.length()) goto L18;
        q r3 = new q();
        r3.a(r2.getJSONObject(r8));     // Catch: JSONException -> L16
        r1.add(r3);     // Catch: JSONException -> L16
    L17:
        r8 = r8 + 1;
    L16:
        y.e("hmsSdk", "JSON Exception happened when create data for report - readDataToRecord");
        goto L17
    L18:
        r7.put(r5, r1);
    }

    public static Map<String, List<q>> b(Context r1, String r2, String r3) {
        String r4 = g0.a(r1, r2, r3, "");
        HashMap r5 = new HashMap();
        a(r3, r4, r5);
        return r5;
    }

    public static void b(Map<String, ?> r2) {
        Iterator<Map.Entry<String, ?>> r3 = r2.entrySet().iterator();
        Set<String> r0 = u0.a(b.b());
    L4:
        if (r3.hasNext() == false) goto L8;
        if (r0.contains(r3.next().getKey()) == true) goto L4;
        r3.remove();
        goto L4
    }
}
