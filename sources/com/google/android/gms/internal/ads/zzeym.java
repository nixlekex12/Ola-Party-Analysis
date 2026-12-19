package com.google.android.gms.internal.ads;

import android.content.Context;
import android.os.Build;
import android.text.TextUtils;
import com.google.android.gms.ads.RequestConfiguration;
import com.google.android.gms.ads.internal.util.client.VersionInfoParcel;
import java.util.Arrays;
import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.TimeoutException;

/* JADX INFO: loaded from: classes3.dex */
public final class zzeym implements zzexw {
    private final com.google.android.gms.ads.internal.util.zzg zza;
    private final Context zzb;
    private final zzgge zzc;
    private final ScheduledExecutorService zzd;
    private final zzehj zze;
    private final zzfho zzf;
    private final VersionInfoParcel zzg;

    zzeym(com.google.android.gms.ads.internal.util.zzg r1, Context r2, zzgge r3, ScheduledExecutorService r4, zzehj r5, zzfho r6, VersionInfoParcel r7) {
        this.zza = r1;
        this.zzb = r2;
        this.zzc = r3;
        this.zzd = r4;
        this.zze = r5;
        this.zzf = r6;
        this.zzg = r7;
    }

    @Override // com.google.android.gms.internal.ads.zzexw
    public final int zza() {
        return 56;
    }

    @Override // com.google.android.gms.internal.ads.zzexw
    public final com.google.common.util.concurrent.m zzb() {
        if (((Boolean) com.google.android.gms.ads.internal.client.zzba.zzc().zza(zzbep.zzkt)).booleanValue() == false) goto L29;
        if (this.zza.zzT() == false) goto L29;
        if (((Boolean) com.google.android.gms.ads.internal.client.zzba.zzc().zza(zzbep.zzkx)).booleanValue() == false) goto L11;
        zzfho r0 = this.zzf;
        if (r0.zzd.zzy == RequestConfiguration.PublisherPrivacyPersonalizationState.DISABLED.getValue()) goto L29;
    L11:
        if (this.zzg.clientJarVersion < ((Integer) com.google.android.gms.ads.internal.client.zzba.zzc().zza(zzbep.zzkr)).intValue()) goto L29;
        if (Build.VERSION.SDK_INT < ((Integer) com.google.android.gms.ads.internal.client.zzba.zzc().zza(zzbep.zzks)).intValue()) goto L29;
        if (((Boolean) com.google.android.gms.ads.internal.client.zzba.zzc().zza(zzbep.zzkp)).booleanValue() == false) goto L30;
        String r1 = (String) com.google.android.gms.ads.internal.client.zzba.zzc().zza(zzbep.zzkq);
        if (TextUtils.isEmpty(r1) == true) goto L29;
        if (Arrays.asList(r1.split(",")).contains(this.zzb.getPackageName()) == false) goto L29;
    L30:
        com.google.common.util.concurrent.m r2 = zzgft.zzo(this.zze.zza(false), ((Integer) com.google.android.gms.ads.internal.client.zzba.zzc().zza(zzbep.zzkv)).intValue(), TimeUnit.MILLISECONDS, this.zzd);     // Catch: Exception -> L24
    L27:
        return zzgft.zzo(zzgft.zzf(zzgft.zzn(zzgfk.zzu(r2), new zzeyk(), this.zzc), Throwable.class, new zzeyl(this), this.zzc), ((Integer) com.google.android.gms.ads.internal.client.zzba.zzc().zza(zzbep.zzkv)).intValue(), TimeUnit.MILLISECONDS, this.zzd);
    L24:
        e = move-exception;
        r2 = zzgft.zzg(e);
    L29:
        return zzgft.zzh(new zzeyo("", -1, null));
    }

    final /* synthetic */ com.google.common.util.concurrent.m zzc(final Throwable r4) throws Exception {
        Runnable r0 = new zzeyj(r4);
        this.zzc.zza(r0);
        if ((r4 instanceof SecurityException) == false) goto L6;
        zzeyo r5 = new zzeyo("", 2, null);
    L16:
        return zzgft.zzh(r5);
    L6:
        if ((r4 instanceof IllegalStateException) == false) goto L9;
        r5 = new zzeyo("", 3, null);
        goto L16
    L9:
        if ((r4 instanceof IllegalArgumentException) == false) goto L12;
        r5 = new zzeyo("", 4, null);
        goto L16
    L12:
        if ((r4 instanceof TimeoutException) == false) goto L14;
        r5 = new zzeyo("", 5, null);
        goto L16
    L14:
        r5 = new zzeyo("", 0, null);
        goto L16
    }
}
