package com.google.android.gms.internal.ads;

import android.os.Binder;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.TimeUnit;

/* JADX INFO: loaded from: classes3.dex */
public final class zzdzi {
    private final zzgge zza;
    private final zzgge zzb;
    private final zzeap zzc;
    private final zzhkj zzd;

    public zzdzi(zzgge r1, zzgge r2, zzeap r3, zzhkj r4) {
        this.zza = r1;
        this.zzb = r2;
        this.zzc = r3;
        this.zzd = r4;
    }

    /* JADX WARN: Multi-variable type inference failed */
    final /* synthetic */ zzebi zza(zzbxu r4) throws Exception {
        return (zzebi) this.zzc.zza(r4).get(((Integer) com.google.android.gms.ads.internal.client.zzba.zzc().zza(zzbep.zzfF)).intValue(), TimeUnit.SECONDS);
    }

    final /* synthetic */ com.google.common.util.concurrent.m zzb(final zzbxu r1, int r2, zzebh r3) throws Exception {
        return zzgft.zzn(((zzedq) this.zzd.zzb()).zzc(r1, r2), new zzdze(r1), this.zzb);
    }

    public final com.google.common.util.concurrent.m zzc(final zzbxu r5) {
        String r0 = r5.zzd;
        com.google.android.gms.ads.internal.zzu.zzp();
        if (com.google.android.gms.ads.internal.util.zzt.zzC(r0) == false) goto L5;
        com.google.common.util.concurrent.m r1 = zzgft.zzg(new zzebh(1));
    L6:
        final int r2 = Binder.getCallingUid();
        return zzgft.zzf(r1, zzebh.class, new zzdzh(this, r5, r2), this.zzb);
    L5:
        r1 = zzgft.zzf(this.zza.zzb(new zzdzf(this, r5)), ExecutionException.class, new zzdzg(), this.zzb);
        goto L6
    }
}
