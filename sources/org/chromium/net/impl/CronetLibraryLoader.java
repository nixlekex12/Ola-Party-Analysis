package org.chromium.net.impl;

import android.content.Context;
import android.os.ConditionVariable;
import android.os.Handler;
import android.os.HandlerThread;
import android.os.Looper;
import android.os.Process;
import androidx.annotation.VisibleForTesting;
import org.chromium.base.annotations.CalledByNative;
import org.chromium.base.annotations.JNINamespace;
import org.chromium.net.NetworkChangeNotifier;

/* JADX INFO: loaded from: classes10.dex */
@JNINamespace
@VisibleForTesting
public class CronetLibraryLoader {
    private static final Object a = null;
    private static final String b = null;
    private static final String c = null;
    private static final HandlerThread d = null;
    private static volatile Handler e;
    private static volatile boolean f;
    private static volatile boolean g;
    private static final ConditionVariable h = null;

    class a implements Runnable {
        a() {
        }

        @Override // java.lang.Runnable
        public void run() {
            CronetLibraryLoader.b();
        }
    }

    interface b {
        void a();

        String b();
    }

    static {
        a = new Object();
        b = "cronet." + i.a();
        c = CronetLibraryLoader.class.getSimpleName();
        d = new com.yy.base.taskexecutor.hook.b("CronetInit", "\u200borg.chromium.net.impl.CronetLibraryLoader", "org.chromium.net.impl.CronetLibraryLoader#<clinit>");
        f = false;
        h = new ConditionVariable();
    }

    public CronetLibraryLoader() {
    }

    public static void a(Context r5, CronetEngineBuilderImpl r6) {
        Object r0 = a;
        monitor-enter(r0);
    L23:
        th = move-exception;
        throw th;
    L5:
        if (g == true) goto L11;
        org.chromium.base.c.e(r5);     // Catch: Throwable -> L23
        HandlerThread r7 = d;     // Catch: Throwable -> L23
        if (r7.isAlive() == true) goto L9;
        com.yy.base.taskexecutor.hook.f.h(r7, "\u200borg.chromium.net.impl.CronetLibraryLoader").start();     // Catch: Throwable -> L23
    L9:
        d(new a());     // Catch: Throwable -> L23
    L11:
        if (f == false) goto L13;
    L21:
        monitor-exit(r0);     // Catch: Throwable -> L23
        return;
    L13:
        if (r6.libraryLoader() == null) goto L15;
        r6.libraryLoader().a(b);     // Catch: Throwable -> L23
    L16:
        String r8 = i.a();     // Catch: Throwable -> L23
        if (r8.equals(c.c().b()) == false) goto L20;
        org.chromium.base.h.e(c, "Cronet version: %s, arch: %s", new Object[]{r8, System.getProperty("os.arch")});     // Catch: Throwable -> L23
        f = true;     // Catch: Throwable -> L23
        h.open();     // Catch: Throwable -> L23
        goto L21
    L20:
        throw new RuntimeException(String.format("Expected Cronet version number %s, actual version number %s.", new Object[]{r8, c.c().b()}));     // Catch: Throwable -> L23
    L15:
        com.yy.hiyo.aab.aop.a.d(b);     // Catch: Throwable -> L23
        goto L16
    }

    static void b() {
        if (g == false) goto L5;
        return;
    L5:
        NetworkChangeNotifier.init();
        NetworkChangeNotifier.m();
        h.block();
        c.c().a();
        g = true;
    }

    private static boolean c() {
        if (d.getLooper() != Looper.myLooper()) goto L5;
        return true;
    L5:
        return false;
    }

    public static void d(Runnable r3) {
        if (c() == false) goto L6;
        r3.run();
        return;
    L6:
        if (e == null) goto L8;
    L17:
        e.post(r3);
        return;
    L8:
        monitor-enter(CronetLibraryLoader.class);
    L14:
        th = move-exception;
        throw th;
    L10:
        if (e != null) goto L12;
        e = new Handler(d.getLooper());     // Catch: Throwable -> L14
    L12:
        monitor-exit(CronetLibraryLoader.class);     // Catch: Throwable -> L14
        goto L17
    }

    @CalledByNative
    private static void ensureInitializedFromNative() {
        Object r0 = a;
        monitor-enter(r0);
        f = true;     // Catch: Throwable -> L9
        h.open();     // Catch: Throwable -> L9
        monitor-exit(r0);     // Catch: Throwable -> L9
        a(org.chromium.base.c.d(), null);
        return;
    L9:
        th = move-exception;
        throw th;
    }

    @CalledByNative
    private static String getDefaultUserAgent() {
        return o.b(org.chromium.base.c.d());
    }

    @CalledByNative
    private static void setNetworkThreadPriorityOnNetworkThread(int r0) {
        Process.setThreadPriority(r0);
    }
}
