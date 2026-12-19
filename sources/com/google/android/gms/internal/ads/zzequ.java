package com.google.android.gms.internal.ads;

import java.util.concurrent.Executor;
import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.TimeUnit;

/* JADX INFO: loaded from: classes3.dex */
public final class zzequ implements zzexw {
    private final com.google.common.util.concurrent.m zza;
    private final Executor zzb;
    private final ScheduledExecutorService zzc;

    public zzequ(com.google.common.util.concurrent.m r1, Executor r2, ScheduledExecutorService r3) {
        this.zza = r1;
        this.zzb = r2;
        this.zzc = r3;
    }

    @Override // com.google.android.gms.internal.ads.zzexw
    public final int zza() {
        return 6;
    }

    @Override // com.google.android.gms.internal.ads.zzexw
    public final com.google.common.util.concurrent.m zzb() {
        com.google.common.util.concurrent.m r0 = zzgft.zzn(this.zza, new zzeqq(), this.zzb);
        zzbeg r1 = zzbep.zzmv;
        if (((Integer) com.google.android.gms.ads.internal.client.zzba.zzc().zza(r1)).intValue() <= 0) goto L6;
        r0 = zzgft.zzo(r0, ((Integer) com.google.android.gms.ads.internal.client.zzba.zzc().zza(r1)).intValue(), TimeUnit.MILLISECONDS, this.zzc);
    L6:
        return zzgft.zzf(r0, Throwable.class, new zzeqr(), this.zzb);
    }
}
