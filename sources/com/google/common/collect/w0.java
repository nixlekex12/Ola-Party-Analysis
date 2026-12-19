package com.google.common.collect;

import com.google.common.annotations.GwtCompatible;
import com.google.errorprone.annotations.CanIgnoreReturnValue;
import java.util.Map;
import java.util.Set;
import javax.annotation.CheckForNull;

/* JADX INFO: loaded from: classes2.dex */
@GwtCompatible
@ElementTypesAreNonnullByDefault
public interface w0<K, V> extends j0<K, V> {
    @Override // com.google.common.collect.j0
    Set<Map.Entry<K, V>> entries();

    @Override // com.google.common.collect.j0
    Set<V> get(@ParametricNullness K r1);

    @Override // com.google.common.collect.j0
    @CanIgnoreReturnValue
    Set<V> removeAll(@CheckForNull Object r1);

    @Override // com.google.common.collect.j0
    @CanIgnoreReturnValue
    Set<V> replaceValues(@ParametricNullness K r1, Iterable<? extends V> r2);
}
