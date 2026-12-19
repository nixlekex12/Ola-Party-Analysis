package kotlin.collections.builders;

import java.io.NotSerializableException;
import java.io.Serializable;
import java.util.Collection;
import java.util.Iterator;
import java.util.Set;
import kotlin.collections.f;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes10.dex */
public final class SetBuilder<E> extends f<E> implements Serializable {

    @NotNull
    private final MapBuilder<E, ?> backing;

    public SetBuilder() {
        this(new MapBuilder());
    }

    public SetBuilder(int r2) {
        this(new MapBuilder(r2));
    }

    public SetBuilder(@NotNull MapBuilder<E, ?> r2) {
        Intrinsics.checkNotNullParameter(r2, "backing");
        this.backing = r2;
    }

    private final Object writeReplace() {
        if (this.backing.isReadOnly$kotlin_stdlib() == false) goto L7;
        return new SerializedCollection(this, 1);
    L7:
        throw new NotSerializableException("The set cannot be serialized while it is being built.");
    }

    @Override // kotlin.collections.f, java.util.AbstractCollection, java.util.Collection, java.util.Set
    public boolean add(E r2) {
        if (this.backing.addKey$kotlin_stdlib(r2) < 0) goto L5;
        return true;
    L5:
        return false;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public boolean addAll(@NotNull Collection<? extends E> r2) {
        Intrinsics.checkNotNullParameter(r2, "elements");
        this.backing.checkIsMutable$kotlin_stdlib();
        return super.addAll(r2);
    }

    @NotNull
    public final Set<E> build() {
        this.backing.build();
        return this;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public void clear() {
        this.backing.clear();
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public boolean contains(Object r2) {
        return this.backing.containsKey(r2);
    }

    @Override // kotlin.collections.f
    public int getSize() {
        return this.backing.size();
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public boolean isEmpty() {
        return this.backing.isEmpty();
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.lang.Iterable, java.util.Set
    @NotNull
    public Iterator<E> iterator() {
        return this.backing.keysIterator$kotlin_stdlib();
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public boolean remove(Object r2) {
        if (this.backing.removeKey$kotlin_stdlib(r2) < 0) goto L5;
        return true;
    L5:
        return false;
    }

    @Override // java.util.AbstractSet, java.util.AbstractCollection, java.util.Collection, java.util.Set
    public boolean removeAll(@NotNull Collection<? extends Object> r2) {
        Intrinsics.checkNotNullParameter(r2, "elements");
        this.backing.checkIsMutable$kotlin_stdlib();
        return super.removeAll(r2);
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public boolean retainAll(@NotNull Collection<? extends Object> r2) {
        Intrinsics.checkNotNullParameter(r2, "elements");
        this.backing.checkIsMutable$kotlin_stdlib();
        return super.retainAll(r2);
    }
}
