package com.google.common.primitives;

import com.google.common.annotations.GwtIncompatible;
import com.google.common.base.o;
import com.google.errorprone.annotations.CanIgnoreReturnValue;
import com.inmobi.commons.core.configs.AdConfig;

/* JADX INFO: loaded from: classes2.dex */
@ElementTypesAreNonnullByDefault
@GwtIncompatible
public final class f {
    @CanIgnoreReturnValue
    public static byte a(long r5) {
        if ((r5 >> 8) != 0) goto L5;
        boolean r0 = true;
    L6:
        o.h(r0, "out of range: %s", r5);
        return (byte) r5;
    L5:
        r0 = false;
        goto L6
    }

    public static int b(byte r0, byte r1) {
        return c(r0) - c(r1);
    }

    public static int c(byte r0) {
        return r0 & AdConfig.NETWORK_LOAD_LIMIT_DISABLED;
    }
}
