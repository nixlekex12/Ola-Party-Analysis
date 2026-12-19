package com.google.common.collect;

import com.google.common.annotations.GwtCompatible;
import com.google.errorprone.annotations.CanIgnoreReturnValue;
import java.util.List;
import javax.annotation.CheckForNull;

/* JADX INFO: loaded from: classes2.dex */
@GwtCompatible
@ElementTypesAreNonnullByDefault
public interface i0<K, V> extends j0<K, V> {
    @Override // com.google.common.collect.j0
    List<V> get(@ParametricNullness K r1);

    @Override // com.google.common.collect.j0
    @CanIgnoreReturnValue
    List<V> removeAll(@CheckForNull Object r1);

    @Override // com.google.common.collect.j0
    @CanIgnoreReturnValue
    List<V> replaceValues(@ParametricNullness K r1, Iterable<? extends V> r2);
}
