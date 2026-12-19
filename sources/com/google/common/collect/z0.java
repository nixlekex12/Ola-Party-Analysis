package com.google.common.collect;

import com.google.common.annotations.GwtCompatible;
import java.util.Comparator;
import java.util.NavigableSet;
import java.util.Set;
import javax.annotation.CheckForNull;

/* JADX INFO: loaded from: classes2.dex */
@GwtCompatible
@ElementTypesAreNonnullByDefault
public interface z0<E> extends k0, x0<E> {
    Comparator<? super E> comparator();

    z0<E> descendingMultiset();

    @Override // com.google.common.collect.k0
    NavigableSet<E> elementSet();

    @Override // com.google.common.collect.k0
    Set<k0.a<E>> entrySet();

    @CheckForNull
    k0.a<E> firstEntry();

    z0<E> headMultiset(@ParametricNullness E r1, BoundType r2);

    @CheckForNull
    k0.a<E> lastEntry();

    @CheckForNull
    k0.a<E> pollFirstEntry();

    @CheckForNull
    k0.a<E> pollLastEntry();

    z0<E> subMultiset(@ParametricNullness E r1, BoundType r2, @ParametricNullness E r3, BoundType r4);

    z0<E> tailMultiset(@ParametricNullness E r1, BoundType r2);
}
