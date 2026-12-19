package kotlin.jvm.internal;

import java.util.Iterator;
import java.util.NoSuchElementException;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes10.dex */
final class g<T> implements Iterator<T>, kotlin.jvm.internal.markers.a {

    @NotNull
    private final T[] a;
    private int b;

    public g(@NotNull T[] r2) {
        Intrinsics.checkNotNullParameter(r2, "array");
        this.a = r2;
    }

    @Override // java.util.Iterator
    public boolean hasNext() {
        if (this.b >= this.a.length) goto L5;
        return true;
    L5:
        return false;
    }

    @Override // java.util.Iterator
    public T next() {
        T[] r0 = this.a;     // Catch: ArrayIndexOutOfBoundsException -> L4
        int r1 = this.b;     // Catch: ArrayIndexOutOfBoundsException -> L4
        this.b = r1 + 1;     // Catch: ArrayIndexOutOfBoundsException -> L4
        return r0[r1];
    L4:
        e = move-exception;
        this.b--;
        throw new NoSuchElementException(e.getMessage());
    }

    @Override // java.util.Iterator
    public void remove() {
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
    }
}
