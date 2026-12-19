package com.google.android.gms.internal.ads;

import android.os.Binder;
import java.util.concurrent.ExecutionException;

/* JADX INFO: loaded from: classes3.dex */
public final class zzebz {
    private final zzgge zza;
    private final zzgge zzb;
    private final zzecu zzc;
    private final zzhkj zzd;

    zzebz(zzgge r1, zzgge r2, zzecu r3, zzhkj r4) {
        this.zza = r1;
        this.zzb = r2;
        this.zzc = r3;
        this.zzd = r4;
    }

    final /* synthetic */ com.google.common.util.concurrent.m zza(zzbwz r4) throws Exception {
        zzbeg r0 = zzbep.zzlD;
        long r1 = ((Long) com.google.android.gms.ads.internal.client.zzba.zzc().zza(r0)).longValue();
        return this.zzc.zza(r4, r1);
    }

    final /* synthetic */ com.google.common.util.concurrent.m zzb(zzbwz r1, int r2, zzebh r3) throws Exception {
        return ((zzeea) this.zzd.zzb()).zzb(r1, r2);
    }

    public final com.google.common.util.concurrent.m zzc(final zzbwz r5) {
        String r0 = r5.zzf;
        com.google.android.gms.ads.internal.zzu.zzp();
        if (com.google.android.gms.ads.internal.util.zzt.zzC(r0) == false) goto L5;
        com.google.common.util.concurrent.m r1 = zzgft.zzg(new zzebh(1, "Ads service proxy force local"));
    L6:
        final int r2 = Binder.getCallingUid();
        return zzgft.zzf(r1, zzebh.class, new zzeby(this, r5, r2), this.zzb);
    L5:
        r1 = zzgft.zzf(zzgft.zzk(new zzebw(this, r5), this.zza), ExecutionException.class, new zzebx(), this.zzb);
        goto L6
    }
}
