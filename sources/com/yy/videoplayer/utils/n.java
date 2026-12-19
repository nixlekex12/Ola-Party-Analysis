package com.yy.videoplayer.utils;

import android.util.Log;
import java.io.PrintWriter;
import java.io.StringWriter;
import java.util.IllegalFormatException;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.ThreadFactory;

/* JADX INFO: loaded from: classes10.dex */
public class n {
    private static i a;
    private static boolean b;
    private static boolean c;
    private static boolean d;
    private static String e;
    private static ExecutorService f;

    static class a implements Runnable {
        final /* synthetic */ String a;

        a(String r1) {
            this.a = r1;
        }

        @Override // java.lang.Runnable
        public void run() {
            if (com.yy.videoplayer.utils.a.a() == false) goto L11;
            j.h(j.c(), "yyvideoplayer.txt", this.a);     // Catch: Throwable -> L6
            return;
        L6:
            th = move-exception;
            Log.e("YMFLogs", "writeLogToFile fail, " + th);
            return;
        }
    }

    private static class b implements ThreadFactory {
        private b() {
        }

        /* synthetic */ b(a r1) {
            this();
        }

        @Override // java.util.concurrent.ThreadFactory
        public Thread newThread(Runnable r5) {
            return new com.yy.base.taskexecutor.hook.f(r5, "YMFLog_Thread", "\u200bcom.yy.videoplayer.utils.YMFLog$YMFLogThreadFactory", "com.yy.videoplayer.utils.YMFLog$YMFLogThreadFactory#newThread");
        }
    }

    static {
        f = com.yy.base.taskexecutor.hook.a.i(new b(null), "\u200bcom.yy.videoplayer.utils.YMFLog", "com.yy.videoplayer.utils.YMFLog#<clinit>");
    }

    public static String a(Object r1, String r2, String r3) {
        if (d == false) goto L7;
        return null;
    L7:
        if (g() == false) goto L11;
        String r4 = j(r1, r2, r3);
        i r5 = a;
        if (r5 == null) goto L11;
        r5.debug(o(), r4);
    L11:
        return r3;
    }

    public static void b(Object r1, String r2, String r3, Object... r4) {
        if (d == false) goto L6;
        return;
    L6:
        if (g() == false) goto L24;
        String r5 = j(r1, r2, String.format(r3, r4));     // Catch: NullPointerException -> L16 IllegalFormatException -> L18
        i r6 = a;     // Catch: NullPointerException -> L16 IllegalFormatException -> L18
        if (r6 == null) goto L11;
        r6.debug(o(), r5);     // Catch: NullPointerException -> L16 IllegalFormatException -> L18
    L11:
        if (h() == true) goto L13;
        return;
    L13:
        if (com.yy.videoplayer.utils.a.a() == false) goto L26;
        i(r5);     // Catch: NullPointerException -> L16 IllegalFormatException -> L18
    L27:
        return;
    L26:
        return;
    L16:
        e = e;
        String r7 = o();
        String r8 = "NullPointerException happened: ";
    L20:
        Log.e(r7, r8, e);
        return;
    L18:
        e = e;
        r7 = o();
        r8 = "IllegalFormatException happened: ";
        goto L20
    }

    public static void c(Object r0, String r1, String r2) {
        String r3 = j(r0, r1, r2);
        i r4 = a;
        if (r4 == null) goto L5;
        r4.error(o(), r3);
        return;
    L5:
        Log.e(o(), r3);
        i(r3);
    }

    public static void d(Object r1, String r2, String r3, Object... r4) {
        if (d == false) goto L17;
        return;
    L17:
        String r5 = j(r1, r2, String.format(r3, r4));     // Catch: NullPointerException -> L10 IllegalFormatException -> L12
        i r6 = a;     // Catch: NullPointerException -> L10 IllegalFormatException -> L12
        if (r6 == null) goto L8;
        r6.error(o(), r5);     // Catch: NullPointerException -> L10 IllegalFormatException -> L12
    L16:
        return;
    L8:
        Log.e(o(), r5);     // Catch: NullPointerException -> L10 IllegalFormatException -> L12
        i(r5);     // Catch: NullPointerException -> L10 IllegalFormatException -> L12
    L10:
        e = e;
        String r7 = o();
        String r8 = "NullPointerException happened: ";
    L14:
        Log.e(r7, r8, e);
        return;
    L12:
        e = e;
        r7 = o();
        r8 = "IllegalFormatException happened: ";
        goto L14
    }

