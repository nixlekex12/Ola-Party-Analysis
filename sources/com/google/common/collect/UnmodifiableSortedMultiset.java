package com.google.common.collect;

import com.google.common.annotations.GwtCompatible;
import java.util.Collection;
import java.util.Comparator;
import java.util.NavigableSet;
import java.util.Set;
import java.util.SortedSet;
import javax.annotation.CheckForNull;

/* JADX INFO: loaded from: classes2.dex */
@GwtCompatible
@ElementTypesAreNonnullByDefault
final class UnmodifiableSortedMultiset<E> extends Multisets.UnmodifiableMultiset<E> implements z0<E> {
    private static final long serialVersionUID = 0;

    @CheckForNull
    private transient UnmodifiableSortedMultiset<E> descendingMultiset;

    UnmodifiableSortedMultiset(z0<E> r1) {
        super(r1);
    }

    @Override // com.google.common.collect.z0, com.google.common.collect.x0
    public Comparator<? super E> comparator() {
        return delegate().comparator();
    }

    @Override // com.google.common.collect.Multisets.UnmodifiableMultiset
    NavigableSet<E> createElementSet() {
        return Sets.i(delegate().elementSet());
    }

    @Override // com.google.common.collect.Multisets.UnmodifiableMultiset
    /* bridge */ /* synthetic */ Set createElementSet() {
        return createElementSet();
    }

    @Override // com.google.common.collect.Multisets.UnmodifiableMultiset, com.google.common.collect.y, com.google.common.collect.s, com.google.common.collect.z
    protected /* bridge */ /* synthetic */ k0 delegate() {
        return delegate();
    }

    @Override // com.google.common.collect.Multisets.UnmodifiableMultiset, com.google.common.collect.y, com.google.common.collect.s, com.google.common.collect.z
    protected z0<E> delegate() {
        return (z0) super.delegate();
    }

    @Override // com.google.common.collect.Multisets.UnmodifiableMultiset, com.google.common.collect.y, com.google.common.collect.s, com.google.common.collect.z
    protected /* bridge */ /* synthetic */ Object delegate() {
        return delegate();
    }

    @Override // com.google.common.collect.Multisets.UnmodifiableMultiset, com.google.common.collect.y, com.google.common.collect.s, com.google.common.collect.z
    protected /* bridge */ /* synthetic */ Collection delegate() {
        return delegate();
    }

    @Override // com.google.common.collect.z0
    public z0<E> descendingMultiset() {
        UnmodifiableSortedMultiset<E> r0 = this.descendingMultiset;
        if (r0 != null) goto L6;
        UnmodifiableSortedMultiset<E> r1 = new UnmodifiableSortedMultiset(delegate().descendingMultiset());
        r1.descendingMultiset = this;
        this.descendingMultiset = r1;
        return r1;
    L6:
        return r0;
    }

    @Override // com.google.common.collect.Multisets.UnmodifiableMultiset, com.google.common.collect.y, com.google.common.collect.k0
    public NavigableSet<E> elementSet() {
        return (NavigableSet) super.elementSet();
    }

    @Override // com.google.common.collect.Multisets.UnmodifiableMultiset, com.google.common.collect.y, com.google.common.collect.k0
    public /* bridge */ /* synthetic */ Set elementSet() {
        return elementSet();
    }

    @Override // com.google.common.collect.Multisets.UnmodifiableMultiset, com.google.common.collect.y, com.google.common.collect.k0
    public /* bridge */ /* synthetic */ SortedSet elementSet() {
        return elementSet();
    }

    @Override // com.google.common.collect.z0
    @CheckForNull
    public k0.a<E> firstEntry() {
        return delegate().firstEntry();
    }

    @Override // com.google.common.collect.z0
    public z0<E> headMultiset(@ParametricNullness E r2, BoundType r3) {
        return Multisets.p(delegate().headMultiset(r2, r3));
    }

    @Override // com.google.common.collect.z0
    @CheckForNull
    public k0.a<E> lastEntry() {
        return delegate().lastEntry();
    }

    @Override // com.google.common.collect.z0
    @CheckForNull
    public k0.a<E> pollFirstEntry() {
        throw new UnsupportedOperationException();
    }

    @Override // com.google.common.collect.z0
    @CheckForNull
    public k0.a<E> pollLastEntry() {
        throw new UnsupportedOperationException();
    }

    @Override // com.google.common.collect.z0
    public z0<E> subMultiset(@ParametricNullness E r2, BoundType r3, @ParametricNullness E r4, BoundType r5) {
        return Multisets.p(delegate().subMultiset(r2, r3, r4, r5));
    }

    @Override // com.google.common.collect.z0
    public z0<E> tailMultiset(@ParametricNullness E r2, BoundType r3) {
        return Multisets.p(delegate().tailMultiset(r2, r3));
    }
}
