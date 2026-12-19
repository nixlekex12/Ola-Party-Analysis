package com.google.common.hash;

import com.google.errorprone.annotations.Immutable;

/* JADX INFO: loaded from: classes2.dex */
@Immutable
@ElementTypesAreNonnullByDefault
public interface e {
    <T> HashCode hashObject(@ParametricNullness T r1, Funnel<? super T> r2);

    f newHasher();
}
