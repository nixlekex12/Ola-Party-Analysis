package com.apm.insight.runtime;

import androidx.annotation.Nullable;
import java.util.HashMap;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes.dex */
public class e {
    private static HashMap<String, e> a;
    private JSONObject b;
    private JSONObject c;
    private boolean d;
    private String e;

    static {
        a = new HashMap();
    }

    public e(JSONObject r2, String r3) {
        this.e = r3;
        a(r2);
        a.put(this.e, this);
        com.apm.insight.l.q.a("after update aid " + r3);
    }

    public static void a(String r1, JSONObject r2) {
        e r0 = a.get(r1);
        if (r0 == null) goto L5;
        r0.a(r2);
        return;
    L5:
        new e(r2, r1);
    }

    private void a(JSONObject r3) {
        this.b = r3;
        if (r3 == null) goto L13;
        JSONObject r4 = r3.optJSONObject("error_module");
        if (r4 == null) goto L14;
        int r0 = r4.optInt("switcher");
        int r5 = r4.optInt("err_sampling_rate");
        boolean r1 = true;
        if (r0 != 1) goto L10;
        if (r5 != 1) goto L10;
    L11:
        this.d = r1;
        return;
    L10:
        r1 = false;
        goto L11
    L14:
        return;
    }

    public static boolean b(String r1) {
        if (a.get(r1) == null) goto L5;
        return true;
    L5:
        return false;
    }

    @Nullable
    public static JSONObject c(String r1) {
        e r2 = a.get(r1);
        if (r2 != null) goto L7;
        return null;
    L7:
        return r2.a();
    }

    public static e d(String r1) {
        return a.get(r1);
    }

    public static long e(String r4) {
        e r5 = a.get(r4);
        if (r5 == null) goto L10;
        return Long.decode(com.apm.insight.l.l.b(r5.a(), new String[]{"over_all", "get_settings_interval"})).longValue() * 1000;
    L11:
        return 3600000;
    L10:
        return 3600000;
    }

    public static boolean f(String r1) {
        e r2 = a.get(r1);
        if (r2 != null) goto L5;
    L7:
        return false;
    L5:
        if (r2.b() == false) goto L7;
        return true;
    }

    public static boolean g(String r1) {
        e r2 = a.get(r1);
        if (r2 != null) goto L5;
    L7:
        return false;
    L5:
        if (r2.c() == false) goto L7;
        return true;
    }

    public static boolean h(String r1) {
        e r2 = a.get(r1);
        if (r2 != null) goto L5;
    L7:
        return false;
    L5:
        if (r2.d() == false) goto L7;
        return true;
    }

    @Nullable
    public JSONObject a() {
        return this.b;
    }

    public boolean a(String r1) {
        if (this.b != null) goto L7;
        return false;
    L7:
        return this.d;
    }

    public boolean b() {
        JSONObject r0 = this.b;
        if (r0 != null) goto L5;
    L7:
        return false;
    L5:
        if (1 != com.apm.insight.l.l.a(r0, 0, new String[]{"crash_module", "switcher"})) goto L7;
        return true;
    }

    public boolean c() {
        JSONObject r0 = this.b;
        if (r0 != null) goto L5;
    L7:
        return false;
    L5:
        if (1 != com.apm.insight.l.l.a(r0, 0, new String[]{"crash_module", "switcher"})) goto L7;
        return true;
    }

    public boolean d() {
        JSONObject r0 = this.b;
        if (r0 != null) goto L5;
    L7:
        return false;
    L5:
        if (1 != com.apm.insight.l.l.a(r0, 0, new String[]{"crash_module", "switcher"})) goto L7;
        return true;
    }
}
