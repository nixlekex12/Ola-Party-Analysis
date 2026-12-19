package com.google.common.util.concurrent;

import com.google.common.annotations.GwtCompatible;
import javax.annotation.CheckForNull;

/* JADX INFO: loaded from: classes2.dex */
@ElementTypesAreNonnullByDefault
@GwtCompatible
final class p {
    @ParametricNullness
    static <T> T a(@CheckForNull T r0) {
        return r0;
    }

    @ParametricNullness
    static <T> T b() {
        return null;
    }
}
