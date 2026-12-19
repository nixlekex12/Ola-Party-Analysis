package com.google.android.gms.common.util;

import android.os.Looper;

/* JADX INFO: loaded from: classes2.dex */
public final class zzb {
    public static boolean zza() {
        if (Looper.getMainLooper() != Looper.myLooper()) goto L6;
        return true;
    L6:
        return false;
    }
}
