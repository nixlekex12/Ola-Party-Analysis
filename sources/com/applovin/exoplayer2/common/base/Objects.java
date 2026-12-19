package com.applovin.exoplayer2.common.base;

import java.util.Arrays;

/* JADX INFO: loaded from: classes.dex */
public final class Objects extends c {
    private Objects() {
    }

    public static boolean equal(Object r0, Object r1) {
        if (r0 == r1) goto L8;
        if (r0 != null) goto L5;
    L7:
        return false;
    L5:
        if (r0.equals(r1) == false) goto L7;
    L8:
        return true;
    }

    public static int hashCode(Object... r0) {
        return Arrays.hashCode(r0);
    }
}
