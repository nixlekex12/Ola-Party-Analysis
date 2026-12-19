package kotlin.collections.builders;

import java.util.Collection;
import java.util.Iterator;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes10.dex */
public final class c<K, V> extends a<Map.Entry<K, V>, K, V> {

    @NotNull
    private final MapBuilder<K, V> a;

    public c(@NotNull MapBuilder<K, V> r2) {
        Intrinsics.checkNotNullParameter(r2, "backing");
        this.a = r2;
    }

    @Override // kotlin.collections.f, java.util.AbstractCollection, java.util.Collection, java.util.Set
    public /* bridge */ /* synthetic */ boolean add(Object r1) {
        return e((Map.Entry) r1);
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public boolean addAll(@NotNull Collection<? extends Map.Entry<K, V>> r2) {
        Intrinsics.checkNotNullParameter(r2, "elements");
        throw new UnsupportedOperationException();
    }

    @Override // kotlin.collections.builders.a
    public boolean b(@NotNull Map.Entry<? extends K, ? extends V> r2) {
        Intrinsics.checkNotNullParameter(r2, "element");
        return this.a.containsEntry$kotlin_stdlib(r2);
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public void clear() {
        this.a.clear();
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public boolean containsAll(@NotNull Collection<? extends Object> r2) {
        Intrinsics.checkNotNullParameter(r2, "elements");
        return this.a.containsAllEntries$kotlin_stdlib(r2);
    }

    @Override // kotlin.collections.builders.a
    public boolean d(@NotNull Map.Entry r2) {
        Intrinsics.checkNotNullParameter(r2, "element");
        return this.a.removeEntry$kotlin_stdlib(r2);
    }

    public boolean e(@NotNull Map.Entry<K, V> r2) {
        Intrinsics.checkNotNullParameter(r2, "element");
        throw new UnsupportedOperationException();
    }

    @Override // kotlin.collections.f
    public int getSize() {
        return this.a.size();
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public boolean isEmpty() {
        return this.a.isEmpty();
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.lang.Iterable, java.util.Set
    @NotNull
    public Iterator<Map.Entry<K, V>> iterator() {
        return this.a.entriesIterator$kotlin_stdlib();
    }

    @Override // java.util.AbstractSet, java.util.AbstractCollection, java.util.Collection, java.util.Set
    public boolean removeAll(@NotNull Collection<? extends Object> r2) {
        Intrinsics.checkNotNullParameter(r2, "elements");
        this.a.checkIsMutable$kotlin_stdlib();
        return super.removeAll(r2);
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public boolean retainAll(@NotNull Collection<? extends Object> r2) {
        Intrinsics.checkNotNullParameter(r2, "elements");
        this.a.checkIsMutable$kotlin_stdlib();
        return super.retainAll(r2);
    }
}
