package com.google.android.gms.internal.ads;

import android.content.Context;
import com.google.android.gms.ads.internal.util.client.VersionInfoParcel;

/* JADX INFO: loaded from: classes3.dex */
public final class zzdsf implements zzhkp {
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

    public zzdsf(zzhlg r1, zzhlg r2, zzhlg r3, zzhlg r4, zzhlg r5, zzhlg r6, zzhlg r7, zzhlg r8, zzhlg r9, zzhlg r10) {
        this.zza = r1;
        this.zzb = r2;
        this.zzc = r3;
        this.zzd = r4;
        this.zze = r5;
        this.zzf = r6;
        this.zzg = r7;
        this.zzh = r8;
        this.zzi = r9;
        this.zzj = r10;
    }

    @Override // com.google.android.gms.internal.ads.zzhlg
    public final /* synthetic */ Object zzb() {
        zzchq r1 = new zzchq();
        Context r2 = (Context) this.zzb.zzb();
        zzaxd r3 = (zzaxd) this.zzc.zzb();
        zzbfs r4 = (zzbfs) this.zzd.zzb();
        VersionInfoParcel r5 = ((zzcjv) this.zze).zza();
        zzhlg r0 = this.zzg;
        return new zzdsd(r1, r2, r3, r4, r5, com.google.android.gms.ads.internal.zza.zza(), (zzbdm) r0.zzb(), (zzdca) this.zzh.zzb(), (zzegk) this.zzi.zzb(), (zzfhs) this.zzj.zzb());
    }
}
