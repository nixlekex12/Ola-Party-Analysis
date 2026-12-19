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
@GwtCompatible
@DoNotMock
@ElementTypesAreNonnullByDefault
public interface c1<R, C, V> {

    public interface a<R, C, V> {
        @ParametricNullness
        C getColumnKey();

        @ParametricNullness
        R getRowKey();

        @ParametricNullness
        V getValue();
    }

    Set<a<R, C, V>> cellSet();

    void clear();

    Map<R, V> column(@ParametricNullness C r1);

    Set<C> columnKeySet();

    Map<C, Map<R, V>> columnMap();

    boolean contains(@CheckForNull @CompatibleWith Object r1, @CheckForNull @CompatibleWith Object r2);

    boolean containsColumn(@CheckForNull @CompatibleWith Object r1);

    boolean containsRow(@CheckForNull @CompatibleWith Object r1);

    boolean containsValue(@CheckForNull @CompatibleWith Object r1);

    boolean equals(@CheckForNull Object r1);

    @CheckForNull
    V get(@CheckForNull @CompatibleWith Object r1, @CheckForNull @CompatibleWith Object r2);

    int hashCode();

    boolean isEmpty();

    @CanIgnoreReturnValue
    @CheckForNull
    V put(@ParametricNullness R r1, @ParametricNullness C r2, @ParametricNullness V r3);

    void putAll(c1<? extends R, ? extends C, ? extends V> r1);

    @CanIgnoreReturnValue
    @CheckForNull
    V remove(@CheckForNull @CompatibleWith Object r1, @CheckForNull @CompatibleWith Object r2);

    Map<C, V> row(@ParametricNullness R r1);

    Set<R> rowKeySet();

    Map<R, Map<C, V>> rowMap();

    int size();

    Collection<V> values();
}
