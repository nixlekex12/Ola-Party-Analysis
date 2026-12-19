package com.yy.hago.xlog;

import android.annotation.SuppressLint;
import android.content.Context;
import android.text.TextUtils;
import android.util.Log;
import androidx.annotation.NonNull;
import com.yy.base.logger.m;
import java.io.File;
import java.util.ArrayList;
import java.util.List;
import tv.athena.klog.api.IKLogFlush;
import tv.athena.klog.api.ILogConfig;
import tv.athena.klog.api.ILogService;
import tv.athena.klog.api.LogLevel;

/* JADX INFO: loaded from: classes5.dex */
@SuppressLint({"LogUsage"})
public class g {
    private static c a;
    private static final int b = 0;
    private static String c;
    private static ILogConfig d;
    private static volatile boolean e;
    private static int f;
    private static int g;

    class a implements b {
        final /* synthetic */ long a;
        final /* synthetic */ b b;

        /* JADX INFO: renamed from: com.yy.hago.xlog.g$a$a, reason: collision with other inner class name */
        class C1009a implements IKLogFlush {
            final /* synthetic */ a a;

            C1009a(a r1) {
                this.a = r1;
            }

            @Override // tv.athena.klog.api.IKLogFlush
            public void callback(boolean r6) {
                m.l("KLogUtils", "KLogUtils.flush cost time: %s", new Object[]{Long.valueOf(System.currentTimeMillis() - this.a.a)});
                this.a.b.a(r6);
            }
        }

        a(long r1, b r3) {
            this.a = r1;
            this.b = r3;
        }

        @Override // com.yy.hago.xlog.b
        public void a(boolean r4) {
            g.c().f("KLogUtils", "LogHandlerThread flush end!!, start flush", new Object[0]);
            ((ILogService) tv.athena.core.axis.a.a.a(ILogService.class)).flush(new C1009a(this));
        }
    }

    static {
        a = new com.yy.hago.xlog.a();
        if (com.yy.base.a.b == false) goto L5;
        int r0 = 6;
    L6:
        b = r0;
        e = false;
        f = LogLevel.INSTANCE.getLEVEL_DEBUG();
        g = 1;
        return;
    L5:
        r0 = 2;
        goto L6
    }

    public static void A(String r2, String r3, Object... r4) {
        if (g != 1) goto L5;
    L9:
        Log.w(r2, k(r3, r4));
        if (e == true) goto L13;
        Log.w("KLogUtils", "KLogUtils is not initialized");
        return;
    L13:
        return;
    L5:
        if (e == false) goto L9;
        a.b(r2, r3, r4);
    }

    public static /* synthetic */ Boolean a(File r0) {
        return w(r0);
    }

    public static /* synthetic */ Boolean b(String r0, String r1, File r2) {
        return v(r0, r1, r2);
    }

    static /* bridge */ /* synthetic */ c c() {
        return a;
    }

    public static void d(String r2, String r3, Object... r4) {
        if (g == 1) goto L10;
        if (e == false) goto L10;
        a.d(r2, r3, r4);
        return;
    L10:
        if (e == true) goto L13;
        Log.w("KLogUtils", "KLogUtils is not initialized");
        return;
    }

    public static void e(String r2, String r3, Throwable r4, Object... r5) {
        if (g != 1) goto L5;
    L9:
        Log.e(r2, k(r3, r5), r4);
        if (e == true) goto L13;
        Log.w("KLogUtils", "KLogUtils is not initialized");
        return;
    L13:
        return;
    L5:
        if (e == false) goto L9;
        a.e(r2, r3, r4, r5);
    }

    public static void f(String r2, String r3, Object... r4) {
        if (g != 1) goto L5;
    L9:
        Log.e(r2, k(r3, r4));
        if (e == true) goto L13;
        Log.w("KLogUtils", "KLogUtils is not initialized");
        return;
    L13:
        return;
    L5:
        if (e == false) goto L9;
        a.c(r2, r3, r4);
    }

