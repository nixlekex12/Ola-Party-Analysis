package com.google.android.gms.internal.base;

import android.os.Build;

/* JADX INFO: loaded from: classes3.dex */
public final class zap {
    public static final int zaa = 0;

    static {
        if (Build.VERSION.SDK_INT < 31) goto L5;
        int r0 = 33554432;
    L6:
        zaa = r0;
        return;
    L5:
        r0 = 0;
        goto L6
    }
}
