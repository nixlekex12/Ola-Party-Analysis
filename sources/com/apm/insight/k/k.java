package com.apm.insight.k;

import android.util.Log;
import androidx.annotation.NonNull;
import com.apm.insight.l.o;
import com.apm.insight.l.q;
import com.apm.insight.runtime.p;
import java.io.File;
import java.io.IOException;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;
import org.json.JSONArray;

/* JADX INFO: loaded from: classes.dex */
public class k {
    private static File a = null;
    private static boolean b = false;
    private static boolean c = false;
    private static String d = "exception_modules";
    private static String e = "npth";
    private static Map<String, String> f;

    static {
    }

    public static void a(String r3) {
        if (f != null) goto L5;
        f = new HashMap();
    L5:
        f.put(r3, String.valueOf(System.currentTimeMillis()));
    }

    public static void a(boolean r2, JSONArray r3) {
        com.apm.insight.l.i.a(new File(o.j(com.apm.insight.i.g()), "apminsight/configCrash/configFile"), r3, false);     // Catch: IOException -> L5
    L9:
        com.apm.insight.l.i.a(g(), f);     // Catch: Throwable -> L6
        return;
    }

    static boolean a() {
        return b;
    }

    static boolean a(boolean r9) {
        File r10 = g();
        Map<String, String> r1 = f;     // Catch: Throwable -> L35
        if (r1 != null) goto L6;
        r1 = com.apm.insight.l.i.e(r10);     // Catch: Throwable -> L35
    L6:
        f = r1;     // Catch: Throwable -> L35
        if (r1 != null) goto L11;
        f = new HashMap();     // Catch: Throwable -> L35
        return true;
    L11:
        if (r1.size() >= com.apm.insight.entity.b.c()) goto L13;
        return true;
    L13:
        Iterator<String> r11 = com.apm.insight.entity.b.d().iterator();     // Catch: Throwable -> L35
    L15:
        if (r11.hasNext() == false) goto L19;
        String r2 = r11.next();     // Catch: Throwable -> L35
        if (f.containsKey(r2) == true) goto L15;
        return true;
    L19:
        long r3 = System.currentTimeMillis();     // Catch: Throwable -> L35
        boolean r12 = false;
        Iterator<Map.Entry<String, String>> r4 = f.entrySet().iterator();     // Catch: Throwable -> L35
    L21:
        if (r4.hasNext() == false) goto L29;
        Map.Entry<String, String> r5 = r4.next();     // Catch: Throwable -> L35
        long r6 = Long.decode(r5.getValue()).longValue();     // Catch: Throwable -> L27
        long r7 = com.apm.insight.runtime.e.e(r5.getKey());     // Catch: Throwable -> L27
    L25:
        if ((r3 - r6) <= r7) goto L21;
        r12 = true;
    L27:
        th = move-exception;
        q.a(th);     // Catch: Throwable -> L35
        goto L21
    L29:
        if (r12 == false) goto L32;
        String r8 = "config should be updated";
    L31:
        q.a(r8);     // Catch: Throwable -> L35
        return r12;
    L32:
        r8 = "config should not be updated";
    L35:
        th = move-exception;
        Log.e("npth", "err", th);
        return true;
    }

    static boolean b() {
        return c;
    }

    static void c() {
        if (b == false) goto L5;
        return;
    L5:
        c = true;
        File r1 = new File(o.j(com.apm.insight.i.g()), "apminsight/configCrash/configFile");
        if (r1.exists() == true) goto L13;
        return;
    L13:
        com.apm.insight.runtime.a.a(new JSONArray(com.apm.insight.l.i.c(r1)), false);     // Catch: Throwable -> L11
        b = true;     // Catch: Throwable -> L11
        return;
    L11:
        com.apm.insight.runtime.a.a(null, false);
    }

    public static void d() {
        c();
        if (a(false) == false) goto L6;
        a.a();
        return;
    }

    public static void e() {
        p.b().a(new AnonymousClass1());
    }

    public static void f() {
        Map<String, String> r0 = f;
        if (r0 == null) goto L6;
        r0.clear();
        return;
    }

    @NonNull
    private static File g() {
        if (a != null) goto L6;
        a = new File(o.j(com.apm.insight.i.g()), "apminsight/configCrash/configInvalid");
    L6:
        return a;
    }
}
