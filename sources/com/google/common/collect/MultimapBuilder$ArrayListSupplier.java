package com.google.common.collect;

import java.io.Serializable;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: loaded from: classes2.dex */
final class MultimapBuilder$ArrayListSupplier<V> implements com.google.common.base.s<List<V>>, Serializable {
    private final int expectedValuesPerKey;

    MultimapBuilder$ArrayListSupplier(int r2) {
        this.expectedValuesPerKey = m.b(r2, "expectedValuesPerKey");
    }

    @Override // com.google.common.base.s
    public /* bridge */ /* synthetic */ Object get() {
        return get();
    }

    @Override // com.google.common.base.s
    public List<V> get() {
        return new ArrayList(this.expectedValuesPerKey);
    }
}
