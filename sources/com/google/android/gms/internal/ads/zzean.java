package com.google.android.gms.internal.ads;

import android.content.Context;
import com.google.android.gms.ads.internal.util.client.VersionInfoParcel;

/* JADX INFO: loaded from: classes3.dex */
public final class zzean implements zzhkp {
    private final zzhlg zza;
    private final zzhlg zzb;
    private final zzhlg zzc;
    private final zzhlg zzd;
    private final zzhlg zze;
    private final zzhlg zzf;
    private final zzhlg zzg;
    private final zzhlg zzh;

    public zzean(zzhlg r1, zzhlg r2, zzhlg r3, zzhlg r4, zzhlg r5, zzhlg r6, zzhlg r7, zzhlg r8) {
        this.zza = r1;
        this.zzb = r2;
        this.zzc = r3;
        this.zzd = r4;
        this.zze = r5;
        this.zzf = r6;
        this.zzg = r7;
        this.zzh = r8;
    }

    public final zzeam zza() {
        zzcjd r2 = (zzcjd) this.zza.zzb();
        Context r3 = ((zzcjj) this.zzb).zza();
        VersionInfoParcel r4 = ((zzcjv) this.zzc).zza();
        zzfho r5 = ((zzczc) this.zzd).zza();
        zzgge r6 = zzcci.zza;
        zzhkx.zzb(r6);
        return new zzeam(r2, r3, r4, r5, r6, (String) this.zzf.zzb(), (zzfmn) this.zzg.zzb(), (zzdux) this.zzh.zzb());
    }

    @Override // com.google.android.gms.internal.ads.zzhlg
    public final /* bridge */ /* synthetic */ Object zzb() {
        return zza();
    }
}
