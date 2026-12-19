package com.google.common.collect;

import java.io.Serializable;
import java.lang.Enum;
import java.util.EnumSet;
import java.util.Set;

/* JADX INFO: loaded from: classes2.dex */
final class MultimapBuilder$EnumSetSupplier<V extends Enum<V>> implements com.google.common.base.s<Set<V>>, Serializable {
    private final Class<V> clazz;

    MultimapBuilder$EnumSetSupplier(Class<V> r1) {
        this.clazz = (Class) com.google.common.base.o.p(r1);
    }

    @Override // com.google.common.base.s
    public /* bridge */ /* synthetic */ Object get() {
        return get();
    }

    @Override // com.google.common.base.s
    public Set<V> get() {
        return EnumSet.noneOf(this.clazz);
    }
}
