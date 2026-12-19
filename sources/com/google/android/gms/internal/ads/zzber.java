package com.google.android.gms.internal.ads;

import android.os.StrictMode;

/* JADX INFO: loaded from: classes3.dex */
public final class zzber {
    public static Object zza(zzfyw r2) {
        StrictMode.ThreadPolicy r0 = StrictMode.getThreadPolicy();
        StrictMode.setThreadPolicy(new StrictMode.ThreadPolicy.Builder(r0).permitDiskReads().permitDiskWrites().build());     // Catch: Throwable -> L6
        Object r3 = r2.zza();     // Catch: Throwable -> L6
        StrictMode.setThreadPolicy(r0);
        return r3;
    L6:
        th = move-exception;
        StrictMode.setThreadPolicy(r0);
        throw th;
    }
}
