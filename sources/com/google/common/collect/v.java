package com.google.common.collect;

import com.google.common.annotations.Beta;
import com.google.common.annotations.GwtCompatible;
import com.google.errorprone.annotations.CanIgnoreReturnValue;
import java.util.Collection;
import java.util.Iterator;
import java.util.Map;
import java.util.Set;
import javax.annotation.CheckForNull;

/* JADX INFO: loaded from: classes2.dex */
@GwtCompatible
@ElementTypesAreNonnullByDefault
public abstract class v<K, V> extends z implements Map<K, V> {
    protected v() {
    }

    public void clear() {
        delegate().clear();
    }

    @Override // java.util.Map
    public boolean containsKey(@CheckForNull Object r2) {
        return delegate().containsKey(r2);
    }

    public boolean containsValue(@CheckForNull Object r2) {
        return delegate().containsValue(r2);
    }

    @Override // com.google.common.collect.z
    protected /* bridge */ /* synthetic */ Object delegate() {
        return delegate();
    }

    @Override // com.google.common.collect.z
    protected abstract Map<K, V> delegate();

    public Set<Map.Entry<K, V>> entrySet() {
        return delegate().entrySet();
    }

    @Override // java.util.Map
    public boolean equals(@CheckForNull Object r2) {
        if (r2 != this) goto L4;
    L7:
        return true;
    L4:
        if (delegate().equals(r2) == true) goto L7;
        return false;
    }

    @Override // java.util.Map
    @CheckForNull
    public V get(@CheckForNull Object r2) {
        return delegate().get(r2);
    }

    @Override // java.util.Map
    public int hashCode() {
        return delegate().hashCode();
    }

    @Override // java.util.Map
    public boolean isEmpty() {
        return delegate().isEmpty();
    }

    public Set<K> keySet() {
        return delegate().keySet();
    }

    @CanIgnoreReturnValue
    @CheckForNull
    public V put(@ParametricNullness K r2, @ParametricNullness V r3) {
        return delegate().put(r2, r3);
    }

    public void putAll(Map<? extends K, ? extends V> r2) {
        delegate().putAll(r2);
    }

    @CanIgnoreReturnValue
    @CheckForNull
    public V remove(@CheckForNull Object r2) {
        return delegate().remove(r2);
    }

    @Override // java.util.Map
    public int size() {
        return delegate().size();
    }

    protected void standardClear() {
        Iterators.d(entrySet().iterator());
    }

    @Beta
    protected boolean standardContainsKey(@CheckForNull Object r1) {
        return Maps.g(this, r1);
    }

    protected boolean standardContainsValue(@CheckForNull Object r1) {
        return Maps.h(this, r1);
    }

    protected boolean standardEquals(@CheckForNull Object r1) {
        return Maps.i(this, r1);
    }

    protected int standardHashCode() {
        return Sets.b(entrySet());
    }

    protected boolean standardIsEmpty() {
        return !entrySet().iterator().hasNext();
    }

    protected void standardPutAll(Map<? extends K, ? extends V> r1) {
        Maps.u(this, r1);
    }

    @Beta
    @CheckForNull
    protected V standardRemove(@CheckForNull Object r4) {
        Iterator<Map.Entry<K, V>> r0 = entrySet().iterator();
    L4:
        if (r0.hasNext() == false) goto L9;
        Map.Entry<K, V> r1 = r0.next();
        if (com.google.common.base.l.a(r1.getKey(), r4) == false) goto L4;
        V r5 = r1.getValue();
        r0.remove();
        return r5;
    L9:
        return null;
    }

    protected String standardToString() {
        return Maps.z(this);
    }

    public Collection<V> values() {
        return delegate().values();
    }
}
