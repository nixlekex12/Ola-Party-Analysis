package kotlinx.coroutines;

import java.util.concurrent.atomic.AtomicIntegerFieldUpdater;
import kotlin.coroutines.CoroutineContext;
import kotlin.jvm.Volatile;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes10.dex */
public final class p0<T> extends kotlinx.coroutines.internal.z<T> {

    @NotNull
    private static final AtomicIntegerFieldUpdater f = null;

    @Volatile
    private volatile int _decision;

    static {
        f = AtomicIntegerFieldUpdater.newUpdater(p0.class, "_decision");
    }

    public p0(@NotNull CoroutineContext r1, @NotNull kotlin.coroutines.c<? super T> r2) {
        super(r1, r2);
    }

    private final boolean c1() {
        AtomicIntegerFieldUpdater r0 = f;
    L3:
        int r1 = r0.get(this);
        if (r1 != 0) goto L5;
        if (f.compareAndSet(this, 0, 2) == false) goto L3;
        return true;
    L5:
        if (r1 != 1) goto L8;
        return false;
    L8:
        throw new IllegalStateException("Already resumed".toString());
    }

    private final boolean d1() {
        AtomicIntegerFieldUpdater r0 = f;
    L3:
        int r1 = r0.get(this);
        if (r1 != 0) goto L6;
        if (f.compareAndSet(this, 0, 1) == false) goto L3;
        return true;
    L6:
        if (r1 != 2) goto L9;
        return false;
    L9:
        throw new IllegalStateException("Already suspended".toString());
    }

    @Override // kotlinx.coroutines.internal.z, kotlinx.coroutines.r1
    protected void P(@Nullable Object r1) {
        X0(r1);
    }

    @Override // kotlinx.coroutines.internal.z, kotlinx.coroutines.a
    protected void X0(@Nullable Object r4) {
        if (c1() == false) goto L5;
        return;
    L5:
        kotlinx.coroutines.internal.i.c(kotlin.coroutines.intrinsics.a.c(this.d), a0.a(r4, this.d), null, 2, null);
    }

    @Nullable
    public final Object b1() {
        if (d1() == true) goto L5;
        Object r0 = s1.h(p0());
        if ((r0 instanceof x) == true) goto L10;
        return r0;
    L10:
        throw ((x) r0).a;
    L5:
        return kotlin.coroutines.intrinsics.a.d();
    }
}