    public static void g() {
        if (u() == true) goto L10;
        return;
    L10:
        tv.athena.core.axis.a.C2840a r1 = tv.athena.core.axis.a.a;     // Catch: Throwable -> L9
        if (r1.a(ILogService.class) == null) goto L12;
        a.f("KLogUtils", "start flush", new Object[0]);     // Catch: Throwable -> L9
        ((ILogService) r1.a(ILogService.class)).flush();     // Catch: Throwable -> L9
        return;
    L12:
        return;
    }

    public static boolean h(@NonNull b r1) {
        return i(r1, false);
    }

    public static boolean i(@NonNull b r4, boolean r5) {
        if (u() == true) goto L6;
        r4.a(false);
        return false;
    L6:
        com.yy.base.logger.memorycachelog.b.b(r5);
        if (tv.athena.core.axis.a.a.a(ILogService.class) == null) goto L12;
        long r2 = System.currentTimeMillis();     // Catch: Throwable -> L14
        com.yy.base.logger.e.c().b(new a(r2, r4));     // Catch: Throwable -> L14
        return true;
    L12:
        r4.a(false);
        return false;
    }

    public static void j() {
        if (u() == true) goto L10;
        return;
    L10:
        ILogService r0 = (ILogService) tv.athena.core.axis.a.a.a(ILogService.class);     // Catch: Throwable -> L9
        if (r0 == null) goto L12;
        a.f("KLogUtils", "start flush sync", new Object[0]);     // Catch: Throwable -> L9
        r0.flushBlocking(3000);     // Catch: Throwable -> L9
        return;
    L12:
        return;
    }

    private static String k(String r0, Object... r1) {
        return String.format(r0, r1);
    L7:
        return r0;
    }

    private static int l(boolean r0) {
        if (r0 == true) goto L6;
        return LogLevel.INSTANCE.getLEVEL_INFO();
    L6:
        return LogLevel.INSTANCE.getLEVEL_VERBOSE();
    }

    public static int m() {
        return f;
    }

    public static File[] n() {
        if (u() == true) goto L5;
    L10:
        return null;
    L5:
        if ((a instanceof d) == false) goto L10;
        tv.athena.core.axis.a.C2840a r1 = tv.athena.core.axis.a.a;
        if (r1.a(ILogService.class) == null) goto L10;
        return ((ILogService) r1.a(ILogService.class)).fileLogList(c);
    }

    public static File[] o(final String r6) {
        if (u() == true) goto L5;
    L13:
        return null;
    L5:
        if ((a instanceof d) == false) goto L13;
        tv.athena.core.axis.a.C2840a r2 = tv.athena.core.axis.a.a;
        if (r2.a(ILogService.class) == null) goto L13;
        boolean r4 = r6.contains(":");     // Catch: Exception -> L14
        final String r5 = r6.replace(":", ".");     // Catch: Exception -> L14
        if (r4 == false) goto L11;
        r6 = r6.split(":")[0];     // Catch: Exception -> L14
    L11:
        return ((ILogService) r2.a(ILogService.class)).fileLogList(new e(r5, r6));
    }

    public static File[] p() {
        if (u() == true) goto L5;
    L10:
        return null;
    L5:
        if ((a instanceof d) == false) goto L10;
        tv.athena.core.axis.a.C2840a r1 = tv.athena.core.axis.a.a;
        if (r1.a(ILogService.class) == null) goto L10;
        return ((ILogService) r1.a(ILogService.class)).fileLogList(new f());
    }

    public static List<String> q() {
        if (u() == true) goto L5;
        return null;
    L5:
        if ((a instanceof d) == false) goto L24;
        tv.athena.core.axis.a.C2840a r1 = tv.athena.core.axis.a.a;
        if (r1.a(ILogService.class) == null) goto L25;
        File[] r0 = ((ILogService) r1.a(ILogService.class)).fileLogList(c);
        ArrayList r2 = new ArrayList();
        if (r0 != null) goto L11;
    L19:
        return r2;
    L11:
        if (r0.length <= 0) goto L19;
        int r3 = 0;
    L14:
        if (r3 >= r0.length) goto L19;
        r2.add(r0[r3].getPath());
        if (r2.size() >= b) goto L19;
        r3 = r3 + 1;
        goto L14
    L25:
        return null;
    L24:
        return null;
    }

