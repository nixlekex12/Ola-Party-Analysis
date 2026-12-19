package com.yy.yylite.crash;

import com.yy.base.logger.m;
import com.yy.base.utils.r1;
import com.yy.base.utils.w1;
import java.io.File;
import java.io.IOException;
import java.io.PrintWriter;
import java.io.StringWriter;
import java.util.Calendar;

/* JADX INFO: loaded from: classes10.dex */
public class a implements Thread.UncaughtExceptionHandler {
    private Thread.UncaughtExceptionHandler a;
    private volatile boolean b;

    public a(Thread.UncaughtExceptionHandler r1, boolean r2) {
        this.a = r1;
        this.b = r2;
    }

    private void b(String r18, Throwable r19) {
        Calendar r8 = Calendar.getInstance();     // Catch: Throwable -> L5
        r8.setTimeInMillis(System.currentTimeMillis());     // Catch: Throwable -> L5
        String r9 = com.yy.base.utils.xml.a.a("yyyy-MM-dd kk:mm:ss.SSS").format(r8.getTime());     // Catch: Throwable -> L5
    L6:
        if (r9 != null) goto L41;
        r9 = "";
    L41:
        String r0 = com.yy.base.utils.filestorage.b.l().d(true, com.yy.base.env.b.a).getAbsolutePath();     // Catch: Exception -> L20
        File r12 = new File(r0, "uncaught_exception.txt");     // Catch: Exception -> L20
        if (r12.exists() == true) goto L13;
    L18:
        w1.T0(r12, ("\n\n" + r9 + " " + r18).getBytes(), true, true);     // Catch: Exception -> L20
    L23:
        if (this.b == false) goto L47;
        File r13 = new File(com.yy.base.utils.filestorage.b.l().b("crash_file"), "uncaught_exception.txt");
        if (r13.exists() == true) goto L27;
    L39:
        w1.T0(r13, ("\n\n" + r9 + " " + r18).getBytes(), true, true);     // Catch: IOException -> L34
        return;
    L34:
        e = move-exception;
        e.printStackTrace();
        return;
    L27:
        if (r13.length() <= 2097152) goto L39;
        r13.delete();     // Catch: Exception -> L30
        r13 = new File(com.yy.base.utils.filestorage.b.l().b("crash_file"), "uncaught_exception.txt");     // Catch: Exception -> L30
    L30:
        e = move-exception;
        m.d("CrashHandler", " delete" + e.toString(), new Object[0]);
        goto L39
    L47:
        return;
    L13:
        if (r12.length() <= 2097152) goto L18;
        r12.delete();     // Catch: Exception -> L16
        r12 = new File(r0, "uncaught_exception.txt");     // Catch: Exception -> L16
        goto L18
    L16:
        e = move-exception;
        m.d("CrashHandler", " delete" + e.toString(), new Object[0]);     // Catch: Exception -> L20
    L20:
        e = move-exception;
        m.e("CrashHandler", e);
    L5:
        m.d("CrashHandler", r18, new Object[0]);
        r9 = "";
        goto L6
    }

    public String a(Throwable r3) {
        StringWriter r0 = new StringWriter();
        PrintWriter r1 = new PrintWriter(r0);
        if (r3 == null) goto L5;
        r3.printStackTrace(r1);
    L5:
        String r4 = r0.toString();
        r1.close();
        return r4.trim();
    }

    @Override // java.lang.Thread.UncaughtExceptionHandler
    public void uncaughtException(Thread r5, Throwable r6) {
        m.d("CrashHandler", "uncaughtException", new Object[0]);
        CrashSdkHelper r0 = CrashSdkHelper.INSTANCE;
        if (r0.isHadInit() == true) goto L27;
        r0.initCrashSdk();
        r1.c(r6);
    L27:
        b(a(r6), r6);     // Catch: Exception -> L20
        if (com.yy.base.g.m.equals("com.yy.hiyo") == false) goto L16;
        if ((r6 instanceof OutOfMemoryError) == false) goto L16;
        if (r0.getCallBack() == null) goto L16;
        r0.getCallBack().b("OOM");     // Catch: Throwable -> L13
    L13:
        th = move-exception;
        m.e("CrashHandler", th);     // Catch: Exception -> L20
    L16:
        if (com.yy.base.g.f == false) goto L18;
        Thread.sleep(1500);     // Catch: Exception -> L20
    L21:
        Thread.UncaughtExceptionHandler r1 = this.a;
        if (r1 == null) goto L28;
        r1.uncaughtException(r5, r6);
        return;
    L28:
        return;
    L18:
        Thread.sleep(1000);     // Catch: Exception -> L20
    L20:
        m.e("CrashHandler", r6);
        goto L21
    }
}
