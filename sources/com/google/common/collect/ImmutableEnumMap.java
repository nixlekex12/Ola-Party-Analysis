package com.google.common.collect;

import com.google.common.annotations.GwtCompatible;
import java.io.Serializable;
import java.lang.Enum;
import java.util.EnumMap;
import java.util.Map;
import javax.annotation.CheckForNull;

/* JADX INFO: loaded from: classes2.dex */
@GwtCompatible
@ElementTypesAreNonnullByDefault
final class ImmutableEnumMap<K extends Enum<K>, V> extends ImmutableMap.IteratorBasedImmutableMap<K, V> {
    private final transient EnumMap<K, V> delegate;

    private static class EnumSerializedForm<K extends Enum<K>, V> implements Serializable {
        private static final long serialVersionUID = 0;
        final EnumMap<K, V> delegate;

        EnumSerializedForm(EnumMap<K, V> r1) {
            this.delegate = r1;
        }

        Object readResolve() {
            return new ImmutableEnumMap(this.delegate, null);
        }
    }

    static /* synthetic */ class a {
    }

    private ImmutableEnumMap(EnumMap<K, V> r1) {
        this.delegate = r1;
        com.google.common.base.o.d(!r1.isEmpty());
    }

    /* synthetic */ ImmutableEnumMap(EnumMap r1, a r2) {
        this(r1);
    }

    static <K extends Enum<K>, V> ImmutableMap<K, V> asImmutable(EnumMap<K, V> r2) {
        int r0 = r2.size();
        if (r0 == 0) goto L11;
        if (r0 != 1) goto L7;
        Map.Entry r3 = (Map.Entry) g0.h(r2.entrySet());
        return ImmutableMap.of((Enum) r3.getKey(), r3.getValue());
    L7:
        return new ImmutableEnumMap(r2);
    L11:
        return ImmutableMap.of();
    }

    @Override // com.google.common.collect.ImmutableMap, java.util.Map
    public boolean containsKey(@CheckForNull Object r2) {
        return this.delegate.containsKey(r2);
    }

    @Override // com.google.common.collect.ImmutableMap.IteratorBasedImmutableMap
    h1<Map.Entry<K, V>> entryIterator() {
        return Maps.G(this.delegate.entrySet().iterator());
    }

    @Override // com.google.common.collect.ImmutableMap, java.util.Map
    public boolean equals(@CheckForNull Object r2) {
        if (r2 != this) goto L6;
        return true;
    L6:
        if ((r2 instanceof ImmutableEnumMap) == false) goto L9;
        r2 = ((ImmutableEnumMap) r2).delegate;
    L9:
        return this.delegate.equals(r2);
    }

    @Override // com.google.common.collect.ImmutableMap, java.util.Map
    @CheckForNull
    public V get(@CheckForNull Object r2) {
        return this.delegate.get(r2);
    }

    @Override // com.google.common.collect.ImmutableMap
    boolean isPartialView() {
        return false;
    }

    @Override // com.google.common.collect.ImmutableMap
    h1<K> keyIterator() {
        return Iterators.x(this.delegate.keySet().iterator());
    }

    @Override // java.util.Map
    public int size() {
        return this.delegate.size();
    }

    @Override // com.google.common.collect.ImmutableMap
    Object writeReplace() {
        return new EnumSerializedForm(this.delegate);
    }
}
