package com.google.common.collect;

import com.google.common.annotations.GwtCompatible;
import com.google.errorprone.annotations.CanIgnoreReturnValue;
import com.google.errorprone.annotations.concurrent.LazyInit;
import java.util.AbstractCollection;
import java.util.Collection;
import java.util.Iterator;
import java.util.Set;
import javax.annotation.CheckForNull;

/* JADX INFO: loaded from: classes2.dex */
@GwtCompatible
@ElementTypesAreNonnullByDefault
abstract class d<E> extends AbstractCollection<E> implements k0<E> {

    @CheckForNull
    @LazyInit
    private transient Set<E> elementSet;

    @CheckForNull
    @LazyInit
    private transient Set<k0.a<E>> entrySet;

    class a extends Multisets.c<E> {
        final /* synthetic */ d a;

        a(d r1) {
            this.a = r1;
        }

        @Override // com.google.common.collect.Multisets.c
        k0<E> a() {
            return this.a;
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.lang.Iterable, java.util.Set
        public Iterator<E> iterator() {
            return this.a.elementIterator();
        }
    }

    class b extends Multisets.d<E> {
        final /* synthetic */ d a;

        b(d r1) {
            this.a = r1;
        }

        @Override // com.google.common.collect.Multisets.d
        k0<E> a() {
            return this.a;
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.lang.Iterable, java.util.Set
        public Iterator<k0.a<E>> iterator() {
            return this.a.entryIterator();
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
        public int size() {
            return this.a.distinctElements();
        }
    }

    d() {
    }

    @CanIgnoreReturnValue
    public int add(@ParametricNullness E r1, int r2) {
        throw new UnsupportedOperationException();
    }

    @Override // java.util.AbstractCollection, java.util.Collection
    @CanIgnoreReturnValue
    public final boolean add(@ParametricNullness E r2) {
        add(r2, 1);
        return true;
    }

    @Override // java.util.AbstractCollection, java.util.Collection
    @CanIgnoreReturnValue
    public final boolean addAll(Collection<? extends E> r1) {
        return Multisets.c(this, r1);
    }

    @Override // java.util.AbstractCollection, java.util.Collection
    public abstract void clear();

    @Override // java.util.AbstractCollection, java.util.Collection, com.google.common.collect.k0
    public boolean contains(@CheckForNull Object r1) {
        if (count(r1) <= 0) goto L5;
        return true;
    L5:
        return false;
    }

    Set<E> createElementSet() {
        return new a(this);
    }

    Set<k0.a<E>> createEntrySet() {
        return new b(this);
    }

    abstract int distinctElements();

    abstract Iterator<E> elementIterator();

    public Set<E> elementSet() {
        Set<E> r0 = this.elementSet;
        if (r0 != null) goto L6;
        Set<E> r1 = createElementSet();
        this.elementSet = r1;
        return r1;
    L6:
        return r0;
    }

    abstract Iterator<k0.a<E>> entryIterator();

    public Set<k0.a<E>> entrySet() {
        Set<k0.a<E>> r0 = this.entrySet;
        if (r0 != null) goto L6;
        Set<k0.a<E>> r1 = createEntrySet();
        this.entrySet = r1;
        return r1;
    L6:
        return r0;
    }

    @Override // java.util.Collection, com.google.common.collect.k0
    public final boolean equals(@CheckForNull Object r1) {
        return Multisets.f(this, r1);
    }

    @Override // java.util.Collection, com.google.common.collect.k0
    public final int hashCode() {
        return entrySet().hashCode();
    }

    @Override // java.util.AbstractCollection, java.util.Collection
    public boolean isEmpty() {
        return entrySet().isEmpty();
    }

    @CanIgnoreReturnValue
    public int remove(@CheckForNull Object r1, int r2) {
        throw new UnsupportedOperationException();
    }

    @Override // java.util.AbstractCollection, java.util.Collection, com.google.common.collect.k0
    @CanIgnoreReturnValue
    public final boolean remove(@CheckForNull Object r2) {
        if (remove(r2, 1) > 0) goto L7;
        return false;
    L7:
        return true;
    }

    @Override // java.util.AbstractCollection, java.util.Collection
    @CanIgnoreReturnValue
    public final boolean removeAll(Collection<?> r1) {
        return Multisets.k(this, r1);
    }

    @Override // java.util.AbstractCollection, java.util.Collection
    @CanIgnoreReturnValue
    public final boolean retainAll(Collection<?> r1) {
        return Multisets.l(this, r1);
    }

    @CanIgnoreReturnValue
    public int setCount(@ParametricNullness E r1, int r2) {
        return Multisets.m(this, r1, r2);
    }

    @CanIgnoreReturnValue
    public boolean setCount(@ParametricNullness E r1, int r2, int r3) {
        return Multisets.n(this, r1, r2, r3);
    }

    @Override // java.util.AbstractCollection
    public final String toString() {
        return entrySet().toString();
    }
}