    public static void e(Object r1, String r2, String r3) {
        if (d == false) goto L5;
        return;
    L5:
        String r4 = j(r1, r2, r3);
        i r5 = a;
        if (r5 == null) goto L8;
        r5.info(o(), r4);
        return;
    L8:
        Log.i(o(), r4);
        i(r4);
    }

    public static void f(Object r1, String r2, String r3, Object... r4) {
        if (d == false) goto L17;
        return;
    L17:
        String r5 = j(r1, r2, String.format(r3, r4));     // Catch: NullPointerException -> L10 IllegalFormatException -> L12
        i r6 = a;     // Catch: NullPointerException -> L10 IllegalFormatException -> L12
        if (r6 == null) goto L8;
        r6.info(o(), r5);     // Catch: NullPointerException -> L10 IllegalFormatException -> L12
    L16:
        return;
    L8:
        Log.i(o(), r5);     // Catch: NullPointerException -> L10 IllegalFormatException -> L12
        i(r5);     // Catch: NullPointerException -> L10 IllegalFormatException -> L12
    L10:
        e = e;
        String r7 = o();
        String r8 = "NullPointerException happened: ";
    L14:
        Log.e(r7, r8, e);
        return;
    L12:
        e = e;
        r7 = o();
        r8 = "IllegalFormatException happened: ";
        goto L14
    }

    private static boolean g() {
        return b;
    }

    private static boolean h() {
        return c;
    }

    private static void i(String r0) {
        r(r0);
    }

    private static String j(Object r3, String r4, String r5) {
        StringBuilder r0 = new StringBuilder();
        r0.append(Thread.currentThread().getId());     // Catch: Exception -> L8
        r0.append("/");     // Catch: Exception -> L8
        r0.append(r4);     // Catch: Exception -> L8
        if (r3 == null) goto L6;
        r0.append("[");     // Catch: Exception -> L8
        r0.append(k(r3));     // Catch: Exception -> L8
        r0.append("@");     // Catch: Exception -> L8
        r0.append(Integer.toHexString(System.identityHashCode(r3)));     // Catch: Exception -> L8
        r0.append("]");     // Catch: Exception -> L8
    L6:
        r0.append(r5);     // Catch: Exception -> L8
    L11:
        return r0.toString();
    L8:
        e = move-exception;
        r0.append(r5);
        r0.append(" Exception:");
        r0.append(e.getMessage());
        goto L11
    }

    private static String k(Object r1) {
        if ((r1 instanceof String) == false) goto L7;
        return (String) r1;
    L7:
        return r1.getClass().getSimpleName();
    }

    public static void l(Object r0) {
        a = (i) r0;
    }

    public static void m(String r0) {
        e = r0;
        j.f(r0);
    }

    public static String n(Throwable r2) {
        StringWriter r0 = new StringWriter();
        r2.printStackTrace(new PrintWriter(r0));
        return r0.toString();
    }

    private static String o() {
        return "YMFPlay";
    }

    public static void p(Object r1, String r2, String r3) {
        if (d == false) goto L5;
        return;
    L5:
        String r4 = j(r1, r2, r3);
        i r5 = a;
        if (r5 == null) goto L8;
        r5.warn(o(), r4);
        return;
    L8:
        Log.w(o(), r4);
    }

    public static void q(Object r1, String r2, String r3, Object... r4) {
        if (d == false) goto L17;
        return;
    L17:
        String r5 = j(r1, r2, String.format(r3, r4));     // Catch: NullPointerException -> L10 IllegalFormatException -> L12
        i r6 = a;     // Catch: NullPointerException -> L10 IllegalFormatException -> L12
        if (r6 == null) goto L8;
        r6.warn(o(), r5);     // Catch: NullPointerException -> L10 IllegalFormatException -> L12
    L16:
        return;
    L8:
        Log.w(o(), r5);     // Catch: NullPointerException -> L10 IllegalFormatException -> L12
    L10:
        e = e;
        String r7 = o();
        String r8 = "NullPointerException happened: ";
    L14:
        Log.e(r7, r8, e);
        return;
    L12:
        e = e;
        r7 = o();
        r8 = "IllegalFormatException happened: ";
        goto L14
    }

    private static void r(String r2) {
        if (d == false) goto L6;
        return;
    L6:
        if (e != null) goto L8;
        return;
    L8:
        f.execute(new a(r2));
    }
}
