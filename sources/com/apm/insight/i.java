package com.apm.insight;

import android.annotation.SuppressLint;
import android.app.Application;
import android.content.Context;
import com.apm.insight.runtime.ConfigManager;
import com.apm.insight.runtime.t;
import java.util.Random;
import java.util.concurrent.ConcurrentHashMap;

/* JADX INFO: loaded from: classes.dex */
public final class i {
    private static Context a = null;
    private static Application b = null;
    private static long c = 0;
    private static String d = "default";
    private static boolean e;

    @SuppressLint({"StaticFieldLeak"})
    private static com.apm.insight.runtime.d f;
    private static ConfigManager g;
    private static a h;
    private static volatile ConcurrentHashMap<Integer, String> i;
    private static t j;
    private static volatile String k;
    private static Object l;
    private static volatile int m;
    private static volatile String n;
    private static int o;
    private static boolean p;
    private static boolean q;
    private static boolean r;
    private static boolean s;

    static {
        g = new ConfigManager();
        h = new a();
        j = null;
        k = null;
        l = new Object();
        m = 0;
        o = 0;
        p = true;
        q = true;
        r = false;
        s = true;
    }

    public i() {
    }

    public static com.apm.insight.runtime.d a() {
        if (f != null) goto L6;
        f = com.apm.insight.runtime.i.a(a);
    L6:
        return f;
    }

    public static String a(long r1, CrashType r3, boolean r4, boolean r5) {
        StringBuilder r0 = new StringBuilder();
        r0.append(r1);
        r0.append("_");
        r0.append(r3.getName());
        r0.append('_');
        r0.append(f());
        r0.append('_');
        String r2 = "normal_";
        if (r4 == false) goto L5;
        String r6 = "oom_";
    L6:
        r0.append(r6);
        r0.append(j());
        r0.append('_');
        if (r5 == false) goto L9;
        r2 = "ignore_";
    L9:
        r0.append(r2);
        r0.append(Long.toHexString(new Random().nextLong()));
        r0.append("G");
        return r0.toString();
    L5:
        r6 = "normal_";
        goto L6
    }

    public static void a(int r0) {
        o = r0;
    }

    static void a(int r2, String r3) {
        if (i == null) goto L5;
    L14:
        i.put(Integer.valueOf(r2), r3);
        return;
    L5:
        monitor-enter(i.class);
    L11:
        th = move-exception;
        throw th;
    L7:
        if (i != null) goto L9;
        i = new ConcurrentHashMap();     // Catch: Throwable -> L11
    L9:
        monitor-exit(i.class);     // Catch: Throwable -> L11
        goto L14
    }

    public static void a(Application r0) {
        if (r0 == null) goto L5;
        b = r0;
        return;
    }

    public static void a(Application r2, Context r3) {
        if (b != null) goto L6;
        c = System.currentTimeMillis();
        a = r3;
        b = r2;
        k = Long.toHexString(new Random().nextLong()) + "G";
        return;
    }

    static void a(Application r1, Context r2, ICommonParams r3) {
        a(r1, r2);
        f = new com.apm.insight.runtime.d(a, r3, a());
    }

    public static void a(com.apm.insight.runtime.d r0) {
        f = r0;
    }

    static void a(String r0) {
        d = r0;
    }

    static void a(boolean r0) {
        e = r0;
    }

    public static a b() {
        return h;
    }

    static void b(int r0, String r1) {
        m = r0;
        n = r1;
    }

    public static void b(boolean r0) {
        p = r0;
    }

    public static t c() {
        if (j != null) goto L13;
        monitor-enter(i.class);
        j = new t(a);     // Catch: Throwable -> L9
        monitor-exit(i.class);     // Catch: Throwable -> L9
    L9:
        th = move-exception;
        throw th;
    L13:
        return j;
    }

    public static void c(boolean r0) {
        q = r0;
    }

    public static void d(boolean r0) {
        r = r0;
    }

    public static boolean d() {
        if (i().isDebugMode() == true) goto L5;
    L7:
        return false;
    L5:
        if (n().contains("local_test") == false) goto L7;
        return true;
    }

    public static String e() {
        return f() + '_' + Long.toHexString(new Random().nextLong()) + "G";
    }

    public static void e(boolean r0) {
        s = r0;
    }

    public static String f() {
        if (k != null) goto L15;
        Object r0 = l;
        monitor-enter(r0);
    L11:
        th = move-exception;
        throw th;
    L7:
        if (k != null) goto L9;
        k = Long.toHexString(new Random().nextLong()) + "U";     // Catch: Throwable -> L11
    L9:
        monitor-exit(r0);     // Catch: Throwable -> L11
    L15:
        return k;
    }

    public static Context g() {
        return a;
    }

    public static Application h() {
        return b;
    }

    public static ConfigManager i() {
        return g;
    }

    public static long j() {
        return c;
    }

    public static String k() {
        return d;
    }

    public static int l() {
        return o;
    }

    public static boolean m() {
        return e;
    }

    public static String n() {
        Object r0 = a().a().get("channel");
        if (r0 != null) goto L7;
        return "unknown";
    L7:
        return String.valueOf(r0);
    }

    public static ConcurrentHashMap<Integer, String> o() {
        return i;
    }

    public static int p() {
        return m;
    }

    public static String q() {
        return n;
    }

    public static boolean r() {
        return p;
    }

    public static boolean s() {
        return q;
    }

    public static boolean t() {
        return r;
    }

    public static boolean u() {
        return s;
    }
}
