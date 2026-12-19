package kotlin.collections;

import java.util.List;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes10.dex */
final class p0<T> extends d<T> {

    @NotNull
    private final List<T> a;

    public p0(@NotNull List<T> r2) {
        Intrinsics.checkNotNullParameter(r2, "delegate");
        this.a = r2;
    }

    @Override // kotlin.collections.d, java.util.AbstractList, java.util.List
    public void add(int r2, T r3) {
        this.a.add(z.O(this, r2), r3);
    }

    @Override // java.util.AbstractList, java.util.AbstractCollection, java.util.Collection, java.util.List
    public void clear() {
        this.a.clear();
    }

    @Override // java.util.AbstractList, java.util.List
    public T get(int r2) {
        return this.a.get(z.N(this, r2));
    }

    @Override // kotlin.collections.d
    public int getSize() {
        return this.a.size();
    }

    @Override // kotlin.collections.d
    public T removeAt(int r2) {
        return this.a.remove(z.N(this, r2));
    }

    @Override // kotlin.collections.d, java.util.AbstractList, java.util.List
    public T set(int r2, T r3) {
        return this.a.set(z.N(this, r2), r3);
    }
}
