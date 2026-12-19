package com.yy.hiyo.crashprotect;

import android.os.Looper;
import android.util.Log;

/* JADX INFO: loaded from: classes5.dex */
public class d {
    private static volatile boolean a = false;
    private static volatile int b = 0;
    private static Thread.UncaughtExceptionHandler c = null;
    private static boolean d = true;

    class a implements Thread.UncaughtExceptionHandler {
        a() {
        }

        @Override // java.lang.Thread.UncaughtExceptionHandler
        public void uncaughtException(Thread r3, Throwable r4) {
            if (r3 != Looper.getMainLooper().getThread()) goto L8;
            if (d.a(r4, true) == false) goto L11;
            Log.e("PushCrashProtecter", "catch: ", r4);
            d.b();
            return;
        L11:
            d.c().uncaughtException(r3, r4);
            return;
        L8:
            if (d.a(r4, false) == false) goto L11;
            Log.e("PushCrashProtecter", "catch:", r4);
        }
    }

    static {
    }

    static /* synthetic */ boolean a(Throwable r0, boolean r1) {
        return h(r0, r1);
    }

    static /* synthetic */ void b() {
        g();
    }

    static /* synthetic */ Thread.UncaughtExceptionHandler c() {
        return c;
    }

    private static boolean d(Throwable r4) {
        if (r4 != null) goto L5;
        return false;
    L5:
        String r1 = r4.getMessage();
        if (r1 != null) goto L8;
    L24:
        return false;
    L8:
        if (r1.isEmpty() == true) goto L24;
        if (r1.contains("Using WebView from more than one process at once with the same data directory") == false) goto L13;
    L23:
        return true;
    L13:
        if ((r4 instanceof RuntimeException) == false) goto L18;
        if (r1.contains("at org.chromium.android_webview.AwBrowserProcess.b(PG:11)") == true) goto L23;
    L18:
        if (r1.contains("android.app.RemoteServiceException") == true) goto L20;
    L22:
        return false;
    L20:
        if (r1.contains("Bad notification posted from package") == false) goto L22;
        return true;
    }

    public static synchronized void e() {
        monitor-enter(d.class);
        f();     // Catch: Throwable -> L7
        monitor-exit(d.class);
        return;
    L7:
        th = move-exception;
        throw th;
    }

    private static void f() {
        if (a == false) goto L5;
        return;
    L5:
        Log.e("PushCrashProtecter", "init!");
        a = true;
        c = Thread.getDefaultUncaughtExceptionHandler();
        Thread.setDefaultUncaughtExceptionHandler(new a());
    }

    private static void g() {
        b++;
        Looper.loop();     // Catch: Throwable -> L5
        return;
    L5:
        th = move-exception;
        if (h(th, true) == false) goto L9;
        g();
        return;
    L9:
        Thread.UncaughtExceptionHandler r1 = c;
        if (r1 == null) goto L12;
        r1.uncaughtException(Looper.getMainLooper().getThread(), th);
        return;
    L12:
        i(th);
    }

    private static boolean h(Throwable r2, boolean r3) {
        if (r2 != null) goto L6;
        return false;
    L6:
        if (b < 3) goto L8;
    L12:
        return false;
    L8:
        if (d == false) goto L12;
        d(r2);
        return true;
    }

    public static void i(Throwable r1) throws RuntimeException {
        if ((r1 instanceof RuntimeException) == false) goto L7;
        throw ((RuntimeException) r1);
    L7:
        throw new RuntimeException(r1);
    }
}
