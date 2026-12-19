package com.google.android.gms.internal.ads;

import android.content.Context;
import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.TimeUnit;

/* JADX INFO: loaded from: classes3.dex */
public final class zzexd implements zzexw {
    private final String zza;
    private final zzgge zzb;
    private final ScheduledExecutorService zzc;
    private final Context zzd;
    private final zzfho zze;
    private final zzcjd zzf;

    zzexd(zzgge r1, ScheduledExecutorService r2, String r3, Context r4, zzfho r5, zzcjd r6) {
        this.zzb = r1;
        this.zzc = r2;
        this.zza = r3;
        this.zzd = r4;
        this.zze = r5;
        this.zzf = r6;
    }

    public static /* synthetic */ com.google.common.util.concurrent.m zzc(zzexd r5) {
        com.google.android.gms.ads.nonagon.signalgeneration.zzq r0 = r5.zzf.zzp();
        zzcyt r1 = new zzcyt();
        r1.zze(r5.zzd);
        zzfhm r2 = new zzfhm();
        r2.zzt("adUnitId");
        r2.zzH(r5.zze.zzd);
        r2.zzs(new com.google.android.gms.ads.internal.client.zzq());
        r2.zzz(true);
        r1.zzi(r2.zzJ());
        r0.zza(r1.zzj());
        com.google.android.gms.ads.nonagon.signalgeneration.zzam r3 = new com.google.android.gms.ads.nonagon.signalgeneration.zzam();
        r3.zza(r5.zza);
        r0.zzb(r3.zzb());
        new zzdfa();
        zzgfk r4 = zzgfk.zzu(r0.zzc().zzb());
        zzbeg r6 = zzbep.zzhp;
        return zzgft.zze(zzgft.zzm((zzgfk) zzgft.zzo(r4, ((Long) com.google.android.gms.ads.internal.client.zzba.zzc().zza(r6)).longValue(), TimeUnit.MILLISECONDS, r5.zzc), new zzexa(), r5.zzb), Exception.class, new zzexb(), r5.zzb);
    }

    @Override // com.google.android.gms.internal.ads.zzexw
    public final int zza() {
        return 33;
    }

    @Override // com.google.android.gms.internal.ads.zzexw
    public final com.google.common.util.concurrent.m zzb() {
        zzbeg r0 = zzbep.zzho;
        if (((Boolean) com.google.android.gms.ads.internal.client.zzba.zzc().zza(r0)).booleanValue() == false) goto L10;
        if (this.zze.zzr == true) goto L10;
        return zzgft.zzk(new zzexc(this), this.zzb);
    L10:
        return zzgft.zzh(new zzexe(null));
    }
}
