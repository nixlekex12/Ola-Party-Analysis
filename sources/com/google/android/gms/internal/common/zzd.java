package com.google.android.gms.internal.common;

import android.os.Build;

/* JADX INFO: loaded from: classes3.dex */
public final class zzd {
    public static final int zza = 0;

    static {
        if (Build.VERSION.SDK_INT < 23) goto L5;
        int r0 = 67108864;
    L6:
        zza = r0;
        return;
    L5:
        r0 = 0;
        goto L6
    }
}
