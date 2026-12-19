package com.google.common.collect;

import com.google.common.annotations.GwtCompatible;
import com.google.errorprone.annotations.CanIgnoreReturnValue;
import java.util.Collection;
import java.util.Map;
import java.util.Set;
import javax.annotation.CheckForNull;

/* JADX INFO: loaded from: classes2.dex */
@GwtCompatible
@ElementTypesAreNonnullByDefault
public abstract class e0<R, C, V> extends z implements c1<R, C, V> {
    protected e0() {
    }

    public Set<c1.a<R, C, V>> cellSet() {
        return delegate().cellSet();
    }

    public void clear() {
        delegate().clear();
    }

    public Map<R, V> column(@ParametricNullness C r2) {
        return delegate().column(r2);
    }

    public Set<C> columnKeySet() {
        return delegate().columnKeySet();
    }

    public Map<C, Map<R, V>> columnMap() {
        return delegate().columnMap();
    }

    @Override // com.google.common.collect.c1
    public boolean contains(@CheckForNull Object r2, @CheckForNull Object r3) {
        return delegate().contains(r2, r3);
    }

    @Override // com.google.common.collect.c1
    public boolean containsColumn(@CheckForNull Object r2) {
        return delegate().containsColumn(r2);
    }

    @Override // com.google.common.collect.c1
    public boolean containsRow(@CheckForNull Object r2) {
        return delegate().containsRow(r2);
    }

    @Override // com.google.common.collect.c1
    public boolean containsValue(@CheckForNull Object r2) {
        return delegate().containsValue(r2);
    }

    @Override // com.google.common.collect.z
    protected abstract c1<R, C, V> delegate();

    @Override // com.google.common.collect.z
    protected /* bridge */ /* synthetic */ Object delegate() {
        return delegate();
    }

    @Override // com.google.common.collect.c1
    public boolean equals(@CheckForNull Object r2) {
        if (r2 != this) goto L4;
    L7:
        return true;
    L4:
        if (delegate().equals(r2) == true) goto L7;
        return false;
    }

    @Override // com.google.common.collect.c1
    @CheckForNull
    public V get(@CheckForNull Object r2, @CheckForNull Object r3) {
        return delegate().get(r2, r3);
    }

    @Override // com.google.common.collect.c1
    public int hashCode() {
        return delegate().hashCode();
    }

    @Override // com.google.common.collect.c1
    public boolean isEmpty() {
        return delegate().isEmpty();
    }

    @CanIgnoreReturnValue
    @CheckForNull
    public V put(@ParametricNullness R r2, @ParametricNullness C r3, @ParametricNullness V r4) {
        return delegate().put(r2, r3, r4);
    }

    public void putAll(c1<? extends R, ? extends C, ? extends V> r2) {
        delegate().putAll(r2);
    }

    @CanIgnoreReturnValue
    @CheckForNull
    public V remove(@CheckForNull Object r2, @CheckForNull Object r3) {
        return delegate().remove(r2, r3);
    }

    public Map<C, V> row(@ParametricNullness R r2) {
        return delegate().row(r2);
    }

    public Set<R> rowKeySet() {
        return delegate().rowKeySet();
    }

    public Map<R, Map<C, V>> rowMap() {
        return delegate().rowMap();
    }

    @Override // com.google.common.collect.c1
    public int size() {
        return delegate().size();
    }

    public Collection<V> values() {
        return delegate().values();
    }
}
