package com.google.common.collect;

import com.google.common.annotations.Beta;
import com.google.common.annotations.GwtCompatible;
import java.util.Comparator;
import java.util.Map;
import java.util.SortedMap;
import javax.annotation.CheckForNull;

/* JADX INFO: loaded from: classes2.dex */
@GwtCompatible
@ElementTypesAreNonnullByDefault
public abstract class c0<K, V> extends v<K, V> implements SortedMap<K, V> {
    protected c0() {
    }

    static int unsafeCompare(@CheckForNull Comparator<?> r0, @CheckForNull Object r1, @CheckForNull Object r2) {
        if (r0 != null) goto L6;
        return ((Comparable) r1).compareTo(r2);
    L6:
        return r0.compare(r1, r2);
    }

    @Override // java.util.SortedMap
    @CheckForNull
    public Comparator<? super K> comparator() {
        return delegate().comparator();
    }

    @Override // com.google.common.collect.v, com.google.common.collect.z
    protected /* bridge */ /* synthetic */ Object delegate() {
        return delegate();
    }

    @Override // com.google.common.collect.v, com.google.common.collect.z
    protected /* bridge */ /* synthetic */ Map delegate() {
        return delegate();
    }

    @Override // com.google.common.collect.v, com.google.common.collect.z
    protected abstract SortedMap<K, V> delegate();

    @Override // java.util.SortedMap
    @ParametricNullness
    public K firstKey() {
        return delegate().firstKey();
    }

    public SortedMap<K, V> headMap(@ParametricNullness K r2) {
        return delegate().headMap(r2);
    }

    @Override // java.util.SortedMap
    @ParametricNullness
    public K lastKey() {
        return delegate().lastKey();
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.google.common.collect.v
    @Beta
    protected boolean standardContainsKey(@CheckForNull Object r4) {
        K r1 = tailMap(r4).firstKey();     // Catch: Throwable -> L7
        if (unsafeCompare(comparator(), r1, r4) != 0) goto L10;
        return true;
    L10:
        return false;
    L11:
        return false;
    }

    @Beta
    protected SortedMap<K, V> standardSubMap(K r3, K r4) {
        if (unsafeCompare(comparator(), r3, r4) > 0) goto L5;
        boolean r0 = true;
    L6:
        com.google.common.base.o.e(r0, "fromKey must be <= toKey");
        return tailMap(r3).headMap(r4);
    L5:
        r0 = false;
        goto L6
    }

    public SortedMap<K, V> subMap(@ParametricNullness K r2, @ParametricNullness K r3) {
        return delegate().subMap(r2, r3);
    }

    public SortedMap<K, V> tailMap(@ParametricNullness K r2) {
        return delegate().tailMap(r2);
    }
}
