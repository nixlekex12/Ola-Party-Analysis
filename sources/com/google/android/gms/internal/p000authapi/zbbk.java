package com.google.android.gms.internal.p000authapi;

import android.os.Build;

/* JADX INFO: loaded from: classes3.dex */
public final class zbbk {
    public static final int zba = 0;

    static {
        if (Build.VERSION.SDK_INT < 31) goto L5;
        int r0 = 33554432;
    L6:
        zba = r0;
        return;
    L5:
        r0 = 0;
        goto L6
    }
}
