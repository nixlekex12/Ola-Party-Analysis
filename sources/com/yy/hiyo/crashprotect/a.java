package com.yy.hiyo.crashprotect;

import android.os.Looper;
import android.util.Log;
import com.yy.base.g;
import com.yy.base.logger.m;
import com.yy.base.taskexecutor.u;
import com.yy.base.utils.d1;
import com.yy.base.utils.p1;
import com.yy.base.utils.r1;

/* JADX INFO: loaded from: classes5.dex */
public class a {
    private static volatile boolean a = false;
    public static volatile int b = 0;
    private static Thread.UncaughtExceptionHandler c = null;
    private static Throwable d = null;
    private static boolean e = false;
    private static boolean f = true;

    /* JADX INFO: renamed from: com.yy.hiyo.crashprotect.a$a, reason: collision with other inner class name */
    class C1802a implements Thread.UncaughtExceptionHandler {
        C1802a() {
        }

        @Override // java.lang.Thread.UncaughtExceptionHandler
        public void uncaughtException(Thread r2, Throwable r3) {
            Throwable r0 = r1.a(r3);
            if (r0 == null) goto L6;
            r3 = r0;
        L6:
            a.a(r2, r3);
        }
    }

    class b implements Runnable {
        b() {
        }

        @Override // java.lang.Runnable
        public void run() {
            if (g.r == false) goto L6;
            return;
        L6:
            if (a.b() == null) goto L9;
            a.c("timeout!");
            r1.c(a.b());
            return;
        }
    }

    class c implements Runnable {
        final /* synthetic */ Throwable a;

        c(Throwable r1) {
            this.a = r1;
        }

        @Override // java.lang.Runnable
        public void run() {
            com.yy.hiyo.crashprotect.c.e(this.a, a.d());
        }
    }

    static {
    }

    static /* synthetic */ void a(Thread r0, Throwable r1) {
        f(r0, r1);
    }

    static /* synthetic */ Throwable b() {
        return d;
    }

    static /* synthetic */ void c(String r0) {
        j(r0);
    }

    static /* synthetic */ boolean d() {
        return e;
    }

    public static void e() {
        Throwable r0 = d;
        if (r0 == null) goto L6;
        u.X(new c(r0), 3000);
        f = false;
        d = null;
        return;
    }

    private static void f(Thread r1, Throwable r2) {
        if (r1 != Looper.getMainLooper().getThread()) goto L8;
        if (m(r2, true) == false) goto L11;
        k(r2);
        l(r2);
        return;
    L11:
        c.uncaughtException(r1, r2);
        return;
    L8:
        if (m(r2, false) == false) goto L11;
        k(r2);
    }

    private static boolean g(Throwable r4) {
        if (r4 != null) goto L6;
        return false;
    L6:
        if (b <= 10) goto L8;
        return false;
    L8:
        String r1 = r4.getMessage();
        if (p1.E(r1) == false) goto L14;
        if (r4.getCause() == null) goto L14;
        r1 = r4.getCause().getMessage();
    L14:
        if (p1.E(r1) == false) goto L17;
        return false;
    L17:
        if (r1.contains("Using WebView from more than one process at once with the same data directory") == true) goto L33;
        if ((r4 instanceof RuntimeException) == false) goto L24;
        if (r1.contains("at org.chromium.android_webview.AwBrowserProcess.b(PG:11)") == true) goto L33;
    L24:
        if (r1.contains("android.app.RemoteServiceException") == false) goto L29;
        if (r1.contains("Bad notification posted from package") == false) goto L29;
        return true;
    L29:
        if (com.yy.hiyo.crashprotect.c.h(r4, r1) == false) goto L31;
        return true;
    L31:
        return false;
    L33:
        if (d1.q() == false) goto L35;
        d1.u("adnotusemultiprocess", true);
    L35:
        return true;
    }

    public static synchronized void h() {
        monitor-enter(a.class);
        i();     // Catch: Throwable -> L7
        monitor-exit(a.class);
        return;
    L7:
        th = move-exception;
        throw th;
    }

    private static void i() {
        if (a == false) goto L6;
        return;
    L6:
        if (g.f == true) goto L13;
        if (d1.q() == false) goto L13;
        if (d1.g("crashprotectswitch", true) == true) goto L13;
        return;
    L13:
        if (com.yy.base.utils.g.e() == false) goto L15;
        return;
    L15:
        j("init!");
        a = true;
        c = Thread.getDefaultUncaughtExceptionHandler();
        Thread.setDefaultUncaughtExceptionHandler(new C1802a());
    }

    private static void j(String r2) {
        m.d("CrashPreProtecter", r2, new Object[0]);
        Log.e("CrashPreProtecter", r2);
    }

    private static void k(Throwable r1) {
        m.e("CrashPreProtecter", r1);
    }

    private static void l(Throwable r2) {
        b++;
        Looper.loop();     // Catch: Throwable -> L5
        return;
    L5:
        th = move-exception;
        if (m(th, true) == false) goto L10;
        l(r2);
        return;
    L10:
        if (c == null) goto L15;
        if (th == r2) goto L14;
        if (r2 == null) goto L14;
        th.addSuppressed(r2);
    L14:
        c.uncaughtException(Looper.getMainLooper().getThread(), th);
        return;
    L15:
        if (th == r2) goto L18;
        if (r2 == null) goto L18;
        th.addSuppressed(r2);
    L18:
        r1.c(th);
    }

    public static boolean m(Throwable r4, boolean r5) {
        if (r4 != null) goto L6;
        return false;
    L6:
        if (g(r4) == false) goto L9;
        return true;
    L9:
        if (b <= 3) goto L11;
    L20:
        return false;
    L11:
        if (f == false) goto L20;
        if (g.r == false) goto L17;
        return false;
    L17:
        if (d != null) goto L19;
        d = r4;
        e = r5;
        u.X(new b(), 15000);
    L19:
        return true;
    }
}
