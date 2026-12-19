package com.google.common.collect;

import java.io.Serializable;
import java.util.Set;

/* JADX INFO: loaded from: classes2.dex */
final class MultimapBuilder$LinkedHashSetSupplier<V> implements com.google.common.base.s<Set<V>>, Serializable {
    private final int expectedValuesPerKey;

    MultimapBuilder$LinkedHashSetSupplier(int r2) {
        this.expectedValuesPerKey = m.b(r2, "expectedValuesPerKey");
    }

    @Override // com.google.common.base.s
    public /* bridge */ /* synthetic */ Object get() {
        return get();
    }

    @Override // com.google.common.base.s
    public Set<V> get() {
        return q0.f(this.expectedValuesPerKey);
    }
}
