package kotlinx.coroutines.internal;

import java.util.concurrent.atomic.AtomicIntegerFieldUpdater;
import kotlin.coroutines.CoroutineContext;
import kotlin.jvm.JvmField;
import kotlin.jvm.Volatile;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlinx.coroutines.internal.a0;
import kotlinx.coroutines.y1;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes10.dex */
@SourceDebugExtension
public abstract class a0<S extends a0<S>> extends d<S> implements y1 {

    @NotNull
    private static final AtomicIntegerFieldUpdater d = null;

    @JvmField
    public final long c;

    @Volatile
    private volatile int cleanedAndPointers;

    static {
        d = AtomicIntegerFieldUpdater.newUpdater(a0.class, "cleanedAndPointers");
    }

    public a0(long r1, @Nullable S r3, int r4) {
        super(r3);
        this.c = r1;
        this.cleanedAndPointers = r4 << 16;
    }

    @Override // kotlinx.coroutines.internal.d
    public boolean h() {
        if (d.get(this) == n()) goto L5;
    L7:
        return false;
    L5:
        if (i() == true) goto L7;
        return true;
    }

    public final boolean m() {
        if (d.addAndGet(this, -65536) == n()) goto L5;
    L7:
        return false;
    L5:
        if (i() == true) goto L7;
        return true;
    }

    public abstract int n();

    public abstract void o(int r1, @Nullable Throwable r2, @NotNull CoroutineContext r3);

    public final void p() {
        if (d.incrementAndGet(this) != n()) goto L6;
        k();
        return;
    }

    public final boolean q() {
        AtomicIntegerFieldUpdater r0 = d;
    L3:
        int r1 = r0.get(this);
        if (r1 == n()) goto L6;
    L9:
        boolean r2 = true;
    L10:
        if (r2 == false) goto L19;
        if (r0.compareAndSet(this, r1, 65536 + r1) == false) goto L3;
        return true;
    L19:
        return false;
    L6:
        if (i() == true) goto L9;
        r2 = false;
        goto L10
    }
}
