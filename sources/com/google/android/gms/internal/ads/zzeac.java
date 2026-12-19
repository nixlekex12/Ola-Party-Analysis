package com.google.android.gms.internal.ads;

import android.os.Binder;
import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.TimeUnit;

/* JADX INFO: loaded from: classes3.dex */
public final class zzeac {
    private final ScheduledExecutorService zza;
    private final zzgge zzb;
    private final zzgge zzc;
    private final zzeau zzd;
    private final zzhkj zze;

    public zzeac(ScheduledExecutorService r1, zzgge r2, zzgge r3, zzeau r4, zzhkj r5) {
        this.zza = r1;
        this.zzb = r2;
        this.zzc = r3;
        this.zzd = r4;
        this.zze = r5;
    }

    /* JADX WARN: Multi-variable type inference failed */
    final /* synthetic */ zzebi zza(zzbxu r4) throws Exception {
        return (zzebi) this.zzd.zza(r4).get(((Integer) com.google.android.gms.ads.internal.client.zzba.zzc().zza(zzbep.zzfF)).intValue(), TimeUnit.SECONDS);
    }

    final /* synthetic */ com.google.common.util.concurrent.m zzb(final zzbxu r1, int r2, Throwable r3) throws Exception {
        return zzgft.zzn(((zzedq) this.zze.zzb()).zzd(r1, r2), new zzdzz(r1), this.zzb);
    }

    public final com.google.common.util.concurrent.m zzc(final zzbxu r7) {
        String r0 = r7.zzd;
        com.google.android.gms.ads.internal.zzu.zzp();
        if (com.google.android.gms.ads.internal.util.zzt.zzC(r0) == false) goto L6;
        com.google.common.util.concurrent.m r1 = zzgft.zzg(new zzebh(1));
    L9:
        final int r2 = Binder.getCallingUid();
        return zzgft.zzf((zzgfk) zzgft.zzo(zzgfk.zzu(r1), ((Integer) com.google.android.gms.ads.internal.client.zzba.zzc().zza(zzbep.zzfF)).intValue(), TimeUnit.SECONDS, this.zza), Throwable.class, new zzeab(this, r7, r2), this.zzb);
    L6:
        if (((Boolean) com.google.android.gms.ads.internal.client.zzba.zzc().zza(zzbep.zzhH)).booleanValue() == false) goto L8;
        r1 = this.zzc.zzb(new zzeaa(this, r7));
        goto L9
    L8:
        r1 = this.zzd.zza(r7);
        goto L9
    }
}
