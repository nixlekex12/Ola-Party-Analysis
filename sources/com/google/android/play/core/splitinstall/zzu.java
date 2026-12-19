package com.google.android.play.core.splitinstall;

import android.content.Context;
import com.google.android.play.core.splitinstall.internal.zzbr;

/* JADX INFO: loaded from: classes3.dex */
public final class zzu {
    private static zzp zza;

    public static synchronized zzp zza(Context r3) {
        monitor-enter(zzu.class);
    L10:
        th = move-exception;
        throw th;
    L5:
        if (zza != null) goto L7;
        zzc r1 = new zzc(null);     // Catch: Throwable -> L10
        r1.zza(new zzac(zzbr.zza(r3)));     // Catch: Throwable -> L10
        zza = r1.zzb();     // Catch: Throwable -> L10
    L7:
        zzp r4 = zza;     // Catch: Throwable -> L10
        monitor-exit(zzu.class);
        return r4;
    }
}
