package kotlinx.coroutines.internal;

import java.util.concurrent.atomic.AtomicReferenceFieldUpdater;
import kotlin.jvm.Volatile;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlinx.coroutines.InternalCoroutinesApi;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes10.dex */
@InternalCoroutinesApi
@SourceDebugExtension
public abstract class b<T> extends w {

    @NotNull
    private static final AtomicReferenceFieldUpdater a = null;

    @Volatile
    @Nullable
    private volatile Object _consensus;

    static {
        a = AtomicReferenceFieldUpdater.newUpdater(b.class, Object.class, "_consensus");
    }

    public b() {
        this._consensus = a.a;
    }

    private final Object c(Object r4) {
        AtomicReferenceFieldUpdater r0 = a;
        Object r1 = r0.get(this);
        Object r2 = a.a;
        if (r1 == r2) goto L6;
        return r1;
    L6:
        if (androidx.concurrent.futures.a.a(r0, this, r2, r4) == false) goto L9;
        return r4;
    L9:
        return r0.get(this);
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // kotlinx.coroutines.internal.w
    @Nullable
    public final Object a(@Nullable Object r3) {
        Object r0 = a.get(this);
        if (r0 != a.a) goto L5;
        r0 = c(d(r3));
    L5:
        b(r3, r0);
        return r0;
    }

    public abstract void b(T r1, @Nullable Object r2);

    @Nullable
    public abstract Object d(T r1);
}
