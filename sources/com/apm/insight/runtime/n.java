package com.apm.insight.runtime;

import android.text.TextUtils;
import androidx.annotation.Nullable;
import com.huawei.hms.framework.common.ContainerUtils;
import java.io.File;
import java.util.Iterator;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes.dex */
public class n {
    protected static JSONObject a;

    static {
        a = new JSONObject();
    }

    public static void a(@Nullable JSONObject r3) {
        if (r3 != null) goto L14;
        return;
    L14:
        String r4 = a.a(r3);     // Catch: Throwable -> L9 JSONException -> L12
        File r0 = new File(com.apm.insight.l.o.j(com.apm.insight.i.g()), "apminsight/configCrash/configNative");     // Catch: Throwable -> L9 JSONException -> L12
        if (r4 == null) goto L7;
        JSONObject r1 = new JSONObject(r4);     // Catch: Throwable -> L9 JSONException -> L12
        a = r1;     // Catch: Throwable -> L9 JSONException -> L12
        com.apm.insight.l.i.a(r0, b(r1), false);     // Catch: Throwable -> L9 JSONException -> L12
    L13:
        return;
        goto L17
    L7:
        a = new JSONObject();     // Catch: Throwable -> L9 JSONException -> L12
    L9:
        th = move-exception;
        com.apm.insight.c.a().a("NPTH_CATCH", th);
        return;
    }

    public static boolean a(String r2, f r3) {
        if (a != null) goto L5;
        return false;
    L5:
        if (r3 != null) goto L7;
        r3 = new f();
    L7:
        JSONObject r4 = a.optJSONObject(r2);
        if (r4 != null) goto L11;
        return false;
    L11:
        if (a(r4.optJSONArray("disable"), r3) == false) goto L14;
        return false;
    L14:
        return a(r4.optJSONArray("enable"), r3);
    }

    private static boolean a(JSONArray r6, f r7) {
        if (com.apm.insight.l.l.a(r6) == false) goto L5;
        return false;
    L5:
        int r0 = 0;
    L7:
        if (r0 >= r6.length()) goto L16;
        JSONObject r2 = r6.optJSONObject(r0);
        if (r2 != null) goto L12;
        com.apm.insight.c.a().a("NPTH_CATCH", new IllegalArgumentException("err config: " + r6));
    L15:
        r0 = r0 + 1;
        goto L7
    L12:
        if (a(r2, r7) == false) goto L15;
        return true;
    L16:
        return false;
    }

    private static boolean a(JSONObject r7, f r8) {
        Iterator<String> r0 = r7.keys();
        boolean r2 = false;
    L4:
        if (r0.hasNext() == false) goto L21;
        String r3 = r0.next();
        if (TextUtils.isEmpty(r3) == true) goto L4;
        r2 = true;
        if (r3.startsWith("header_") == true) goto L11;
        if (r3.startsWith("java_") == true) goto L18;
        com.apm.insight.l.q.a("no rules match " + r3);
        goto L4
    L18:
        if (a(r7.optJSONObject(r3), r8.a(r3.substring(5))) == true) goto L4;
        StringBuilder r9 = new StringBuilder();
    L13:
        r9.append("not match ");
        r9.append(r3);
        com.apm.insight.l.q.a(r9.toString());
        return false;
    L11:
        if (a(r7.optJSONObject(r3), r8.b(r3.substring(7))) == true) goto L4;
        r9 = new StringBuilder();
        goto L13
    L21:
        return r2;
    }

    private static boolean a(JSONObject r3, Object r4) {
        JSONArray r0 = r3.optJSONArray("values");
        if (r0.length() != 0) goto L5;
        return false;
    L5:
        String r5 = r3.optString("op");
        String r6 = String.valueOf(r4);
        if (r5.equals(ContainerUtils.KEY_VALUE_DELIMITER) == false) goto L10;
        return r6.equals(String.valueOf(r0.opt(0)));
    L10:
        if (r5.equals("in") == false) goto L19;
        int r7 = 0;
    L13:
        if (r7 >= r0.length()) goto L19;
        if (String.valueOf(r0.opt(r7)).equals(r6) == true) goto L16;
        r7 = r7 + 1;
        goto L13
    L16:
        return true;
    L19:
        return false;
    }

    private static JSONArray b(JSONArray r6, f r7) {
        JSONArray r0 = new JSONArray();
        if (com.apm.insight.l.l.a(r6) == false) goto L5;
        return r0;
    L5:
        int r1 = 0;
    L7:
        if (r1 >= r6.length()) goto L15;
        JSONObject r2 = r6.optJSONObject(r1);
        if (r2 != null) goto L12;
        com.apm.insight.c.a().a("NPTH_CATCH", new IllegalArgumentException("err config: " + r6));
    L14:
        r1 = r1 + 1;
        goto L7
    L12:
        if (a(r2, r7) == false) goto L14;
        r0.put(r2);
        goto L14
    L15:
        return r0;
    }

    public static JSONObject b(JSONObject r8) {
        Iterator<String> r0 = r8.keys();
        f r1 = new f();
        JSONObject r2 = new JSONObject();
    L4:
        if (r0.hasNext() == false) goto L21;
        String r3 = r0.next();
        if ("configType".equals(r3) == true) goto L4;
        JSONObject r4 = r8.optJSONObject(r3);
        if (r4 == null) goto L10;
        if (a(r4.optJSONArray("disable"), r1) == true) goto L13;
        JSONArray r5 = b(r4.optJSONArray("enable"), r1);
        if (com.apm.insight.l.l.a(r5) == true) goto L17;
        r2.put(r3, new JSONObject().put("enable", r5));     // Catch: JSONException -> L20
        goto L4
    L17:
        StringBuilder r6 = new StringBuilder();
        String r7 = "not match ";
    L14:
        r6.append(r7);
        r6.append(r3);
        com.apm.insight.l.q.a(r6.toString());
        goto L4
    L13:
        r6 = new StringBuilder();
        r7 = "match diable ";
        goto L14
    L10:
        com.apm.insight.c.a().a("NPTH_CATCH", new IllegalArgumentException("err config with key: " + r3));
        goto L4
    L21:
        return r2;
    }
}
