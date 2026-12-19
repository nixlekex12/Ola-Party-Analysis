package kotlinx.coroutines;

import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes10.dex */
@SourceDebugExtension
public abstract class x0 extends CoroutineDispatcher {
    private long c;
    private boolean d;

    @Nullable
    private kotlin.collections.i<q0<?>> f;

    public x0() {
    }

    public static /* synthetic */ void g0(x0 r0, boolean r1, int r2, Object r3) {
        if (r3 != null) goto L9;
        if ((r2 & 1) == 0) goto L6;
        r1 = false;
    L6:
        r0.f0(r1);
        return;
    L9:
        throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: decrementUseCount");
    }

    private final long h0(boolean r3) {
        if (r3 == false) goto L4;
        return 4294967296L;
    L4:
        return 1;
    }

    public static /* synthetic */ void l0(x0 r0, boolean r1, int r2, Object r3) {
        if (r3 != null) goto L9;
        if ((r2 & 1) == 0) goto L6;
        r1 = false;
    L6:
        r0.k0(r1);
        return;
    L9:
        throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: incrementUseCount");
    }

    public final void f0(boolean r5) {
        long r0 = this.c - h0(r5);
        this.c = r0;
        if (r0 <= 0) goto L6;
        return;
    L6:
        if (this.d == false) goto L9;
        shutdown();
        return;
    }

    public final void i0(@NotNull q0<?> r2) {
        kotlin.collections.i<q0<?>> r0 = this.f;
        if (r0 != null) goto L5;
        r0 = new kotlin.collections.i();
        this.f = r0;
    L5:
        r0.addLast(r2);
    }

    protected long j0() {
        kotlin.collections.i<q0<?>> r0 = this.f;
        if (r0 != null) goto L6;
        return Long.MAX_VALUE;
    L6:
        if (r0.isEmpty() == true) goto L10;
        return 0;
    L10:
        return Long.MAX_VALUE;
    }

    public final void k0(boolean r5) {
        this.c += h0(r5);
        if (r5 == true) goto L6;
        this.d = true;
        return;
    }

    public final boolean m0() {
        if (this.c >= h0(true)) goto L7;
        return false;
    L7:
        return true;
    }

    public final boolean n0() {
        kotlin.collections.i<q0<?>> r0 = this.f;
        if (r0 != null) goto L7;
        return true;
    L7:
        return r0.isEmpty();
    }

    public long o0() {
        if (p0() == true) goto L6;
        return Long.MAX_VALUE;
    L6:
        return 0;
    }

    public final boolean p0() {
        kotlin.collections.i<q0<?>> r0 = this.f;
        if (r0 != null) goto L5;
        return false;
    L5:
        q0<?> r1 = r0.j();
        if (r1 != null) goto L8;
        return false;
    L8:
        r1.run();
        return true;
    }

    public boolean q0() {
        return false;
    }

    public void shutdown() {
    }
}