    public static void r(String r2, String r3, Object... r4) {
        if (g != 1) goto L5;
    L9:
        Log.i(r2, k(r3, r4));
        if (e == true) goto L13;
        Log.w("KLogUtils", "KLogUtils is not initialized");
        return;
    L13:
        return;
    L5:
        if (e == false) goto L9;
        a.f(r2, r3, r4);
    }

    public static void s(Context r5, String r6, String r7, boolean r8, String r9) {
        if (e == false) goto L8;
        String r10 = "KLog isInitialized ";
    L5:
        Log.i("KLogUtils", r10);
        return;
    L8:
        if (TextUtils.isEmpty(r6) == false) goto L10;
    L22:
        g = 1;
        r10 = "packageName or processName is empty";
        goto L5
    L10:
        if (TextUtils.isEmpty(r7) == true) goto L22;
        g = 0;
        e = true;
        c = r7;
        Log.i("KLogUtils", "mProcessName: " + r7 + " packageName: " + r6 + " isDebug: " + String.valueOf(r8) + " logPath: " + r9);
        tv.athena.util.g.g.a(r5).f(c).e(r6).d(r6.equals(r7)).c(r8);
        tv.athena.core.axis.a.C2840a r11 = tv.athena.core.axis.a.a;
        if (r11.a(ILogService.class) != null) goto L15;
        return;
    L15:
        if (((ILogService) r11.a(ILogService.class)).config() == null) goto L24;
        d = ((ILogService) r11.a(ILogService.class)).config();
        f = l(r8);
        if (r8 == false) goto L19;
        long r12 = 104857600;
    L20:
        d.setPriority(0).singleLogMaxSize(1048576);
        d.processTag(r6).logLevel(f).logCacheMaxSiz(r12).logPath(r9).isCrypt(false).apply();
        a = new d();
        Log.i("KLogUtils", "create KLogImpl");
        return;
    L19:
        r12 = 52428800;
        goto L20
    }

    public static void t(Context r2, String r3, String r4, boolean r5, String r6) {
        if (e == false) goto L8;
        String r7 = "KLog isInitialized ";
    L5:
        Log.i("KLogUtils", r7);
        return;
    L8:
        if (r3.equals(r4) == true) goto L10;
        g = 1;
        r7 = "is not mainProcess";
        goto L5
    L10:
        s(r2, r3, r4, r5, r6);
    }

    public static boolean u() {
        return e;
    }

    private static /* synthetic */ Boolean v(String r4, String r5, File r6) {
        String r7 = r6.getName();
        String[] r0 = r7.split("__");
        boolean r2 = false;
        if (r0.length <= 1) goto L5;
        boolean r8 = r4.equals(r0[1].replace("-", ".").split("_")[0]);
    L6:
        if (r8 == false) goto L13;
        if (r7.endsWith(".txt") == false) goto L10;
    L11:
        r2 = true;
        goto L13
    L10:
        if (r7.endsWith(".zip") == true) goto L11;
    L13:
        return Boolean.valueOf(r2);
    L5:
        r8 = r0[0].startsWith(r5);
        goto L6
    }

    private static /* synthetic */ Boolean w(File r0) {
        return Boolean.TRUE;
    }

    public static void x(long r1) {
        ILogConfig r0 = d;
        if (r0 == null) goto L6;
        r0.logCacheMaxSiz(r1);
        return;
    }

    public static void y(int r1) {
        if (u() == true) goto L6;
        return;
    L6:
        if (d != null) goto L8;
        return;
    L8:
        if (r1 >= LogLevel.INSTANCE.getLEVEL_VERBOSE()) goto L11;
        return;
    L11:
        if (r1 != f) goto L13;
        return;
    L13:
        f = r1;
        d.logLevel(r1).apply();
    }

    public static void z(String r2, String r3, Object... r4) {
        if (g == 1) goto L10;
        if (e == false) goto L10;
        a.a(r2, r3, r4);
        return;
    L10:
        if (e == true) goto L13;
        Log.w("KLogUtils", "KLogUtils is not initialized");
        return;
    }
}
