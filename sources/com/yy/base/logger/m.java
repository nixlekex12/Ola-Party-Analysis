package com.yy.base.logger;

import android.util.Log;
import java.util.Iterator;
import java.util.Map;
import tv.athena.klog.api.LogLevel;

/* JADX INFO: loaded from: classes5.dex */
public class m {
    private static final n a = null;
    private static final com.yy.base.logger.memorycachelog.a b = null;
    private static final c c = null;

    static {
        a = new n();
        b = new com.yy.base.logger.memorycachelog.a();
        c = new a();
    }

    public static /* synthetic */ void a() {
        q();
    }

    public static int b(Object r2, String r3, Object... r4) {
        if (com.yy.base.a.b == false) goto L5;
    L8:
        g().c(r2, r3, r4);
        return 1;
    L5:
        if (com.yy.hago.xlog.g.m() <= com.yy.hago.xlog.i.b) goto L8;
        return 0;
    }

    public static void c(Object r2, String r3, Throwable r4, Object... r5) {
        if (com.yy.base.a.b == false) goto L5;
    L7:
        g().j(r2, r3, r4, r5);
        return;
    L5:
        if (com.yy.hago.xlog.g.m() <= com.yy.hago.xlog.i.e) goto L7;
    }

    public static void d(Object r2, String r3, Object... r4) {
        if (com.yy.base.a.b == true) goto L8;
        if (com.yy.hago.xlog.g.m() <= com.yy.hago.xlog.i.e) goto L8;
        return;
    L8:
        if (com.yy.base.a.b == false) goto L10;
        g().d(r2, r3, r4);
        return;
    L10:
        g().a(r2, r3, r4);
    }

    public static void e(Object r1, Throwable r2) {
        g().h(r1, r2);
    }

    public static synchronized void f() {
        monitor-enter(m.class);
        g().g();     // Catch: Throwable -> L7
        monitor-exit(m.class);
        return;
    L7:
        th = move-exception;
        throw th;
    }

    private static c g() {
        return a;
    }

    public static int h() {
        return com.yy.hago.xlog.g.m();
    }

    public static String i(Exception r5) {
        if (r5 != null) goto L15;
        return "";
    L15:
        StackTraceElement[] r6 = r5.getStackTrace();     // Catch: Throwable -> L14
        StringBuilder r1 = new StringBuilder();     // Catch: Throwable -> L14
        int r2 = r6.length;     // Catch: Throwable -> L14
        int r3 = 0;
    L6:
        if (r3 >= r2) goto L12;
        StackTraceElement r4 = r6[r3];     // Catch: Throwable -> L14
        if (r4 == null) goto L11;
        r1.append(r4.toString());     // Catch: Throwable -> L14
        r1.append("\n");     // Catch: Throwable -> L14
    L11:
        r3 = r3 + 1;     // Catch: Throwable -> L14
        goto L6
    L12:
        return r1.toString();
    L14:
        return "";
    }

    public static int j() {
        return LogLevel.INSTANCE.getLEVEL_VERBOSE();
    }

    @Deprecated
    public static void k() {
        com.yy.base.f.e(new l());
    }

    public static void l(Object r2, String r3, Object... r4) {
        if (com.yy.base.a.b == false) goto L5;
    L7:
        g().f(r2, r3, r4);
        return;
    L5:
        if (com.yy.hago.xlog.g.m() <= com.yy.hago.xlog.i.c) goto L7;
    }

    public static void m(Object r1, String r2, Object... r3) {
        if (com.yy.base.a.b == false) goto L6;
        l(r1, r2, r3);
        return;
    }

    public static boolean n() {
        return com.yy.base.a.b;
    }

    public static boolean o() {
        if (h() <= com.yy.hago.xlog.i.b) goto L5;
        return true;
    L5:
        return false;
    }

    @Deprecated
    public static boolean p() {
        if (h() <= com.yy.hago.xlog.i.a) goto L5;
        return true;
    L5:
        return false;
    }

    private static /* synthetic */ void q() {
        f();
    }

    public static void r(String r8, boolean r9) {
        if (com.yy.base.a.b == true) goto L23;
        return;
    L23:
        StringBuilder r1 = new StringBuilder();     // Catch: Throwable -> L20
        Iterator<Map.Entry<Thread, StackTraceElement[]>> r2 = Thread.getAllStackTraces().entrySet().iterator();     // Catch: Throwable -> L20
    L6:
        if (r2.hasNext() == false) goto L34;
        Map.Entry<Thread, StackTraceElement[]> r3 = r2.next();     // Catch: Throwable -> L20
        Thread r4 = r3.getKey();     // Catch: Throwable -> L20
        StackTraceElement[] r5 = r3.getValue();     // Catch: Throwable -> L20
        r1.delete(0, r1.length());     // Catch: Throwable -> L20
        r1.append("线程：" + r4.getName() + "\n");     // Catch: Throwable -> L20
        int r6 = r5.length;     // Catch: Throwable -> L20
        int r7 = 0;
    L9:
        if (r7 >= r6) goto L15;
        StackTraceElement r10 = r5[r7];     // Catch: Throwable -> L20
        if (r10 == null) goto L14;
        r1.append(r10.toString());     // Catch: Throwable -> L20
        r1.append("\n");     // Catch: Throwable -> L20
    L14:
        r7 = r7 + 1;     // Catch: Throwable -> L20
        goto L9
    L15:
        String r11 = r1.toString();     // Catch: Throwable -> L20
        if (r9 == true) goto L17;
        Log.i(r8, r11);     // Catch: Throwable -> L20
        goto L6
    L17:
        l(r8, r11, new Object[0]);     // Catch: Throwable -> L20
        goto L6
    L34:
        return;
    L20:
        th = move-exception;
        e(r8, th);
    }

    public static void s(String r6, String r7) {
        if (r6 != null) goto L4;
        return;
    L4:
        if (r6.length() == 0) goto L18;
        if (r7 != null) goto L7;
        return;
    L7:
        if (r7.length() != 0) goto L10;
        return;
    L10:
        if (r7.length() > 3072) goto L13;
    L11:
        Log.e(r6, r7);
        return;
    L13:
        if (r7.length() <= 3072) goto L15;
        String r1 = r7.substring(0, 3072);
        r7 = r7.replace(r1, "");
        Log.e(r6, "-------------------" + r1);
        goto L13
    L15:
        r7 = "-------------------" + r7;
        goto L11
    }

    public static void t(Object r0, Throwable r1) {
        e(r0, r1);
    }

    public static void u(Object r1, String r2) {
        g().i(r1, r2);
    }

    public static void v(int r2) {
        if (r2 >= com.yy.hago.xlog.i.a) goto L6;
        return;
    L6:
        if (com.yy.base.a.b == false) goto L11;
        if (r2 <= com.yy.hago.xlog.i.b) goto L11;
        return;
    L11:
        if (com.yy.base.a.b == false) goto L13;
    L15:
        com.yy.hago.xlog.g.y(r2);
        l("MLog", " update level:%d", new Object[]{Integer.valueOf(h())});
        return;
    L13:
        if (r2 >= com.yy.hago.xlog.i.c) goto L15;
    }

    public static void w(Object r2, String r3, Object... r4) {
        if (com.yy.base.a.b == false) goto L5;
    L7:
        g().d(r2, r3, r4);
        return;
    L5:
        if (com.yy.hago.xlog.g.m() <= com.yy.hago.xlog.i.d) goto L7;
    }
}
