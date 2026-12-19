package com.google.android.gms.internal.ads;

import android.content.ContentResolver;
import android.content.Context;
import android.provider.Settings;
import com.google.android.gms.ads.identifier.AdvertisingIdClient;
import java.io.IOException;
import java.util.Objects;
import java.util.concurrent.Executor;
import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.TimeUnit;

/* JADX INFO: loaded from: classes3.dex */
public final class zzeys implements zzexw {
    private final Context zza;
    private final ScheduledExecutorService zzb;
    private final Executor zzc;
    private final int zzd;
    private final boolean zze;
    private final boolean zzf;
    private final zzcbp zzg;

    zzeys(zzcbp r1, Context r2, ScheduledExecutorService r3, Executor r4, int r5, boolean r6, boolean r7) {
        this.zzg = r1;
        this.zza = r2;
        this.zzb = r3;
        this.zzc = r4;
        this.zzd = r5;
        this.zze = r6;
        this.zzf = r7;
    }

    @Override // com.google.android.gms.internal.ads.zzexw
    public final int zza() {
        return 40;
    }

    @Override // com.google.android.gms.internal.ads.zzexw
    public final com.google.common.util.concurrent.m zzb() {
        zzbeg r0 = zzbep.zzaV;
        if (((Boolean) com.google.android.gms.ads.internal.client.zzba.zzc().zza(r0)).booleanValue() == false) goto L7;
        com.google.common.util.concurrent.m r1 = zzgft.zzm(zzgfk.zzu(this.zzg.zza(this.zza, this.zzd)), new zzeyq(this), this.zzc);
        zzbeg r2 = zzbep.zzaW;
        long r3 = ((Long) com.google.android.gms.ads.internal.client.zzba.zzc().zza(r2)).longValue();
        ScheduledExecutorService r4 = this.zzb;
        return zzgft.zze((zzgfk) zzgft.zzo(r1, r3, TimeUnit.MILLISECONDS, r4), Throwable.class, new zzeyr(this), this.zzc);
    L7:
        return zzgft.zzg(new Exception("Did not ad Ad ID into query param."));
    }

    final /* synthetic */ zzeyt zzc(AdvertisingIdClient.Info r8) {
        zzfvd r0 = new zzfvd();
        if (this.zze == true) goto L7;
        zzbeg r1 = zzbep.zzcZ;
        if (((Boolean) com.google.android.gms.ads.internal.client.zzba.zzc().zza(r1)).booleanValue() == false) goto L7;
    L18:
        zzfvg r2 = zzfvg.zzj(this.zza);     // Catch: Throwable -> L12 IOException -> L14
        Objects.requireNonNull(r8);     // Catch: Throwable -> L12 IOException -> L14
        String r3 = r8.getId();     // Catch: Throwable -> L12 IOException -> L14
        Objects.requireNonNull(r3);     // Catch: Throwable -> L12 IOException -> L14
        String r4 = this.zza.getPackageName();     // Catch: Throwable -> L12 IOException -> L14
        zzbeg r5 = zzbep.zzdg;     // Catch: Throwable -> L12 IOException -> L14
        r0 = r2.zzi(r3, r4, ((Long) com.google.android.gms.ads.internal.client.zzba.zzc().zza(r5)).longValue(), this.zzf);     // Catch: Throwable -> L12 IOException -> L14
    L17:
        return new zzeyt(r8, null, r0);
    L12:
        e = move-exception;
        com.google.android.gms.ads.internal.zzu.zzo().zzw(e, "AdIdInfoSignalSource.getPaidV1");
        r0 = new zzfvd();
    L7:
        if (this.zze == false) goto L17;
        zzbeg r6 = zzbep.zzda;
        if (((Boolean) com.google.android.gms.ads.internal.client.zzba.zzc().zza(r6)).booleanValue() == false) goto L17;
        goto L18
    }

    final /* synthetic */ zzeyt zzd(Throwable r4) {
        com.google.android.gms.ads.internal.client.zzay.zzb();
        ContentResolver r5 = this.zza.getContentResolver();
        if (r5 != null) goto L5;
        String r6 = null;
    L7:
        return new zzeyt(null, r6, new zzfvd());
    L5:
        r6 = Settings.Secure.getString(r5, "android_id");
        goto L7
    }
}
