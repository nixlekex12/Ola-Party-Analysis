package kotlinx.coroutines;

import java.util.concurrent.RejectedExecutionException;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.locks.LockSupport;
import kotlin.coroutines.CoroutineContext;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes10.dex */
@SourceDebugExtension
public final class j0 extends y0 implements Runnable {

    @Nullable
    private static volatile Thread _thread;
    private static volatile int debugStatus;

    @NotNull
    public static final j0 j = null;
    private static final long k = 0;

    static {
        j0 r0 = new j0();
        j = r0;
        x0.l0(r0, false, 1, null);
        TimeUnit r1 = TimeUnit.MILLISECONDS;
        Long r2 = Long.getLong("kotlinx.coroutines.DefaultExecutor.keepAlive", 1000);     // Catch: SecurityException -> L5
    L6:
        k = r1.toNanos(r2.longValue());
        return;
    L5:
        r2 = 1000L;
        goto L6
    }

    private j0() {
    }

    private final synchronized void H0() {
        monitor-enter(this);
    L11:
        th = move-exception;
        throw th;
    L4:
        if (K0() == true) goto L8;
        monitor-exit(this);
        return;
    L8:
        debugStatus = 3;     // Catch: Throwable -> L11
        B0();     // Catch: Throwable -> L11
        Intrinsics.f(this, "null cannot be cast to non-null type java.lang.Object");     // Catch: Throwable -> L11
        notifyAll();     // Catch: Throwable -> L11
        monitor-exit(this);
    }

    private final synchronized Thread I0() {
        monitor-enter(this);
        Thread r0 = _thread;     // Catch: Throwable -> L8
        if (r0 != null) goto L6;
        r0 = new com.yy.base.taskexecutor.hook.f(this, "kotlinx.coroutines.DefaultExecutor", "\u200bkotlinx.coroutines.DefaultExecutor", "kotlinx.coroutines.DefaultExecutor#createThreadSync");     // Catch: Throwable -> L8
        _thread = r0;     // Catch: Throwable -> L8
        r0.setDaemon(true);     // Catch: Throwable -> L8
        com.yy.base.taskexecutor.hook.f.h(r0, "\u200bkotlinx.coroutines.DefaultExecutor").start();     // Catch: Throwable -> L8
    L6:
        monitor-exit(this);
        return r0;
    L8:
        th = move-exception;
        throw th;
    }

    private final boolean J0() {
        if (debugStatus != 4) goto L5;
        return true;
    L5:
        return false;
    }

    private final boolean K0() {
        int r0 = debugStatus;
        if (r0 != 2) goto L5;
    L8:
        return true;
    L5:
        if (r0 == 3) goto L8;
        return false;
    }

    private final synchronized boolean L0() {
        monitor-enter(this);
    L12:
        th = move-exception;
        throw th;
    L4:
        if (K0() == false) goto L9;
        monitor-exit(this);
        return false;
    L9:
        debugStatus = 1;     // Catch: Throwable -> L12
        Intrinsics.f(this, "null cannot be cast to non-null type java.lang.Object");     // Catch: Throwable -> L12
        notifyAll();     // Catch: Throwable -> L12
        monitor-exit(this);
        return true;
    }

    private final void M0() {
        throw new RejectedExecutionException("DefaultExecutor was shut down. This error indicates that Dispatchers.shutdown() was invoked prior to completion of exiting coroutines, leaving coroutines in incomplete state. Please refer to Dispatchers.shutdown documentation for more details");
    }

    @Override // kotlinx.coroutines.y0, kotlinx.coroutines.n0
    @NotNull
    public t0 O(long r1, @NotNull Runnable r3, @NotNull CoroutineContext r4) {
        return E0(r1, r3);
    }

    @Override // kotlinx.coroutines.z0
    @NotNull
    protected Thread r0() {
        Thread r0 = _thread;
        if (r0 == null) goto L5;
        return r0;
    L5:
        return I0();
    }

    @Override // java.lang.Runnable
    public void run() {
        g2.a.d(this);
        c.a();
    L34:
        th = move-exception;
        _thread = null;
        H0();
        c.a();
        if (z0() == true) goto L38;
        r0();
    L38:
        throw th;
    L4:
        if (L0() == true) goto L9;
        _thread = null;
        H0();
        c.a();
        if (z0() == true) goto L47;
        r0();
        return;
    L47:
        return;
    L9:
        long r3 = Long.MAX_VALUE;
    L10:
        Thread.interrupted();     // Catch: Throwable -> L34
        long r5 = o0();     // Catch: Throwable -> L34
        if (r5 != Long.MAX_VALUE) goto L23;
        c.a();     // Catch: Throwable -> L34
        long r9 = System.nanoTime();     // Catch: Throwable -> L34
        if (r3 == Long.MAX_VALUE) goto L15;
    L16:
        long r10 = r3 - r9;
        if (r10 <= 0) goto L18;
        r5 = kotlin.ranges.l.g(r5, r10);     // Catch: Throwable -> L34
    L25:
        if (r5 <= 0) goto L10;
        if (K0() == true) goto L28;
        c.a();     // Catch: Throwable -> L34
        LockSupport.parkNanos(this, r5);     // Catch: Throwable -> L34
        goto L10
    L28:
        _thread = null;
        H0();
        c.a();
        if (z0() == true) goto L49;
        r0();
        return;
    L49:
        return;
    L18:
        _thread = null;
        H0();
        c.a();
        if (z0() == true) goto L48;
        r0();
        return;
    L48:
        return;
    L15:
        r3 = k + r9;
        goto L16
    L23:
        r3 = Long.MAX_VALUE;
        goto L25
    }

    @Override // kotlinx.coroutines.z0
    protected void s0(long r1, @NotNull y0.c r3) {
        M0();
    }

    @Override // kotlinx.coroutines.y0, kotlinx.coroutines.x0
    public void shutdown() {
        debugStatus = 4;
        super.shutdown();
    }

    @Override // kotlinx.coroutines.y0
    public void x0(@NotNull Runnable r2) {
        if (J0() == false) goto L5;
        M0();
    L5:
        super.x0(r2);
    }
}
