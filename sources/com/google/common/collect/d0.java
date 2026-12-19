package com.google.common.collect;

import com.google.common.annotations.Beta;
import com.google.common.annotations.GwtCompatible;
import java.util.Collection;
import java.util.Comparator;
import java.util.Iterator;
import java.util.Set;
import java.util.SortedSet;
import javax.annotation.CheckForNull;

/* JADX INFO: loaded from: classes2.dex */
@GwtCompatible
@ElementTypesAreNonnullByDefault
public abstract class d0<E> extends b0<E> implements SortedSet<E> {
    protected d0() {
    }

    @Override // java.util.SortedSet
    @CheckForNull
    public Comparator<? super E> comparator() {
        return delegate().comparator();
    }

    @Override // com.google.common.collect.b0, com.google.common.collect.s, com.google.common.collect.z
    protected /* bridge */ /* synthetic */ Object delegate() {
        return delegate();
    }

    @Override // com.google.common.collect.b0, com.google.common.collect.s, com.google.common.collect.z
    protected /* bridge */ /* synthetic */ Collection delegate() {
        return delegate();
    }

    @Override // com.google.common.collect.b0, com.google.common.collect.s, com.google.common.collect.z
    protected /* bridge */ /* synthetic */ Set delegate() {
        return delegate();
    }

    @Override // com.google.common.collect.b0, com.google.common.collect.s, com.google.common.collect.z
    protected abstract SortedSet<E> delegate();

    @Override // java.util.SortedSet
    @ParametricNullness
    public E first() {
        return delegate().first();
    }

    @Override // java.util.SortedSet
    public SortedSet<E> headSet(@ParametricNullness E r2) {
        return delegate().headSet(r2);
    }

    @Override // java.util.SortedSet
    @ParametricNullness
    public E last() {
        return delegate().last();
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.google.common.collect.s
    @Beta
    protected boolean standardContains(@CheckForNull Object r4) {
        E r1 = tailSet(r4).first();     // Catch: Throwable -> L7
        if (c0.unsafeCompare(comparator(), r1, r4) != 0) goto L10;
        return true;
    L10:
        return false;
    L11:
        return false;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.google.common.collect.s
    @Beta
    protected boolean standardRemove(@CheckForNull Object r5) {
        Iterator<E> r1 = tailSet(r5).iterator();     // Catch: Throwable -> L11
        if (r1.hasNext() == false) goto L10;
        E r2 = r1.next();     // Catch: Throwable -> L11
        if (c0.unsafeCompare(comparator(), r2, r5) != 0) goto L10;
        r1.remove();     // Catch: Throwable -> L11
        return true;
    L10:
        return false;
    }

    @Beta
    protected SortedSet<E> standardSubSet(@ParametricNullness E r1, @ParametricNullness E r2) {
        return tailSet(r1).headSet(r2);
    }

    @Override // java.util.SortedSet
    public SortedSet<E> subSet(@ParametricNullness E r2, @ParametricNullness E r3) {
        return delegate().subSet(r2, r3);
    }

    @Override // java.util.SortedSet
    public SortedSet<E> tailSet(@ParametricNullness E r2) {
        return delegate().tailSet(r2);
    }
}
