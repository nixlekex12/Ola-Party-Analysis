package com.google.common.collect;

import com.google.common.annotations.GwtCompatible;
import java.util.Collection;
import java.util.Comparator;
import java.util.Iterator;
import java.util.NavigableSet;
import java.util.Set;
import javax.annotation.CheckForNull;

/* JADX INFO: loaded from: classes2.dex */
@GwtCompatible
@ElementTypesAreNonnullByDefault
abstract class q<E> extends y<E> implements z0<E> {

    @CheckForNull
    private transient Comparator<? super E> a;

    @CheckForNull
    private transient NavigableSet<E> b;

    @CheckForNull
    private transient Set<k0.a<E>> c;

    class a extends Multisets.d<E> {
        final /* synthetic */ q a;

        a(q r1) {
            this.a = r1;
        }

        @Override // com.google.common.collect.Multisets.d
        k0<E> a() {
            return this.a;
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.lang.Iterable, java.util.Set
        public Iterator<k0.a<E>> iterator() {
            return this.a.d();
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
        public int size() {
            return this.a.f().entrySet().size();
        }
    }

    q() {
    }

    Set<k0.a<E>> a() {
        return new a(this);
    }

    @Override // com.google.common.collect.z0, com.google.common.collect.x0
    public Comparator<? super E> comparator() {
        Comparator<? super E> r0 = this.a;
        if (r0 != null) goto L6;
        Ordering r1 = Ordering.from(f().comparator()).reverse();
        this.a = r1;
        return r1;
    L6:
        return r0;
    }

    abstract Iterator<k0.a<E>> d();

    @Override // com.google.common.collect.y, com.google.common.collect.s, com.google.common.collect.z
    protected k0<E> delegate() {
        return f();
    }

    @Override // com.google.common.collect.y, com.google.common.collect.s, com.google.common.collect.z
    protected /* bridge */ /* synthetic */ Object delegate() {
        return delegate();
    }

    @Override // com.google.common.collect.y, com.google.common.collect.s, com.google.common.collect.z
    protected /* bridge */ /* synthetic */ Collection delegate() {
        return delegate();
    }

    @Override // com.google.common.collect.z0
    public z0<E> descendingMultiset() {
        return f();
    }

    @Override // com.google.common.collect.y, com.google.common.collect.k0
    public NavigableSet<E> elementSet() {
        NavigableSet<E> r0 = this.b;
        if (r0 != null) goto L6;
        a1.b r1 = new a1.b(this);
        this.b = r1;
        return r1;
    L6:
        return r0;
    }

    @Override // com.google.common.collect.y, com.google.common.collect.k0
    public /* bridge */ /* synthetic */ Set elementSet() {
        return elementSet();
    }

    @Override // com.google.common.collect.y, com.google.common.collect.k0
    public Set<k0.a<E>> entrySet() {
        Set<k0.a<E>> r0 = this.c;
        if (r0 != null) goto L6;
        Set<k0.a<E>> r1 = a();
        this.c = r1;
        return r1;
    L6:
        return r0;
    }

    abstract z0<E> f();

    @Override // com.google.common.collect.z0
    @CheckForNull
    public k0.a<E> firstEntry() {
        return f().lastEntry();
    }

    @Override // com.google.common.collect.z0
    public z0<E> headMultiset(@ParametricNullness E r2, BoundType r3) {
        return f().tailMultiset(r2, r3).descendingMultiset();
    }

    @Override // com.google.common.collect.z0
    @CheckForNull
    public k0.a<E> lastEntry() {
        return f().firstEntry();
    }

    @Override // com.google.common.collect.z0
    @CheckForNull
    public k0.a<E> pollFirstEntry() {
        return f().pollLastEntry();
    }

    @Override // com.google.common.collect.z0
    @CheckForNull
    public k0.a<E> pollLastEntry() {
        return f().pollFirstEntry();
    }

    @Override // com.google.common.collect.z0
    public z0<E> subMultiset(@ParametricNullness E r2, BoundType r3, @ParametricNullness E r4, BoundType r5) {
        return f().subMultiset(r4, r5, r2, r3).descendingMultiset();
    }

    @Override // com.google.common.collect.z0
    public z0<E> tailMultiset(@ParametricNullness E r2, BoundType r3) {
        return f().headMultiset(r2, r3).descendingMultiset();
    }

    @Override // com.google.common.collect.s, java.util.Collection, java.util.Set
    public Object[] toArray() {
        return standardToArray();
    }

    @Override // com.google.common.collect.s, java.util.Collection, java.util.Set
    public <T> T[] toArray(T[] r1) {
        return (T[]) standardToArray(r1);
    }

    @Override // com.google.common.collect.z
    public String toString() {
        return entrySet().toString();
    }
}
