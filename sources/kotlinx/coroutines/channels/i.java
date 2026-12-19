package kotlinx.coroutines.channels;

import java.util.concurrent.atomic.AtomicReferenceArray;
import kotlin.Unit;
import kotlin.coroutines.CoroutineContext;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlinx.coroutines.internal.OnUndeliveredElementKt;
import kotlinx.coroutines.internal.a0;
import kotlinx.coroutines.internal.d0;
import kotlinx.coroutines.m2;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes10.dex */
@SourceDebugExtension
public final class i<E> extends a0<i<E>> {

    @Nullable
    private final BufferedChannel<E> f;

    @NotNull
    private final AtomicReferenceArray g;

    public i(long r1, @Nullable i<E> r3, @Nullable BufferedChannel<E> r4, int r5) {
        super(r1, r3, r5);
        this.f = r4;
        this.g = new AtomicReferenceArray(BufferedChannelKt.b * 2);
    }

    private final void z(int r2, Object r3) {
        this.g.lazySet(r2 * 2, r3);
    }

    public final void A(int r2, @Nullable Object r3) {
        this.g.set((r2 * 2) + 1, r3);
    }

    public final void B(int r1, E r2) {
        z(r1, r2);
    }

    @Override // kotlinx.coroutines.internal.a0
    public int n() {
        return BufferedChannelKt.b;
    }

    @Override // kotlinx.coroutines.internal.a0
    public void o(int r4, @Nullable Throwable r5, @NotNull CoroutineContext r6) {
        int r7 = BufferedChannelKt.b;
        if (r4 < r7) goto L5;
        boolean r0 = true;
    L6:
        if (r0 == false) goto L8;
        r4 = r4 - r7;
    L8:
        E r8 = v(r4);
    L9:
        Object r1 = w(r4);
        if ((r1 instanceof m2) == true) goto L41;
        if ((r1 instanceof p) == true) goto L41;
        if (r1 == BufferedChannelKt.j()) goto L35;
        if (r1 == BufferedChannelKt.i()) goto L35;
        if (r1 == BufferedChannelKt.p()) goto L9;
        if (r1 == BufferedChannelKt.q()) goto L9;
        if (r1 != BufferedChannelKt.f()) goto L27;
        return;
    L27:
        if (r1 != BufferedChannelKt.d) goto L30;
        return;
    L30:
        if (r1 != BufferedChannelKt.z()) goto L33;
        return;
    L33:
        throw new IllegalStateException(("unexpected state: " + r1).toString());
    L35:
        s(r4);
        if (r0 == false) goto L65;
        Function1<E, Unit> r9 = u().b;
        if (r9 == null) goto L66;
        OnUndeliveredElementKt.b(r9, r8, r6);
        return;
    L66:
        return;
    L65:
        return;
    L41:
        if (r0 == false) goto L43;
        d0 r2 = BufferedChannelKt.j();
    L45:
        if (r(r4, r1, r2) == false) goto L9;
        s(r4);
        x(r4, !r0);
        if (r0 == false) goto L67;
        Function1<E, Unit> r10 = u().b;
        if (r10 == null) goto L68;
        OnUndeliveredElementKt.b(r10, r8, r6);
        return;
    L68:
        return;
    L67:
        return;
    L43:
        r2 = BufferedChannelKt.i();
        goto L45
    L5:
        r0 = false;
        goto L6
    }

    public final boolean r(int r2, @Nullable Object r3, @Nullable Object r4) {
        return h.a(this.g, (r2 * 2) + 1, r3, r4);
    }

    public final void s(int r2) {
        z(r2, null);
    }

    @Nullable
    public final Object t(int r2, @Nullable Object r3) {
        return this.g.getAndSet((r2 * 2) + 1, r3);
    }

    @NotNull
    public final BufferedChannel<E> u() {
        BufferedChannel<E> r0 = this.f;
        Intrinsics.e(r0);
        return r0;
    }

    public final E v(int r2) {
        return (E) this.g.get(r2 * 2);
    }

    @Nullable
    public final Object w(int r2) {
        return this.g.get((r2 * 2) + 1);
    }

    public final void x(int r5, boolean r6) {
        if (r6 == false) goto L4;
        u().b1((this.c * ((long) BufferedChannelKt.b)) + ((long) r5));
    L4:
        p();
    }

    public final E y(int r2) {
        E r0 = v(r2);
        s(r2);
        return r0;
    }
}
