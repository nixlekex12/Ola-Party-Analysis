package org.chromium.base;

import android.os.Handler;
import android.os.Looper;
import android.os.Process;
import java.util.concurrent.Callable;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.FutureTask;
import org.chromium.base.annotations.CalledByNative;

/* JADX INFO: loaded from: classes10.dex */
public class ThreadUtils {
    private static final Object a = null;
    private static boolean b;
    private static Handler c;

    static {
        a = new Object();
    }

    public ThreadUtils() {
    }

    public static void a() {
    }

    public static void b() {
    }

    public static Handler c() {
        Object r0 = a;
        monitor-enter(r0);
    L17:
        th = move-exception;
        throw th;
    L5:
        if (c == null) goto L7;
        boolean r1 = false;
    L12:
        monitor-exit(r0);     // Catch: Throwable -> L17
        if (r1 == false) goto L16;
        TraceEvent.h();
    L16:
        return c;
    L7:
        if (b == true) goto L10;
        c = new Handler(Looper.getMainLooper());     // Catch: Throwable -> L17
        r1 = true;
        goto L12
    L10:
        throw new RuntimeException("Did not yet override the UI thread");     // Catch: Throwable -> L17
    }

    public static Looper d() {
        return c().getLooper();
    }

    @Deprecated
    public static <T> FutureTask<T> e(FutureTask<T> r1) {
        c().post(r1);
        return r1;
    }

    @Deprecated
    public static <T> FutureTask<T> f(FutureTask<T> r1) {
        if (j() == false) goto L5;
        r1.run();
    L6:
        return r1;
    L5:
        e(r1);
        goto L6
    }

    @Deprecated
    public static void g(Runnable r1) {
        if (j() == false) goto L5;
        r1.run();
        return;
    L5:
        c().post(r1);
    }

    @Deprecated
    public static <T> T h(Callable<T> r2) throws ExecutionException {
        FutureTask r0 = new FutureTask(r2);
        f(r0);
        return (T) r0.get();
    L5:
        e = move-exception;
        throw new RuntimeException("Interrupted waiting for callable", e);
    }

    @Deprecated
    public static <T> T i(Callable<T> r2) {
        return (T) h(r2);
    L4:
        e = move-exception;
        throw new RuntimeException("Error occurred waiting for callable", e);
    }

    @CalledByNative
    private static boolean isThreadPriorityAudio(int r1) {
        if (Process.getThreadPriority(r1) != (-16)) goto L5;
        return true;
    L5:
        return false;
    }

    public static boolean j() {
        if (c().getLooper() != Looper.myLooper()) goto L5;
        return true;
    L5:
        return false;
    }

    @CalledByNative
    public static void setThreadPriorityAudio(int r1) {
        Process.setThreadPriority(r1, -16);
    }
}
