package org.chromium.base;

import android.os.Process;
import android.os.SystemClock;
import androidx.annotation.VisibleForTesting;
import java.util.Iterator;
import java.util.List;
import javax.annotation.concurrent.GuardedBy;
import org.chromium.base.annotations.CalledByNative;
import org.chromium.base.annotations.JNINamespace;
import org.chromium.base.annotations.MainDex;

/* JADX INFO: loaded from: classes10.dex */
@JNINamespace
@MainDex
public class EarlyTraceEvent {

    @VisibleForTesting
    static volatile int a;
    private static boolean b;
    private static final Object c = null;

    @GuardedBy
    @VisibleForTesting
    static List<b> d;

    @GuardedBy
    @VisibleForTesting
    static List<a> e;

    @VisibleForTesting
    static final class a {
        final boolean a;
        final String b;
        final long c;
        final long d;
    }

    @VisibleForTesting
    static final class b {
        final boolean a;
        final boolean b;
        final String c;
        final int d;
        final long e;
        final long f;

        b(String r1, boolean r2, boolean r3) {
            this.a = r2;
            this.b = r3;
            this.c = r1;
            this.d = Process.myTid();
            this.e = SystemClock.elapsedRealtimeNanos();
            this.f = SystemClock.currentThreadTimeMillis();
        }
    }

    interface c {
        void a(String r1, long r2, long r4);

        void b(String r1, long r2, int r4, long r5);

        void c(String r1, long r2, int r4, long r5);

        void d(String r1, long r2, long r4);

        void e(String r1, long r2, int r4, long r5);

        void f(String r1, long r2, int r4, long r5);
    }

    static {
        c = new Object();
    }

    public EarlyTraceEvent() {
    }

    public static void a(String r2, boolean r3) {
        if (e() == true) goto L5;
        return;
    L5:
        b r0 = new b(r2, true, r3);
        Object r4 = c;
        monitor-enter(r4);
    L14:
        th = move-exception;
        throw th;
    L8:
        if (e() == true) goto L11;
        monitor-exit(r4);     // Catch: Throwable -> L14
        return;
    L11:
        d.add(r0);     // Catch: Throwable -> L14
        monitor-exit(r4);     // Catch: Throwable -> L14
    }

    static void b() {
        Object r0 = c;
        monitor-enter(r0);
    L17:
        th = move-exception;
        throw th;
    L5:
        if (e() == true) goto L9;
        monitor-exit(r0);     // Catch: Throwable -> L17
        return;
    L9:
        if (d.isEmpty() == true) goto L12;
        d(d);     // Catch: Throwable -> L17
        d.clear();     // Catch: Throwable -> L17
    L12:
        if (e.isEmpty() == true) goto L14;
        c(e);     // Catch: Throwable -> L17
        e.clear();     // Catch: Throwable -> L17
    L14:
        a = 2;     // Catch: Throwable -> L17
        d = null;     // Catch: Throwable -> L17
        e = null;     // Catch: Throwable -> L17
        monitor-exit(r0);     // Catch: Throwable -> L17
    }

    private static void c(List<a> r17) {
        long r0 = g();
        Iterator<a> r2 = r17.iterator();
    L4:
        if (r2.hasNext() == false) goto L9;
        a r3 = r2.next();
        if (r3.a == true) goto L7;
        d.g().a(r3.b, r3.c, r3.d + r0);
        goto L4
    L7:
        d.g().d(r3.b, r3.c, r3.d + r0);
        goto L4
    }

    private static void d(List<b> r19) {
        long r0 = g();
        Iterator<b> r2 = r19.iterator();
    L4:
        if (r2.hasNext() == false) goto L15;
        b r3 = r2.next();
        if (r3.a == true) goto L8;
        if (r3.b == true) goto L13;
        d.g().f(r3.c, r3.e + r0, r3.d, r3.f);
        goto L4
    L13:
        d.g().c(r3.c, r3.e + r0, r3.d, r3.f);
        goto L4
    L8:
        if (r3.b == true) goto L9;
        d.g().b(r3.c, r3.e + r0, r3.d, r3.f);
        goto L4
    L9:
        d.g().e(r3.c, r3.e + r0, r3.d, r3.f);
        goto L4
    }

    static boolean e() {
        if (a == 1) goto L7;
        return false;
    L7:
        return true;
    }

    public static void f(String r2, boolean r3) {
        if (e() == true) goto L5;
        return;
    L5:
        b r0 = new b(r2, false, r3);
        Object r4 = c;
        monitor-enter(r4);
    L14:
        th = move-exception;
        throw th;
    L8:
        if (e() == true) goto L11;
        monitor-exit(r4);     // Catch: Throwable -> L14
        return;
    L11:
        d.add(r0);     // Catch: Throwable -> L14
        monitor-exit(r4);     // Catch: Throwable -> L14
    }

    private static long g() {
        return (p.b().a() * 1000) - SystemClock.elapsedRealtimeNanos();
    }

    @CalledByNative
    public static boolean getBackgroundStartupTracingFlag() {
        return b;
    }

    @CalledByNative
    static void setBackgroundStartupTracingFlag(boolean r2) {
        org.chromium.base.c.c().edit().putBoolean("bg_startup_tracing", r2).apply();
    }
}
