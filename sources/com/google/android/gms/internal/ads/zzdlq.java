package com.google.android.gms.internal.ads;

import androidx.annotation.Nullable;

/* JADX INFO: loaded from: classes3.dex */
public final class zzdlq {

    @Nullable
    private zzbhs zza;

    public zzdlq(zzdlc r1) {
        this.zza = r1;
    }

    @Nullable
    public final synchronized zzbhs zza() {
        monitor-enter(this);
        zzbhs r0 = this.zza;     // Catch: Throwable -> L6
        monitor-exit(this);
        return r0;
    L6:
        th = move-exception;
        throw th;
    }

    public final synchronized void zzb(@Nullable zzbhs r1) {
        monitor-enter(this);
        this.zza = r1;     // Catch: Throwable -> L6
        monitor-exit(this);
        return;
    L6:
        th = move-exception;
        throw th;
    }
}
