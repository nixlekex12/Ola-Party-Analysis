package com.google.android.gms.internal.ads;

import android.content.Context;
import androidx.annotation.VisibleForTesting;
import com.google.android.gms.appset.AppSet;
import com.google.android.gms.appset.AppSetIdClient;
import com.google.android.gms.appset.AppSetIdInfo;
import com.google.android.gms.tasks.Task;
import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.TimeUnit;

/* JADX INFO: loaded from: classes3.dex */
public final class zzerv implements zzexw {

    @VisibleForTesting
    final zzcby zza;

    @VisibleForTesting
    AppSetIdClient zzb;
    private final ScheduledExecutorService zzc;
    private final zzgge zzd;
    private final Context zze;

    zzerv(Context r3, zzcby r4, ScheduledExecutorService r5, zzgge r6) {
        zzbeg r0 = zzbep.zzcO;
        if (((Boolean) com.google.android.gms.ads.internal.client.zzba.zzc().zza(r0)).booleanValue() == true) goto L5;
        this.zzb = AppSet.getClient(r3);
    L5:
        this.zze = r3;
        this.zza = r4;
        this.zzc = r5;
        this.zzd = r6;
    }

    @Override // com.google.android.gms.internal.ads.zzexw
    public final int zza() {
        return 11;
    }

    @Override // com.google.android.gms.internal.ads.zzexw
    public final com.google.common.util.concurrent.m zzb() {
        zzbeg r0 = zzbep.zzcK;
        if (((Boolean) com.google.android.gms.ads.internal.client.zzba.zzc().zza(r0)).booleanValue() == false) goto L21;
        zzbeg r1 = zzbep.zzcP;
        if (((Boolean) com.google.android.gms.ads.internal.client.zzba.zzc().zza(r1)).booleanValue() == true) goto L21;
        zzbeg r2 = zzbep.zzcL;
        if (((Boolean) com.google.android.gms.ads.internal.client.zzba.zzc().zza(r2)).booleanValue() == false) goto L22;
        zzbeg r3 = zzbep.zzcO;
        if (((Boolean) com.google.android.gms.ads.internal.client.zzba.zzc().zza(r3)).booleanValue() == false) goto L12;
        Task<AppSetIdInfo> r4 = zzfit.zza(this.zze);
    L13:
        if (r4 == null) goto L23;
        com.google.common.util.concurrent.m r5 = zzgft.zzn(zzfvk.zza(r4, null), new zzert(), zzcci.zzf);
        zzbeg r6 = zzbep.zzcM;
        if (((Boolean) com.google.android.gms.ads.internal.client.zzba.zzc().zza(r6)).booleanValue() == false) goto L19;
        zzbeg r7 = zzbep.zzcN;
        long r8 = ((Long) com.google.android.gms.ads.internal.client.zzba.zzc().zza(r7)).longValue();
        ScheduledExecutorService r9 = this.zzc;
        r5 = zzgft.zzo(r5, r8, TimeUnit.MILLISECONDS, r9);
    L19:
        return zzgft.zze(r5, Exception.class, new zzeru(this), this.zzd);
    L23:
        return zzgft.zzh(new zzerw(null, -1));
    L12:
        r4 = this.zzb.getAppSetIdInfo();
        goto L13
    L22:
        return zzgft.zzm(zzfvk.zza(this.zzb.getAppSetIdInfo(), null), new zzers(), zzcci.zzf);
    L21:
        return zzgft.zzh(new zzerw(null, -1));
    }
}
