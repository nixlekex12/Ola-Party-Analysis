package com.google.common.base;

import com.google.common.annotations.GwtCompatible;
import com.google.errorprone.annotations.CanIgnoreReturnValue;
import javax.annotation.CheckForNull;

/* JADX INFO: loaded from: classes.dex */
@GwtCompatible
@ElementTypesAreNonnullByDefault
public interface p<T> {
    @CanIgnoreReturnValue
    boolean apply(@ParametricNullness T r1);

    boolean equals(@CheckForNull Object r1);
}
