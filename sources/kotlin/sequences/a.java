package kotlin.sequences;

import java.util.Iterator;
import java.util.concurrent.atomic.AtomicReference;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes10.dex */
public final class a<T> implements Sequence<T> {

    @NotNull
    private final AtomicReference<Sequence<T>> a;

    public a(@NotNull Sequence<? extends T> r2) {
        Intrinsics.checkNotNullParameter(r2, "sequence");
        this.a = new AtomicReference(r2);
    }

    @Override // kotlin.sequences.Sequence
    @NotNull
    public Iterator<T> iterator() {
        Sequence<T> r0 = this.a.getAndSet(null);
        if (r0 == null) goto L7;
        return r0.iterator();
    L7:
        throw new IllegalStateException("This sequence can be consumed only once.");
    }
}
