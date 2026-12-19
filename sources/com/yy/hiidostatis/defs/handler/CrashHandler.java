package com.yy.hiidostatis.defs.handler;

import android.content.Context;
import com.yy.hiidostatis.defs.interf.c;
import com.yy.hiidostatis.defs.interf.d;
import com.yy.hiidostatis.inner.util.l;
import java.io.BufferedReader;
import java.io.File;
import java.io.InputStreamReader;
import java.io.PrintStream;
import java.io.PrintWriter;
import java.io.StringWriter;
import java.util.UUID;
import okio.Segment;

/* JADX INFO: loaded from: classes5.dex */
public class CrashHandler implements Thread.UncaughtExceptionHandler {
    private static Context mContext;
    private static Thread.UncaughtExceptionHandler mDefaultHandler;
    private static b mOnHandlerListener;
    private static c mOnStatisListener;
    private static d mStatisAPI;

    class a extends Thread {
        final /* synthetic */ Throwable a;
        final /* synthetic */ CrashHandler b;

        a(CrashHandler r1, Throwable r2) {
            this.b = r1;
            this.a = r2;
            super("\u200bcom.yy.hiidostatis.defs.handler.CrashHandler$1");
        }

        @Override // java.lang.Thread, java.lang.Runnable
        public void run() {
            CrashHandler.access$100().j(CrashHandler.access$000().a(), this.a);
        }
    }

    public interface b {
        void a(int r1, String r2, String r3);
    }

    public CrashHandler(Context r1, d r2, c r3, b r4) {
        mContext = r1;
        mStatisAPI = r2;
        mOnStatisListener = r3;
        mOnHandlerListener = r4;
    }

    static /* synthetic */ c access$000() {
        return mOnStatisListener;
    }

    static /* synthetic */ d access$100() {
        return mStatisAPI;
    }

    public static void crashCallBack(int r5, String r6) {
        Object[] r2 = new Object[1];
        if (r5 != 1) goto L5;
        String r3 = "java";
    L6:
        r2[0] = r3;
        com.yy.hiidostatis.inner.util.log.c.z(CrashHandler.class, "%s crash occur.", r2);
        String r0 = r6.replace(".dmp", ".log");
        com.yy.hiidostatis.inner.util.log.c.a("crashCallBack,dmpFilePath=%s,logFilePath=%s", new Object[]{r6, r0});
        com.yy.hiidostatis.inner.util.d.c(r0, generateCrashLog());
        b r1 = mOnHandlerListener;
        if (r1 == null) goto L10;
        r1.a(r5, r6, r0);
        return;
    L10:
        return;
    L5:
        r3 = "native";
        goto L6
    }

    private void dealJavaException(Throwable r3) {
        String r0 = getDmpPath() + File.separator + "J-" + UUID.randomUUID().toString() + ".dmp";
        com.yy.hiidostatis.inner.util.d.c(r0, getStackTrace(r3));
        crashCallBack(1, r0);
    }

    private static String generateCrashLog() {
        StringBuffer r0 = new StringBuffer();     // Catch: Throwable -> L11
        r0.append("LOGCAT STACK:\n");     // Catch: Throwable -> L11
        BufferedReader r1 = new BufferedReader(new InputStreamReader(Runtime.getRuntime().exec(new String[]{"logcat", "-v", "threadtime", "-t", "500", "-d", "*:V"}).getInputStream()), Segment.SHARE_MINIMUM);     // Catch: Throwable -> L11
    L3:
        String r2 = r1.readLine();     // Catch: Throwable -> L11
        if (r2 == null) goto L9;
        if (r2.contains(com.yy.hiidostatis.inner.util.log.c.k()) == true) goto L3;
        r0.append(r2);     // Catch: Throwable -> L11
        r0.append("\n");     // Catch: Throwable -> L11
        goto L3
    L9:
        r1.close();     // Catch: Throwable -> L11
        return r0.toString();
    L11:
        return null;
    }

    private static String getCurrentStack() {
        StringBuilder r0 = new StringBuilder();
        StackTraceElement[] r1 = new Throwable("").getStackTrace();
        int r2 = r1.length;
        int r3 = 0;
    L3:
        if (r3 >= r2) goto L6;
        r0.append(r1[r3].toString());
        r0.append("\n");
        r3 = r3 + 1;
        goto L3
    L6:
        return r0.toString();
    }

    private static String getStackTrace(Throwable r2) {
        StringWriter r0 = new StringWriter();
        r2.printStackTrace(new PrintWriter(r0));
        return r0.toString();
    }

    private void handleException(Throwable r2) {
        a r0 = new a(this, r2);
        l.d().a(r0);
    }

    public static void testJavaCrash() {
        PrintStream r1 = System.out;
        r1.println(10 / 0);
    }

    public String getDmpPath() {
        String r0 = mContext.getFilesDir().getAbsolutePath() + File.separator + "hdsdkDump";
        File r1 = new File(r0);
        if (r1.exists() == true) goto L5;
        r1.mkdirs();
    L5:
        return r0;
    }

    public void init() {
        Thread.UncaughtExceptionHandler r0 = Thread.getDefaultUncaughtExceptionHandler();
        mDefaultHandler = r0;
        if (r0 == null) goto L5;
        String r1 = r0.getClass().getSimpleName();
    L6:
        com.yy.hiidostatis.inner.util.log.c.b(this, "old DefaultUncaughtExceptionHandler is %s,new DefaultUncaughtExceptionHandler is %s", new Object[]{r1, getClass().getSimpleName()});
        Thread.setDefaultUncaughtExceptionHandler(this);
        com.yy.hiidostatis.inner.util.log.c.n(this, "init java crash handler", new Object[0]);
        return;
    L5:
        r1 = "null";
        goto L6
    }

    @Override // java.lang.Thread.UncaughtExceptionHandler
    public void uncaughtException(Thread r4, Throwable r5) {
        handleException(r5);     // Catch: Throwable -> L4
        Thread.sleep(800);     // Catch: Throwable -> L4
    L6:
        Thread.UncaughtExceptionHandler r0 = mDefaultHandler;
        if (r0 == null) goto L12;
        r0.uncaughtException(r4, r5);
        return;
    L12:
        return;
    L4:
        th = move-exception;
        com.yy.hiidostatis.inner.util.log.c.c(this, "deal crash uncaughtException happen another exception=%s", new Object[]{th});
        goto L6
    }
}
