package com.google.android.gms.internal.ads;

import java.util.concurrent.ExecutionException;

/* JADX INFO: loaded from: classes3.dex */
public final class zzecf {
    private final zzgge zza;
    private final zzgge zzb;
    private final zzecx zzc;

    zzecf(zzgge r1, zzgge r2, zzecx r3) {
        this.zza = r1;
        this.zzb = r2;
        this.zzc = r3;
    }

    final /* synthetic */ com.google.common.util.concurrent.m zza(zzbwv r4) throws Exception {
        zzbeg r0 = zzbep.zzlC;
        long r1 = ((Long) com.google.android.gms.ads.internal.client.zzba.zzc().zza(r0)).longValue();
        return this.zzc.zza(r4, r1);
    }

    public final com.google.common.util.concurrent.m zzb(final zzbwv r4) {
        String r0 = r4.zzb;
        com.google.android.gms.ads.internal.zzu.zzp();
        if (com.google.android.gms.ads.internal.util.zzt.zzC(r0) == false) goto L5;
        com.google.common.util.concurrent.m r5 = zzgft.zzg(new zzebh(1, "Ads signal service force local"));
    L7:
        return zzgft.zzn(zzgft.zzf(zzgfk.zzu(r5), zzebh.class, new zzecd(), this.zzb), new zzece(), this.zzb);
    L5:
        r5 = zzgft.zzf(zzgft.zzk(new zzecb(this, r4), this.zza), ExecutionException.class, new zzecc(), this.zzb);
        goto L7
    }
}
