package com.google.common.collect;

import com.google.common.annotations.GwtCompatible;
import java.util.Map;
import java.util.SortedMap;
import java.util.SortedSet;

/* JADX INFO: loaded from: classes2.dex */
@GwtCompatible
@ElementTypesAreNonnullByDefault
public interface u0<R, C, V> extends c1<R, C, V> {
    @Override // com.google.common.collect.c1
    SortedSet<R> rowKeySet();

    @Override // com.google.common.collect.c1
    SortedMap<R, Map<C, V>> rowMap();
}
