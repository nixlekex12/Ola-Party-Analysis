package com.google.android.gms.internal.measurement;

import android.os.Build;

/* JADX INFO: loaded from: classes3.dex */
public final class zzha {
    private static volatile boolean zza;

    static {
        zza = !zza();
    }

    public static boolean zza() {
        if (Build.VERSION.SDK_INT < 24) goto L6;
        return true;
    L6:
        return false;
    }
}
