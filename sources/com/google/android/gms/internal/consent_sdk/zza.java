package com.google.android.gms.internal.consent_sdk;

import android.app.Application;
import android.content.Context;
import androidx.annotation.GuardedBy;

/* JADX INFO: loaded from: classes3.dex */
public abstract class zza {

    @GuardedBy
    private static zza zza;

    public zza() {
    }

    public static zza zza(Context r3) {
        monitor-enter(zza.class);
    L10:
        th = move-exception;
        throw th;
    L5:
        if (zza != null) goto L7;
        zzai r1 = new zzai(null);     // Catch: Throwable -> L10
        r1.zzb((Application) r3.getApplicationContext());     // Catch: Throwable -> L10
        zza = r1.zza();     // Catch: Throwable -> L10
    L7:
        zza r4 = zza;     // Catch: Throwable -> L10
        monitor-exit(zza.class);     // Catch: Throwable -> L10
        return r4;
    }

    public abstract zzj zzb();

    public abstract zzbn zzc();
}
