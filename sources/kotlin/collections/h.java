package kotlin.collections;

import java.util.Collection;
import java.util.Iterator;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes10.dex */
@SourceDebugExtension
final class h<T> implements Collection<T>, kotlin.jvm.internal.markers.a {

    @NotNull
    private final T[] a;
    private final boolean b;

    public h(@NotNull T[] r2, boolean r3) {
        Intrinsics.checkNotNullParameter(r2, "values");
        this.a = r2;
        this.b = r3;
    }

    public int a() {
        return this.a.length;
    }

    @Override // java.util.Collection
    public boolean add(T r2) {
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
    }

    @Override // java.util.Collection
    public boolean addAll(Collection<? extends T> r2) {
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
    }

    @Override // java.util.Collection
    public void clear() {
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
    }

    @Override // java.util.Collection
    public boolean contains(Object r2) {
        return j.B(this.a, r2);
    }

    @Override // java.util.Collection
    public boolean containsAll(@NotNull Collection<? extends Object> r3) {
        Intrinsics.checkNotNullParameter(r3, "elements");
        if (r3.isEmpty() == true) goto L15;
        Iterator<T> r4 = r3.iterator();
    L7:
        if (r4.hasNext() == false) goto L16;
        if (contains(r4.next()) == true) goto L7;
        return false;
    L16:
        return true;
    L15:
        return true;
    }

    @Override // java.util.Collection
    public boolean isEmpty() {
        if (this.a.length != 0) goto L5;
        return true;
    L5:
        return false;
    }

    @Override // java.util.Collection, java.lang.Iterable
    @NotNull
    public Iterator<T> iterator() {
        return kotlin.jvm.internal.h.a(this.a);
    }

    @Override // java.util.Collection
    public boolean remove(Object r2) {
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
    }

    @Override // java.util.Collection
    public boolean removeAll(Collection<? extends Object> r2) {
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
    }

    @Override // java.util.Collection
    public boolean retainAll(Collection<? extends Object> r2) {
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
    }

    @Override // java.util.Collection
    public final /* bridge */ int size() {
        return a();
    }

    @Override // java.util.Collection
    @NotNull
    public final Object[] toArray() {
        return s.b(this.a, this.b);
    }

    @Override // java.util.Collection
    public <T> T[] toArray(T[] r2) {
        Intrinsics.checkNotNullParameter(r2, "array");
        return (T[]) kotlin.jvm.internal.q.b(this, r2);
    }
}
