package com.yy.sdk.crashreport;

import android.os.Process;
import java.io.File;
import java.io.FileOutputStream;

/* JADX INFO: loaded from: classes10.dex */
public class CrashHandler implements Thread.UncaughtExceptionHandler {
    private static a b;
    private static CrashHandler c;
    private static boolean d;
    private Thread.UncaughtExceptionHandler a;

    public interface a {
        void a(int r1, String r2, String r3, String r4);

        void b();

        void c(int r1, String r2, String r3);
    }

    static {
    }

    public CrashHandler(a r1) {
        b = r1;
        this.a = Thread.getDefaultUncaughtExceptionHandler();
        Thread.setDefaultUncaughtExceptionHandler(this);
    }

    protected static String a(int r4) {
        f.d("CrashHandler", "generateCrashLog#crashType=" + r4);     // Catch: Exception -> L12
        CrashInfo.CrashType r1 = CrashInfo.CrashType.valueOf(r4);     // Catch: Exception -> L12
        if (r1 != CrashInfo.CrashType.CrashTypeJava) goto L6;
    L10:
        k.a(r4);     // Catch: Exception -> L12
    L9:
        writeCrashInfo(31);     // Catch: Exception -> L12
    L15:
        return b.a();
    L6:
        if (r1 == CrashInfo.CrashType.CrashTypeJavaError) goto L10;
        k.a(r4);     // Catch: Exception -> L12
    L12:
        e = move-exception;
        f.c("CrashHandler", "generateCrashLog", e);
        goto L15
    }

    protected static String b(Throwable r4) {
        String r0 = i.t() + File.separator + i.n() + ".dmp";
        File r1 = new File(r0);
        FileOutputStream r2 = null;
    L15:
        e = e;
    L16:
        e.printStackTrace();     // Catch: Throwable -> L13
        com.yy.sdk.crashreport.util.b.a(r2);
    L18:
        return r0;
    L13:
        th = th;
    L19:
        com.yy.sdk.crashreport.util.b.a(r2);
        throw th;
    L4:
        if (r1.exists() == true) goto L6;
        r1.createNewFile();     // Catch: Throwable -> L13 Exception -> L15
    L6:
        String r5 = i.E(r4);     // Catch: Throwable -> L13 Exception -> L15
        FileOutputStream r3 = new FileOutputStream(r1);     // Catch: Throwable -> L13 Exception -> L15
        r3.write(r5.getBytes());     // Catch: Throwable -> L9 Exception -> L11
        com.yy.sdk.crashreport.util.b.a(r3);
        goto L18
    L11:
        e = e;
        r2 = r3;
    L9:
        th = th;
        r2 = r3;
        goto L19
    }

    protected static String c(String r4) {
        String r0 = i.t() + File.separator + i.n() + ".dmp";
        File r1 = new File(r0);
        FileOutputStream r2 = null;
    L13:
        th = th;
    L19:
        com.yy.sdk.crashreport.util.b.a(r2);
        throw th;
    L15:
        e = e;
    L16:
        e.printStackTrace();     // Catch: Throwable -> L13
        com.yy.sdk.crashreport.util.b.a(r2);
    L18:
        return r0;
    L4:
        if (r1.exists() == true) goto L6;
        r1.createNewFile();     // Catch: Throwable -> L13 Exception -> L15
    L6:
        FileOutputStream r3 = new FileOutputStream(r1);     // Catch: Throwable -> L13 Exception -> L15
        r3.write(r4.getBytes());     // Catch: Throwable -> L9 Exception -> L11
        com.yy.sdk.crashreport.util.b.a(r3);
        goto L18
    L11:
        e = e;
        r2 = r3;
    L9:
        th = th;
        r2 = r3;
        goto L19
    }

    protected static void crashFilterCallback(int r0) {
        i.U(r0);
        Thread.setDefaultUncaughtExceptionHandler(c.a);
        a r1 = b;
        if (r1 == null) goto L6;
        r1.b();
        return;
    }

    protected static void crashGenFinishCallback(int r2, String r3) {
        if (d == false) goto L5;
        return;
    L5:
        d = true;
        if (b == null) goto L9;
        String r0 = a(r2);
        b.c(r2, r3, r0);
        return;
    }

    protected static void crashGenSymbolFinishCallback(int r2, String r3, String r4) {
        if (d == false) goto L5;
        return;
    L5:
        d = true;
        if (b == null) goto L9;
        String r0 = a(r2);
        b.a(r2, r3, r4, r0);
        return;
    }

    public static void d(a r1) {
        if (c == null) goto L5;
        return;
    L5:
        c = new CrashHandler(r1);
    }

    public static CrashHandler e() {
        return c;
    }

    public static native String getCrashId();

    public static native void initNativeHandler(String r0);

    public static native void reset();

    public static native void testNativeCrash();

    public static native void uninitNativeHandler();

    public static native void writeCrashInfo(int r0);

    public static native void writeSysLog(String r0);

    protected void f(Throwable r2) {
        crashFilterCallback(Process.myTid());
        crashGenFinishCallback(0, b(r2));
    }

    @Override // java.lang.Thread.UncaughtExceptionHandler
    public void uncaughtException(Thread r2, Throwable r3) {
        i.W(r3);     // Catch: Exception -> L4
        d.n();     // Catch: Exception -> L4
        f(r3);     // Catch: Exception -> L4
    L6:
        Thread.UncaughtExceptionHandler r0 = this.a;
        if (r0 == null) goto L12;
        r0.uncaughtException(r2, r3);
        return;
    L12:
        return;
    L4:
        e = move-exception;
        e.printStackTrace();
        goto L6
    }
}
