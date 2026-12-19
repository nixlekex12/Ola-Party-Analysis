package com.google.android.gms.common.util;

import com.google.android.gms.common.annotation.KeepForSdk;

/* JADX INFO: loaded from: classes2.dex */
@KeepForSdk
public final class GmsVersion {
    private GmsVersion() {
    }

    @KeepForSdk
    public static boolean isAtLeastFenacho(int r1) {
        if (r1 < 3200000) goto L6;
        return true;
    L6:
        return false;
    }
}
