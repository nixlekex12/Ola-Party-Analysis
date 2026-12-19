package com.google.android.gms.internal.ads;

import android.content.Context;
import java.io.InputStreamReader;
import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.TimeoutException;
import java.util.regex.Pattern;

/* JADX INFO: loaded from: classes3.dex */
public final class zzeah implements zzebg {
    private static final Pattern zza = null;
    private final zzdzi zzb;
    private final zzgge zzc;
    private final zzfho zzd;
    private final ScheduledExecutorService zze;
    private final zzeev zzf;
    private final zzfmn zzg;
    private final Context zzh;

    static {
        zza = Pattern.compile("Received error HTTP response code: (.*)");
    }

    zzeah(Context r1, zzfho r2, zzdzi r3, zzgge r4, ScheduledExecutorService r5, zzeev r6, zzfmn r7) {
        this.zzh = r1;
        this.zzd = r2;
        this.zzb = r3;
        this.zzc = r4;
        this.zze = r5;
        this.zzf = r6;
        this.zzg = r7;
    }

    static /* bridge */ /* synthetic */ zzeev zza(zzeah r0) {
        return r0.zzf;
    }

    static /* bridge */ /* synthetic */ Pattern zzd() {
        return zza;
    }

    @Override // com.google.android.gms.internal.ads.zzebg
    public final com.google.common.util.concurrent.m zzb(zzbxu r6) {
        Context r0 = this.zzh;
        com.google.common.util.concurrent.m r7 = this.zzb.zzc(r6);
        zzfmc r1 = zzfmb.zza(r0, zzfmu.zzs);
        zzfmm.zze(r7, r1);
        com.google.common.util.concurrent.m r8 = zzgft.zzn(r7, new zzeae(this), this.zzc);
        if (((Boolean) com.google.android.gms.ads.internal.client.zzba.zzc().zza(zzbep.zzfD)).booleanValue() == false) goto L5;
        r8 = zzgft.zzf(zzgft.zzo(r8, ((Integer) com.google.android.gms.ads.internal.client.zzba.zzc().zza(zzbep.zzfF)).intValue(), TimeUnit.SECONDS, this.zze), TimeoutException.class, new zzeaf(), zzcci.zzf);
    L5:
        zzfmm.zzb(r8, this.zzg, r1);
        zzgft.zzr(r8, new zzeag(this), zzcci.zzf);
        return r8;
    }

    final /* synthetic */ com.google.common.util.concurrent.m zzc(zzebi r5) throws Exception {
        return zzgft.zzh(new zzfhf(new zzfhc(this.zzd), zzfhe.zza(new InputStreamReader(r5.zzb()), r5.zza())));
    }
}
