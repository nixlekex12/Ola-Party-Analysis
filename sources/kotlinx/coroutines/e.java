package kotlinx.coroutines;

import java.util.concurrent.locks.LockSupport;
import kotlin.coroutines.CoroutineContext;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes10.dex */
@SourceDebugExtension
final class e<T> extends a<T> {

    @NotNull
    private final Thread d;

    @Nullable
    private final x0 f;

    public e(@NotNull CoroutineContext r2, @NotNull Thread r3, @Nullable x0 r4) {
        super(r2, true, true);
        this.d = r3;
        this.f = r4;
    }

    @Override // kotlinx.coroutines.r1
    protected void P(@Nullable Object r2) {
        if (Intrinsics.c(Thread.currentThread(), this.d) == true) goto L6;
        Thread r3 = this.d;
        c.a();
        LockSupport.unpark(r3);
        return;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final T b1() {
        c.a();
        x0 r0 = this.f;     // Catch: Throwable -> L34
        x r3 = null;
        if (r0 == null) goto L38;
        x0.l0(r0, false, 1, null);     // Catch: Throwable -> L34
    L38:
    L16:
        th = move-exception;
        x0 r4 = this.f;     // Catch: Throwable -> L34
        if (r4 == null) goto L33;
        x0.g0(r4, false, 1, null);     // Catch: Throwable -> L34
    L33:
        throw th;     // Catch: Throwable -> L34
    L7:
        if (Thread.interrupted() == true) goto L28;
        x0 r1 = this.f;     // Catch: Throwable -> L16
        if (r1 == null) goto L11;
        long r5 = r1.o0();     // Catch: Throwable -> L16
    L13:
        if (R() == true) goto L18;
        c.a();     // Catch: Throwable -> L16
        LockSupport.parkNanos(this, r5);     // Catch: Throwable -> L16
        goto L38
    L18:
        x0 r2 = this.f;     // Catch: Throwable -> L34
        if (r2 == null) goto L21;
        x0.g0(r2, false, 1, null);     // Catch: Throwable -> L34
    L21:
        c.a();
        T r6 = (T) s1.h(p0());
        if ((r6 instanceof x) == false) goto L24;
        r3 = (x) r6;
    L24:
        if (r3 != null) goto L27;
        return r6;
    L27:
        throw r3.a;
    L11:
        r5 = Long.MAX_VALUE;
        goto L13
    L28:
        InterruptedException r7 = new InterruptedException();     // Catch: Throwable -> L16
        U(r7);     // Catch: Throwable -> L16
        throw r7;     // Catch: Throwable -> L16
    L34:
        th = move-exception;
        c.a();
        throw th;
    }

    @Override // kotlinx.coroutines.r1
    protected boolean t0() {
        return true;
    }
}
