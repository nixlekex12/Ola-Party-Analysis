package com.google.common.collect;

import com.google.common.annotations.GwtCompatible;
import com.google.errorprone.annotations.CanIgnoreReturnValue;
import com.google.errorprone.annotations.CompatibleWith;
import com.google.errorprone.annotations.DoNotMock;
import java.util.Collection;
import java.util.Map;
import java.util.Set;
import javax.annotation.CheckForNull;

/* JADX INFO: loaded from: classes2.dex */
@DoNotMock
@GwtCompatible
@ElementTypesAreNonnullByDefault
public interface j0<K, V> {
    Map<K, Collection<V>> asMap();

    void clear();

    boolean containsEntry(@CheckForNull @CompatibleWith Object r1, @CheckForNull @CompatibleWith Object r2);

    boolean containsKey(@CheckForNull @CompatibleWith Object r1);

    boolean containsValue(@CheckForNull @CompatibleWith Object r1);

    Collection<Map.Entry<K, V>> entries();

    boolean equals(@CheckForNull Object r1);

    Collection<V> get(@ParametricNullness K r1);

    int hashCode();

    boolean isEmpty();

    Set<K> keySet();

    k0<K> keys();

    @CanIgnoreReturnValue
    boolean put(@ParametricNullness K r1, @ParametricNullness V r2);

    @CanIgnoreReturnValue
    boolean putAll(j0<? extends K, ? extends V> r1);

    @CanIgnoreReturnValue
    boolean putAll(@ParametricNullness K r1, Iterable<? extends V> r2);

    @CanIgnoreReturnValue
    boolean remove(@CheckForNull @CompatibleWith Object r1, @CheckForNull @CompatibleWith Object r2);

    @CanIgnoreReturnValue
    Collection<V> removeAll(@CheckForNull @CompatibleWith Object r1);

    @CanIgnoreReturnValue
    Collection<V> replaceValues(@ParametricNullness K r1, Iterable<? extends V> r2);

    int size();

    Collection<V> values();
}
