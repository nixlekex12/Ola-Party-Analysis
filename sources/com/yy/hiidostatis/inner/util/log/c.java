package com.yy.hiidostatis.inner.util.log;

import android.content.Context;
import android.os.Process;
import android.util.Log;
import com.huawei.hms.framework.network.grs.GrsBaseInfo;
import com.yy.hiidostatis.inner.util.n;
import java.io.File;
import java.io.FileInputStream;
import java.io.IOException;
import java.io.PrintWriter;
import java.io.StringWriter;
import java.util.Properties;

/* JADX INFO: loaded from: classes5.dex */
public class c {
    private static String a = "HdLog";
    private static String b;
    private static b c;
    private static volatile boolean d;
    private static boolean e;
    private static boolean f;

    static {
        b = String.format("[%s]", new Object[]{"HdLog"});
        d = false;
        e = false;
        f = false;
    }

    public c() {
    }

    public static void A(String r1, int r2) {
        b r0 = c;     // Catch: Throwable -> L6
        if (r0 == null) goto L9;
        r0.b(r2, f(r2, r1));     // Catch: Throwable -> L6
        return;
    L9:
        return;
    }

    public static void a(String r4, Object... r5) {
        if (p() == true) goto L12;
        return;
    L12:
    L9:
        th = move-exception;
        Log.e(k(), "Log.brief exception=" + th);
        return;
    L6:
        if (t() == false) goto L14;
        String.format("%s %s", new Object[]{j(), i(null, r4, r5)});     // Catch: Throwable -> L9
        return;
    }

    public static void b(Object r4, String r5, Object... r6) {
        if (p() == true) goto L12;
        return;
    L12:
    L9:
        th = move-exception;
        Log.e(k(), "Log.debug exception=" + th);
        return;
    L6:
        if (t() == false) goto L14;
        String r7 = String.format("%s %s", new Object[]{j(), i(r4, r5, r6)});     // Catch: Throwable -> L9
        Log.i(k(), r7);     // Catch: Throwable -> L9
        A(r7, 1);     // Catch: Throwable -> L9
        return;
    }

    public static void c(Object r4, String r5, Object... r6) {
        if (p() == true) goto L10;
        return;
    L10:
        String r7 = e(String.format("%s %s", new Object[]{j(), i(r4, r5, r6)}), r6);     // Catch: Throwable -> L7
        Log.e(k(), r7);     // Catch: Throwable -> L7
        A(r7, 4);     // Catch: Throwable -> L7
        return;
    L7:
        th = move-exception;
        Log.e(k(), "Log.error exception=" + th);
    }

    public static void d(Object r4, String r5, Object... r6) {
        if (p() == true) goto L10;
        return;
    L10:
        String r7 = e(String.format("%s %s", new Object[]{j(), i(r4, r5, r6)}), r6);     // Catch: Throwable -> L7
        Log.e(k(), r7);     // Catch: Throwable -> L7
        A(r7, 4);     // Catch: Throwable -> L7
        return;
    L7:
        th = move-exception;
        Log.e(k(), "Log.error exception=" + th);
    }

    private static String e(String r1, Object... r2) {
        if (r2.length > 0) goto L5;
        return r1;
    L5:
        if ((r2[r2.length - 1] instanceof Throwable) == true) goto L7;
        return r1;
    L7:
        return q(r1, (Throwable) r2[r2.length - 1]);
    }

    private static String f(int r3, String r4) {
        return String.format("%s\t%8s\t%s\t%s", new Object[]{k(), l(r3), n.f("yyyy-MM-dd HH:mm:ss", System.currentTimeMillis()), r4});
    }

    private static String g() {
        return Thread.currentThread().getStackTrace()[5].getFileName();
    }

    private static int h() {
        return Thread.currentThread().getStackTrace()[5].getLineNumber();
    }

    private static String i(Object r1, String r2, Object... r3) {
        String r4 = n.g(r2, r3);
        int r5 = h();
        return r(r1, g(), r5, r4);
    }

    protected static String j() {
        return b;
    }

    public static String k() {
        return a;
    }

    private static String l(int r1) {
        if (r1 != 1) goto L5;
        return "DEBUG";
    L5:
        if (r1 != 2) goto L7;
        return "INFO";
    L7:
        if (r1 != 3) goto L9;
        return "WARN";
    L9:
        if (r1 == 4) goto L11;
        return GrsBaseInfo.CountryCodeSource.UNKNOWN;
    L11:
        return "ERROR";
    }

    public static void m(Object r5, String r6, Object... r7) {
        if (p() == true) goto L10;
        return;
    L10:
        String r8 = String.format("%s %s", new Object[]{j(), i(r5, r6, r7)});     // Catch: Throwable -> L7
        Log.i(k(), r8);     // Catch: Throwable -> L7
        A(r8, 2);     // Catch: Throwable -> L7
        return;
    L7:
        th = move-exception;
        Log.e(k(), "Log.info exception=" + th);
    }

    public static void n(Object r5, String r6, Object... r7) {
        if (p() == true) goto L10;
        return;
    L10:
        String r8 = String.format("%s %s", new Object[]{j(), i(r5, r6, r7)});     // Catch: Throwable -> L7
        Log.i(k(), r8);     // Catch: Throwable -> L7
        A(r8, 2);     // Catch: Throwable -> L7
        return;
    L7:
        th = move-exception;
        Log.e(k(), "Log.info exception=" + th);
    }

