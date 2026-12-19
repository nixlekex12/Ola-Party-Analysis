package com.google.android.gms.ads.internal.util;

import com.google.android.gms.internal.ads.zzcci;
import com.google.common.util.concurrent.m;

/* JADX INFO: loaded from: classes2.dex */
public abstract class zzb {
    private final Runnable zza;
    private volatile Thread zzb;

    public zzb() {
        this.zza = new zza(this);
    }

    static /* bridge */ /* synthetic */ void zzc(zzb r0, Thread r1) {
        r0.zzb = r1;
    }

    public abstract void zza();

    public m zzb() {
        return zzcci.zza.zza(this.zza);
    }
}
