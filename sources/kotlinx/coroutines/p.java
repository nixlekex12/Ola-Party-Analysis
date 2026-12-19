package kotlinx.coroutines;

import java.util.concurrent.CancellationException;
import java.util.concurrent.atomic.AtomicIntegerFieldUpdater;
import kotlin.jvm.Volatile;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes10.dex */
public final class p extends x {

    @NotNull
    private static final AtomicIntegerFieldUpdater c = null;

    @Volatile
    private volatile int _resumed;

    static {
        c = AtomicIntegerFieldUpdater.newUpdater(p.class, "_resumed");
    }

    public p(@NotNull kotlin.coroutines.c<?> r3, @Nullable Throwable r4, boolean r5) {
        if (r4 != null) goto L4;
        r4 = new CancellationException("Continuation " + r3 + " was cancelled normally");
    L4:
        super(r4, r5);
        this._resumed = 0;
    }

    public final boolean c() {
        return c.compareAndSet(this, 0, 1);
    }
}
