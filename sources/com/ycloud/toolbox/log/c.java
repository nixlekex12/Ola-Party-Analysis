package com.ycloud.toolbox.log;

import android.util.Log;
import java.util.IllegalFormatException;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.atomic.AtomicReference;

/* JADX INFO: loaded from: classes5.dex */
public class c {
    private static com.ycloud.toolbox.log.a a = null;
    private static boolean b = false;
    private static boolean c = false;
    private static String d = "yymobile/logs/sdklog";
    private static long e;
    private static long f;
    private static ExecutorService g;
    private static AtomicReference<String> h;

    static class a implements Runnable {
        final /* synthetic */ String a;

        a(String r1) {
            this.a = r1;
        }

        @Override // java.lang.Runnable
        public void run() {
            b.h(b.c(), "yymrsdk_log.txt", this.a);     // Catch: Throwable -> L4
            return;
        L4:
            th = move-exception;
            Log.e("YLogs", "writeLogToFile fail, " + th);
        }
    }

    static {
        s("yymobile/logs/sdklog");
        e = 131072;
        f = 262144;
        g = com.yy.base.taskexecutor.hook.a.h("\u200bcom.ycloud.toolbox.log.YYLog", "com.ycloud.toolbox.log.YYLog#<clinit>");
        h = new AtomicReference("com.duowan.mobile");
    }

    public static int a(String r0, String r1) {
        b(r0, r1);
        return 0;
    }

    public static String b(Object r2, String r3) {
        if (m() == false) goto L7;
        int r0 = h();
        String r4 = p(r2, g(), r0, r3);
        com.ycloud.toolbox.log.a r1 = a;
        if (r1 == null) goto L7;
        r1.debug(t(), r4);
    L7:
        return r3;
    }

    public static void c(Object r1, String r2, Object... r3) {
        if (m() == false) goto L21;
        String r4 = String.format(r2, r3);     // Catch: NullPointerException -> L13 IllegalFormatException -> L15
        int r5 = h();     // Catch: NullPointerException -> L13 IllegalFormatException -> L15
        String r6 = p(r1, g(), r5, r4);     // Catch: NullPointerException -> L13 IllegalFormatException -> L15
        com.ycloud.toolbox.log.a r7 = a;     // Catch: NullPointerException -> L13 IllegalFormatException -> L15
        if (r7 == null) goto L8;
        r7.debug(t(), r6);     // Catch: NullPointerException -> L13 IllegalFormatException -> L15
    L8:
        if (n() == true) goto L10;
        return;
    L10:
        if (com.ycloud.toolbox.file.a.j() == false) goto L23;
        o(r6);     // Catch: NullPointerException -> L13 IllegalFormatException -> L15
    L24:
        return;
    L23:
        return;
    L13:
        e = e;
        String r8 = t();
        String r9 = "NullPointerException happened: ";
    L17:
        Log.e(r8, r9, e);
        return;
    L15:
        e = e;
        r8 = t();
        r9 = "IllegalFormatException happened: ";
        goto L17
    }

    public static int d(String r0, String r1) {
        e(r0, r1);
        return 0;
    }

    public static void e(Object r2, String r3) {
        int r0 = h();
        String r4 = p(r2, g(), r0, r3);
        com.ycloud.toolbox.log.a r5 = a;
        if (r5 == null) goto L5;
        r5.error(t(), r4);
        return;
    L5:
        Log.e(t(), r4);
        o(r4);
    }

    public static void f(Object r1, String r2, Object... r3) {
        String r4 = String.format(r2, r3);     // Catch: NullPointerException -> L7 IllegalFormatException -> L9
        int r5 = h();     // Catch: NullPointerException -> L7 IllegalFormatException -> L9
        String r6 = p(r1, g(), r5, r4);     // Catch: NullPointerException -> L7 IllegalFormatException -> L9
        com.ycloud.toolbox.log.a r7 = a;     // Catch: NullPointerException -> L7 IllegalFormatException -> L9
        if (r7 == null) goto L5;
        r7.error(t(), r6);     // Catch: NullPointerException -> L7 IllegalFormatException -> L9
    L13:
        return;
    L5:
        Log.e(t(), r6);     // Catch: NullPointerException -> L7 IllegalFormatException -> L9
        o(r6);     // Catch: NullPointerException -> L7 IllegalFormatException -> L9
    L7:
        e = e;
        String r8 = t();
        String r9 = "NullPointerException happened: ";
    L11:
        Log.e(r8, r9, e);
        return;
    L9:
        e = e;
        r8 = t();
        r9 = "IllegalFormatException happened: ";
        goto L11
    }

    private static String g() {
        return "";
    }

    private static int h() {
        return -1;
    }

    public static int i(String r0, String r1) {
        l(r0, r1);
        return 0;
    }

    public static void j(Object r2, String r3) {
        String r4 = p(r2, "", -1, r3);
        com.ycloud.toolbox.log.a r5 = a;
        if (r5 == null) goto L5;
        r5.info(t(), r4);
        return;
    L5:
        Log.i(t(), r4);
        o(r4);
    }

    public static void k(Object r1, String r2, Object... r3) {
        String r4 = p(r1, "", -1, String.format(r2, r3));     // Catch: NullPointerException -> L7 IllegalFormatException -> L9
        com.ycloud.toolbox.log.a r5 = a;     // Catch: NullPointerException -> L7 IllegalFormatException -> L9
        if (r5 == null) goto L5;
        r5.info(t(), r4);     // Catch: NullPointerException -> L7 IllegalFormatException -> L9
    L13:
        return;
    L5:
        Log.i(t(), r4);     // Catch: NullPointerException -> L7 IllegalFormatException -> L9
        o(r4);     // Catch: NullPointerException -> L7 IllegalFormatException -> L9
    L7:
        e = e;
        String r6 = t();
        String r7 = "NullPointerException happened: ";
    L11:
        Log.e(r6, r7, e);
        return;
    L9:
        e = e;
        r6 = t();
        r7 = "IllegalFormatException happened: ";
        goto L11
    }

    public static void l(String r2, String r3) {
        String r4 = p(r2, "", -1, r3);
        com.ycloud.toolbox.log.a r5 = a;
        if (r5 == null) goto L5;
        r5.info(t(), r4);
        return;
    L5:
        Log.i(t(), r4);
        o(r4);
    }

    public static boolean m() {
        return b;
    }

    private static boolean n() {
        return c;
    }

    private static void o(String r0) {
        w(r0);
    }

    private static String p(Object r2, String r3, int r4, String r5) {
        return t() + " (T:" + Thread.currentThread().getId() + ") [" + q(r2) + "] " + r5;
    }

    private static String q(Object r1) {
        if ((r1 instanceof String) == false) goto L7;
        return (String) r1;
    L7:
        return r1.getClass().getSimpleName();
    }

    public static void r(Object r0) {
        a = (com.ycloud.toolbox.log.a) r0;
    }

    public static void s(String r0) {
        d = r0;
        b.f(r0);
    }

    private static String t() {
        return "[ymrsdk]";
    }

    public static int u(String r0, String r1) {
        v(r0, r1);
        return 0;
    }

    public static void v(Object r2, String r3) {
        String r4 = p(r2, "", -1, r3);
        com.ycloud.toolbox.log.a r5 = a;
        if (r5 == null) goto L5;
        r5.warn(t(), r4);
        return;
    L5:
        Log.w(t(), r4);
    }

    private static void w(String r2) {
        if (d != null) goto L5;
        return;
    L5:
        g.execute(new a(r2));
    }
}
