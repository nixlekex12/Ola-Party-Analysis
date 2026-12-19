package kotlinx.coroutines;

import java.util.concurrent.locks.LockSupport;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes10.dex */
public abstract class z0 extends x0 {
    public z0() {
    }

    @NotNull
    protected abstract Thread r0();

    protected void s0(long r2, @NotNull y0.c r4) {
        j0.j.C0(r2, r4);
    }

    protected final void t0() {
        Thread r0 = r0();
        if (Thread.currentThread() == r0) goto L6;
        c.a();
        LockSupport.unpark(r0);
        return;
    }
}
