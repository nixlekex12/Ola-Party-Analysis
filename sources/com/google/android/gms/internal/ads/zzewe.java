package com.google.android.gms.internal.ads;

import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.TimeUnit;

/* JADX INFO: loaded from: classes3.dex */
public final class zzewe implements zzexw {
    private final zzexw zza;
    private final long zzb;
    private final ScheduledExecutorService zzc;

    public zzewe(zzexw r1, long r2, ScheduledExecutorService r4) {
        this.zza = r1;
        this.zzb = r2;
        this.zzc = r4;
    }

    @Override // com.google.android.gms.internal.ads.zzexw
    public final int zza() {
        return this.zza.zza();
    }

    @Override // com.google.android.gms.internal.ads.zzexw
    public final com.google.common.util.concurrent.m zzb() {
        com.google.common.util.concurrent.m r0 = this.zza.zzb();
        TimeUnit r1 = TimeUnit.MILLISECONDS;
        zzbeg r2 = zzbep.zzci;
        if (((Boolean) com.google.android.gms.ads.internal.client.zzba.zzc().zza(r2)).booleanValue() == false) goto L5;
        r1 = TimeUnit.MICROSECONDS;
    L5:
        long r3 = this.zzb;
        if (r3 <= 0) goto L9;
        r0 = zzgft.zzo(r0, r3, r1, this.zzc);
    L9:
        return zzgft.zzf(r0, Throwable.class, new zzewd(this), zzcci.zzf);
    }

    final /* synthetic */ com.google.common.util.concurrent.m zzc(Throwable r5) throws Exception {
        if (((Boolean) com.google.android.gms.ads.internal.client.zzba.zzc().zza(zzbep.zzch)).booleanValue() == false) goto L6;
        zzexw r0 = this.zza;
        com.google.android.gms.ads.internal.zzu.zzo().zzw(r5, "OptionalSignalTimeout:" + r0.zza());
    L6:
        return zzgft.zzh(null);
    }
}
