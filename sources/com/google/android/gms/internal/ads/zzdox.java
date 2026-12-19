package com.google.android.gms.internal.ads;

import android.content.Context;
import com.google.android.gms.ads.internal.util.client.VersionInfoParcel;
import java.util.concurrent.ScheduledExecutorService;

/* JADX INFO: loaded from: classes3.dex */
public final class zzdox implements zzhkp {
    private final zzhlg zza;
    private final zzhlg zzb;
    private final zzhlg zzc;
    private final zzhlg zzd;
    private final zzhlg zze;
    private final zzhlg zzf;
    private final zzhlg zzg;
    private final zzhlg zzh;
    private final zzhlg zzi;
    private final zzhlg zzj;
    private final zzhlg zzk;
    private final zzhlg zzl;
    private final zzhlg zzm;
    private final zzhlg zzn;
    private final zzhlg zzo;
    private final zzhlg zzp;
    private final zzhlg zzq;

    public zzdox(zzhlg r3, zzhlg r4, zzhlg r5, zzhlg r6, zzhlg r7, zzhlg r8, zzhlg r9, zzhlg r10, zzhlg r11, zzhlg r12, zzhlg r13, zzhlg r14, zzhlg r15, zzhlg r16, zzhlg r17, zzhlg r18, zzhlg r19) {
        this.zza = r3;
        this.zzb = r4;
        this.zzc = r5;
        this.zzd = r6;
        this.zze = r7;
        this.zzf = r8;
        this.zzg = r9;
        this.zzh = r10;
        this.zzi = r11;
        this.zzj = r12;
        this.zzk = r13;
        this.zzl = r14;
        this.zzm = r15;
        this.zzn = r16;
        this.zzo = r17;
        this.zzp = r18;
        this.zzq = r19;
    }

    public final zzdow zza() {
        Context r3 = (Context) this.zza.zzb();
        zzdof r4 = (zzdof) this.zzb.zzb();
        zzaxd r5 = (zzaxd) this.zzc.zzb();
        VersionInfoParcel r6 = ((zzcjv) this.zzd).zza();
        zzhlg r1 = this.zzf;
        com.google.android.gms.ads.internal.zza r7 = com.google.android.gms.ads.internal.zza.zza();
        zzbdm r8 = (zzbdm) r1.zzb();
        zzgge r2 = zzcci.zza;
        zzhkx.zzb(r2);
        return new zzdow(r3, r4, r5, r6, r7, r8, r2, ((zzczc) this.zzh).zza(), (zzdpo) this.zzi.zzb(), (zzdsd) this.zzj.zzb(), (ScheduledExecutorService) this.zzk.zzb(), (zzdvc) this.zzl.zzb(), (zzfoe) this.zzm.zzb(), (zzefz) this.zzn.zzb(), (zzdqy) this.zzo.zzb(), (zzegk) this.zzp.zzb(), (zzfhs) this.zzq.zzb());
    }

    @Override // com.google.android.gms.internal.ads.zzhlg
    public final /* bridge */ /* synthetic */ Object zzb() {
        return zza();
    }
}
