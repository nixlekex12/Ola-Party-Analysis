package com.tradplus.ads.common.util;

/* JADX INFO: loaded from: classes4.dex */
public class Visibility {
    private Visibility() {
    }

    public static boolean hasScreenVisibilityChanged(int r0, int r1) {
        if (isScreenVisible(r0) == isScreenVisible(r1)) goto L5;
        return true;
    L5:
        return false;
    }

    public static boolean isScreenVisible(int r0) {
        if (r0 != 0) goto L4;
        return true;
    L4:
        return false;
    }
}
