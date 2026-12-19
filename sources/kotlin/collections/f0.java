package kotlin.collections;

import java.util.Iterator;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes10.dex */
public final class f0<T> implements Iterator<IndexedValue<? extends T>>, kotlin.jvm.internal.markers.a {

    @NotNull
    private final Iterator<T> a;
    private int b;

    /* JADX WARN: Multi-variable type inference failed */
    public f0(@NotNull Iterator<? extends T> r2) {
        Intrinsics.checkNotNullParameter(r2, "iterator");
        this.a = r2;
    }

    @NotNull
    public final IndexedValue<T> a() {
        int r1 = this.b;
        this.b = r1 + 1;
        if (r1 >= 0) goto L6;
        r.v();
    L6:
        return new IndexedValue(r1, this.a.next());
    }

    @Override // java.util.Iterator
    public final boolean hasNext() {
        return this.a.hasNext();
    }

    @Override // java.util.Iterator
    public /* bridge */ /* synthetic */ Object next() {
        return a();
    }

    @Override // java.util.Iterator
    public void remove() {
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
    }
}
