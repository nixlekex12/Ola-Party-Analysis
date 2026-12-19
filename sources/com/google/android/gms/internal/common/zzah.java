package com.google.android.gms.internal.common;

import com.google.errorprone.annotations.CanIgnoreReturnValue;
import org.jspecify.nullness.NullMarked;

/* JADX INFO: loaded from: classes3.dex */
@NullMarked
public final class zzah {
    @CanIgnoreReturnValue
    static Object[] zza(Object[] r2, int r3) {
        int r0 = 0;
    L3:
        if (r0 >= r3) goto L9;
        if (r2[r0] == null) goto L8;
        r0 = r0 + 1;
        goto L3
    L8:
        throw new NullPointerException("at index " + r0);
    L9:
        return r2;
    }
}
