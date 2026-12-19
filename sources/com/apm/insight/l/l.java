package com.apm.insight.l;

import androidx.annotation.Nullable;
import java.util.HashMap;
import java.util.Iterator;
import org.json.JSONArray;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes.dex */
public final class l {
    public static int a(@Nullable JSONObject r1, int r2, String... r3) {
        JSONObject r4 = c(r1, r3);
        if (r4 != null) goto L5;
        return r2;
    L5:
        int r5 = r4.optInt(r3[r3.length - 1], r2);
        q.a("JSONUtil", "normal get jsonInt: " + r3[r3.length - 1] + " : " + r5);
        return r5;
    }

    public static JSONArray a(int r3, int r4, JSONArray r5) {
        int r6 = r4 + r3;
        if (r5.length() > r6) goto L5;
        return r5;
    L5:
        JSONArray r0 = new JSONArray();
        int r1 = 0;
    L6:
        if (r1 >= r3) goto L8;
        r0.put(r5.opt(r1));
        r1 = r1 + 1;
    L8:
        if (r3 >= r6) goto L10;
        r0.put(r5.opt(r5.length() - (r6 - r3)));
        r3 = r3 + 1;
        goto L8
    L10:
        return r0;
    }

    @Nullable
    public static JSONArray a(@Nullable JSONObject r2, String... r3) {
        JSONObject r4 = c(r2, r3);
        if (r4 != null) goto L6;
        return null;
    L6:
        JSONArray r5 = r4.optJSONArray(r3[r3.length - 1]);
        q.a("ApmConfig", "normal get configArray: " + r3[r3.length - 1] + " : " + r5);
        return r5;
    }

    @Nullable
    public static JSONArray a(@Nullable String[] r4) {
        if (r4 != null) goto L5;
        return null;
    L5:
        JSONArray r0 = new JSONArray();
        int r1 = r4.length;
        int r2 = 0;
    L6:
        if (r2 >= r1) goto L8;
        r0.put(r4[r2]);
        r2 = r2 + 1;
        goto L6
    L8:
        return r0;
    }

    public static void a(JSONObject r3, JSONObject r4) {
        Iterator<String> r0 = r4.keys();
    L11:
        if (r0.hasNext() == false) goto L18;
        String r1 = r0.next();     // Catch: Throwable -> L10
        if (r3.has(r1) == true) goto L11;
        r3.put(r1, r4.opt(r1));     // Catch: Throwable -> L10
    L18:
        return;
    }

    public static boolean a(JSONArray r0) {
        if (r0 != null) goto L4;
    L7:
        return true;
    L4:
        if (r0.length() == 0) goto L7;
        return false;
    }

    public static boolean a(JSONObject r0) {
        if (r0 != null) goto L4;
    L7:
        return true;
    L4:
        if (r0.length() == 0) goto L7;
        return false;
    }

    public static boolean a(JSONObject r1, String r2) {
        if (a(r1) == false) goto L5;
    L8:
        return true;
    L5:
        if (a(r1.optJSONArray(r2)) == true) goto L8;
        return false;
    }

    @Nullable
    public static String b(@Nullable JSONObject r2, String... r3) {
        JSONObject r4 = c(r2, r3);
        if (r4 != null) goto L6;
        return null;
    L6:
        String r5 = r4.optString(r3[r3.length - 1]);
        q.a("ApmConfig", "normal get configArray: " + r3[r3.length - 1] + " : " + r5);
        return r5;
    }

    public static HashMap<String, Object> b(JSONObject r4) {
        HashMap<String, Object> r0 = new HashMap();
        if (r4 != null) goto L5;
        return r0;
    L5:
        Iterator<String> r1 = r4.keys();
    L7:
        if (r1.hasNext() == false) goto L9;
        String r2 = r1.next();
        r0.put(r2, r4.opt(r2));
        goto L7
    L9:
        return r0;
    }

    @Nullable
    public static JSONObject c(@Nullable JSONObject r4, String... r5) {
        if (r4 != null) goto L6;
        q.a("JSONUtil", "err get JsonFromParent: null json", new RuntimeException());
        return null;
    L6:
        int r2 = 0;
    L8:
        if (r2 >= (r5.length - 1)) goto L14;
        r4 = r4.optJSONObject(r5[r2]);
        if (r4 == null) goto L11;
        r2 = r2 + 1;
        goto L8
    L11:
        q.a("JSONUtil", "err get json: not found node:" + r5[r2]);
        return null;
    L14:
        return r4;
    }
}
