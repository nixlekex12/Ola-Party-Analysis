package com.google.common.collect;

import com.google.common.annotations.GwtCompatible;
import com.google.errorprone.annotations.CanIgnoreReturnValue;
import java.util.Comparator;
import java.util.SortedSet;
import javax.annotation.CheckForNull;

/* JADX INFO: loaded from: classes2.dex */
@GwtCompatible
@ElementTypesAreNonnullByDefault
public interface b1<K, V> extends w0<K, V> {
    @Override // com.google.common.collect.w0, com.google.common.collect.j0
    SortedSet<V> get(@ParametricNullness K r1);

    @Override // com.google.common.collect.w0, com.google.common.collect.j0
    @CanIgnoreReturnValue
    SortedSet<V> removeAll(@CheckForNull Object r1);

    @Override // com.google.common.collect.w0, com.google.common.collect.j0
    @CanIgnoreReturnValue
    SortedSet<V> replaceValues(@ParametricNullness K r1, Iterable<? extends V> r2);

    @CheckForNull
    Comparator<? super V> valueComparator();
}
