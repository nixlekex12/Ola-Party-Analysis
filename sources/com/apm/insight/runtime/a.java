package com.apm.insight.runtime;

import androidx.annotation.Nullable;
import java.util.concurrent.ConcurrentLinkedQueue;
import org.json.JSONArray;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes.dex */
public class a {
    private static ConcurrentLinkedQueue<Object> a;

    static {
        a = new ConcurrentLinkedQueue();
    }

    public static int a(int r1, String... r2) {
        return com.apm.insight.l.l.a(a(), r1, r2);
    }

    public static int a(String... r2) {
        return com.apm.insight.l.l.a(a(), -1, r2);
    }

    @Nullable
    public static String a(@Nullable JSONObject r2) {
        if (r2 != null) goto L5;
        return null;
    L5:
        JSONObject r3 = r2.optJSONObject("exception_modules");
        if (r3 != null) goto L8;
        return null;
    L8:
        return r3.optString("npth");
    }

    @Nullable
    public static JSONObject a() {
        return e.c(com.apm.insight.i.a().e());
    }

    @Nullable
    public static JSONObject a(JSONArray r3, String r4) {
        if (r3 != null) goto L5;
    L14:
        return null;
    L5:
        if (r3.length() == 0) goto L14;
        int r1 = 0;
    L9:
        if (r1 >= r3.length()) goto L14;
        JSONObject r2 = r3.optJSONObject(r1).optJSONObject(r4);
        if (r2 != null) goto L12;
        r1 = r1 + 1;
        goto L9
    L12:
        return r2;
    }

    public static void a(JSONArray r7, boolean r8) {
        if (r7 != null) goto L4;
        return;
    L4:
        com.apm.insight.l.q.a("apmconfig", "fromnet " + r8 + " : " + r7);
        if (r8 == false) goto L7;
        com.apm.insight.k.k.f();
    L7:
        int r2 = 0;
    L9:
        if (r2 >= r7.length()) goto L14;
        JSONObject r3 = r7.optJSONObject(r2);     // Catch: Throwable -> L18
        String r4 = r3.keys().next();     // Catch: Throwable -> L18
        JSONObject r5 = r3.optJSONObject(r4);     // Catch: Throwable -> L18
        com.apm.insight.l.q.a("update config " + r4 + " : " + r5);     // Catch: Throwable -> L18
        e.a(r4, r5);     // Catch: Throwable -> L18
        if (r8 == false) goto L13;
        com.apm.insight.k.k.a(r4);     // Catch: Throwable -> L18
    L13:
        r2 = r2 + 1;
        goto L9
    L14:
        n.a(a(r7, String.valueOf(com.apm.insight.i.a().e())));
        if (r8 == false) goto L24;
        com.apm.insight.k.k.a(false, r7);
        return;
    }

    public static boolean a(Object r0) {
        String r1 = com.apm.insight.entity.b.b(r0);
        if (r1 != null) goto L5;
        return false;
    L5:
        return e.b(r1);
    }

    public static boolean a(Object r1, String r2) {
        String r3 = com.apm.insight.entity.b.b(r1);
        if (r3 == null) goto L9;
        e r4 = e.d(r3);
        if (r4 != null) goto L8;
        return false;
    L8:
        return r4.a(r2);
    L9:
        return false;
    }

    public static boolean a(String r1) {
        if (e.b(r1) == true) goto L6;
        com.apm.insight.k.a.b();
    L6:
        return e.f(r1);
    }

    public static boolean b() {
        return o.e();
    }

    public static boolean b(String r1) {
        if (e.b(r1) == true) goto L6;
        com.apm.insight.k.a.b();
    L6:
        return e.h(r1);
    }

    @Nullable
    public static JSONArray c() {
        return com.apm.insight.l.l.a(a(), new String[]{"custom_event_settings", "npth_simple_setting", "max_utm_thread_ignore"});
    }

    public static boolean c(String r1) {
        if (e.b(r1) == true) goto L6;
        com.apm.insight.k.a.b();
    L6:
        return e.g(r1);
    }

    public static boolean d() {
        if (a(new String[]{"custom_event_settings", "npth_simple_setting", "disable_looper_monitor"}) == 1) goto L7;
        return false;
    L7:
        return true;
    }

    public static boolean e() {
        if (a(new String[]{"custom_event_settings", "npth_simple_setting", "enable_all_thread_stack_native"}) == 1) goto L7;
        return false;
    L7:
        return true;
    }

    public static boolean f() {
        if (a(new String[]{"custom_event_settings", "npth_simple_setting", "anr_with_traces_txt"}) == 1) goto L7;
        return false;
    L7:
        return true;
    }

    public static boolean g() {
        if (a(new String[]{"custom_event_settings", "npth_simple_setting", "upload_crash_crash"}) == 1) goto L7;
        return false;
    L7:
        return true;
    }

    public static boolean h() {
        if (a(new String[]{"custom_event_settings", "npth_simple_setting", "force_apm_crash"}) == 1) goto L7;
        return false;
    L7:
        return true;
    }

    public static boolean i() {
        if (a(new String[]{"custom_event_settings", "npth_simple_setting", "enable_killed_anr"}) == 1) goto L7;
        return false;
    L7:
        return true;
    }

    public static boolean j() {
        if (a(new String[]{"custom_event_settings", "npth_simple_setting", "enable_anr_all_process_trace"}) == 1) goto L7;
        return false;
    L7:
        return true;
    }
}
