package com.google.common.collect;

import java.io.Serializable;
import java.util.Comparator;
import java.util.SortedSet;
import java.util.TreeSet;

/* JADX INFO: loaded from: classes2.dex */
final class MultimapBuilder$TreeSetSupplier<V> implements com.google.common.base.s<SortedSet<V>>, Serializable {
    private final Comparator<? super V> comparator;

    MultimapBuilder$TreeSetSupplier(Comparator<? super V> r1) {
        this.comparator = (Comparator) com.google.common.base.o.p(r1);
    }

    @Override // com.google.common.base.s
    public /* bridge */ /* synthetic */ Object get() {
        return get();
    }

    @Override // com.google.common.base.s
    public SortedSet<V> get() {
        return new TreeSet(this.comparator);
    }
}