    public static void o(Context r7) {
        FileInputStream r3 = null;
        StringBuffer r4 = new StringBuffer();     // Catch: Throwable -> L14
        if (r7.getExternalCacheDir() != null) goto L6;
        return;
    L6:
        r4.append(r7.getExternalFilesDir(null).getAbsolutePath());     // Catch: Throwable -> L14
        r4.append(File.separator);     // Catch: Throwable -> L14
        r4.append("hdconfig.txt");     // Catch: Throwable -> L14
        String r8 = r4.toString();     // Catch: Throwable -> L14
        r4.setLength(0);     // Catch: Throwable -> L14
        File r5 = new File(r8);     // Catch: Throwable -> L14
        if (r5.exists() == true) goto L10;
        n(c.class, "initLogConfig is empty", new Object[0]);     // Catch: Throwable -> L14
        return;
    L10:
        Properties r9 = new Properties();     // Catch: Throwable -> L14
        FileInputStream r6 = new FileInputStream(r5);     // Catch: Throwable -> L14
        r9.load(r6);     // Catch: Throwable -> L13
        e = Boolean.parseBoolean(r9.getProperty("isDebug"));     // Catch: Throwable -> L13
        f = Boolean.parseBoolean(r9.getProperty("isLogOn"));     // Catch: Throwable -> L13
        n(c.class, "initLogConfig,mIsDebugSdConfig=%b,mIsLogOnSdConfig=%b", new Object[]{Boolean.valueOf(e), Boolean.valueOf(f)});     // Catch: Throwable -> L13
        r6.close();     // Catch: IOException -> L18
    L24:
        return;
    L13:
        r3 = r6;
    L15:
        if (r3 == null) goto L28;
        r3.close();     // Catch: IOException -> L18
        goto L24
    L28:
        return;
    L18:
        e = move-exception;
        Log.e("L", "", e);
    }

    public static boolean p() {
        if (d == false) goto L5;
    L8:
        return true;
    L5:
        if (f == true) goto L8;
        return false;
    }

    private static String q(String r2, Throwable r3) {
        StringWriter r0 = new StringWriter();
        r0.write(r2);
        r0.write("\n");
        PrintWriter r4 = new PrintWriter(r0);
        r3.printStackTrace(r4);
        String r5 = r0.toString();
        r4.close();     // Catch: IOException -> L5
        r0.close();     // Catch: IOException -> L5
    L7:
        return r5;
    L5:
        e = move-exception;
        Log.e("L", "", e);
        goto L7
    }

    private static String r(Object r3, String r4, int r5, String r6) {
        StringBuilder r0 = new StringBuilder();
        r0.append(r6);
        r0.append("(P:");
        r0.append(Process.myPid());
        r0.append(")");
        r0.append("(T:");
        r0.append(Thread.currentThread().getId());
        r0.append(")");
        r0.append("(C:");
        r0.append(s(r3));
        r0.append(")");
        r0.append("at (");
        r0.append(r4);
        r0.append(":");
        r0.append(r5);
        r0.append(")");
        String r7 = r0.toString();
        r0.setLength(0);
        return r7;
    }

    private static String s(Object r1) {
        if (r1 != null) goto L6;
        return "";
    L6:
        if ((r1 instanceof String) == false) goto L10;
        return (String) r1;
    L10:
        return r1.getClass().getSimpleName();
    }

    public static boolean t() {
        if (e == true) goto L10;
        b r0 = c;
        if (r0 != null) goto L7;
    L9:
        return false;
    L7:
        if (r0.a() == false) goto L9;
    L10:
        return true;
    }

    public static void u(boolean r0) {
        d = r0;
    }

    public static void v(b r0) {
        c = r0;
    }

    public static void w(String r2) {
        if (r2 == null) goto L5;
        a = r2;
        b = String.format("[%s]", new Object[]{r2});
        return;
    }

    public static void x(Object r4, String r5, Object... r6) {
        if (p() == true) goto L12;
        return;
    L12:
    L9:
        th = move-exception;
        Log.e(k(), "Log.verbose exception=" + th);
        return;
    L6:
        if (t() == false) goto L14;
        String.format("%s %s", new Object[]{j(), i(r4, r5, r6)});     // Catch: Throwable -> L9
        return;
    }

    public static void y(Object r4, String r5, Object... r6) {
        if (p() == true) goto L10;
        return;
    L10:
        String r7 = String.format("%s %s", new Object[]{j(), i(r4, r5, r6)});     // Catch: Throwable -> L7
        Log.w(k(), r7);     // Catch: Throwable -> L7
        A(r7, 3);     // Catch: Throwable -> L7
        return;
    L7:
        th = move-exception;
        Log.e(k(), "Log.warn exception=" + th);
    }

    public static void z(Object r4, String r5, Object... r6) {
        if (p() == true) goto L10;
        return;
    L10:
        String r7 = String.format("%s %s", new Object[]{j(), i(r4, r5, r6)});     // Catch: Throwable -> L7
        Log.w(k(), r7);     // Catch: Throwable -> L7
        A(r7, 3);     // Catch: Throwable -> L7
        return;
    L7:
        th = move-exception;
        Log.e(k(), "Log.warn exception=" + th);
    }
}
