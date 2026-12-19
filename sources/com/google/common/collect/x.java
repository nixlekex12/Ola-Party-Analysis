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
public abstract class x<K, V> extends z implements j0<K, V> {
    protected x() {
    }

    public Map<K, Collection<V>> asMap() {
        return delegate().asMap();
    }

    public void clear() {
        delegate().clear();
    }

    @Override // com.google.common.collect.j0
    public boolean containsEntry(@CheckForNull Object r2, @CheckForNull Object r3) {
        return delegate().containsEntry(r2, r3);
    }

    @Override // com.google.common.collect.j0
    public boolean containsKey(@CheckForNull Object r2) {
        return delegate().containsKey(r2);
    }

    @Override // com.google.common.collect.j0
    public boolean containsValue(@CheckForNull Object r2) {
        return delegate().containsValue(r2);
    }

    @Override // com.google.common.collect.z
    protected abstract j0<K, V> delegate();

    @Override // com.google.common.collect.z
    protected /* bridge */ /* synthetic */ Object delegate() {
        return delegate();
    }

    public Collection<Map.Entry<K, V>> entries() {
        return delegate().entries();
    }

    @Override // com.google.common.collect.j0
    public boolean equals(@CheckForNull Object r2) {
        if (r2 != this) goto L4;
    L7:
        return true;
    L4:
        if (delegate().equals(r2) == true) goto L7;
        return false;
    }

    public Collection<V> get(@ParametricNullness K r2) {
        return delegate().get(r2);
    }

    @Override // com.google.common.collect.j0
    public int hashCode() {
        return delegate().hashCode();
    }

    @Override // com.google.common.collect.j0
    public boolean isEmpty() {
        return delegate().isEmpty();
    }

    public Set<K> keySet() {
        return delegate().keySet();
    }

    public k0<K> keys() {
        return delegate().keys();
    }

    @CanIgnoreReturnValue
    public boolean put(@ParametricNullness K r2, @ParametricNullness V r3) {
        return delegate().put(r2, r3);
    }

    @CanIgnoreReturnValue
    public boolean putAll(j0<? extends K, ? extends V> r2) {
        return delegate().putAll(r2);
    }

    @CanIgnoreReturnValue
    public boolean putAll(@ParametricNullness K r2, Iterable<? extends V> r3) {
        return delegate().putAll(r2, r3);
    }

    @CanIgnoreReturnValue
    public boolean remove(@CheckForNull Object r2, @CheckForNull Object r3) {
        return delegate().remove(r2, r3);
    }

    @CanIgnoreReturnValue
    public Collection<V> removeAll(@CheckForNull Object r2) {
        return delegate().removeAll(r2);
    }

    @CanIgnoreReturnValue
    public Collection<V> replaceValues(@ParametricNullness K r2, Iterable<? extends V> r3) {
        return delegate().replaceValues(r2, r3);
    }

    @Override // com.google.common.collect.j0
    public int size() {
        return delegate().size();
    }

    public Collection<V> values() {
        return delegate().values();
    }
}
