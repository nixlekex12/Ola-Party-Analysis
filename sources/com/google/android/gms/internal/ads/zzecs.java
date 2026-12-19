package com.google.android.gms.internal.ads;

import android.content.Context;
import com.google.android.gms.ads.internal.util.client.VersionInfoParcel;

/* JADX INFO: loaded from: classes3.dex */
public final class zzecs implements zzhkp {
    private final zzhlg zza;
    private final zzhlg zzb;
    private final zzhlg zzc;
    private final zzhlg zzd;
    private final zzhlg zze;
    private final zzhlg zzf;
    private final zzhlg zzg;
    private final zzhlg zzh;
    private final zzhlg zzi;

    public zzecs(zzhlg r1, zzhlg r2, zzhlg r3, zzhlg r4, zzhlg r5, zzhlg r6, zzhlg r7, zzhlg r8, zzhlg r9) {
        this.zza = r1;
        this.zzb = r2;
        this.zzc = r3;
        this.zzd = r4;
        this.zze = r5;
        this.zzf = r6;
        this.zzg = r7;
        this.zzh = r8;
        this.zzi = r9;
    }

    public final zzecr zza() {
        zzdce r2 = ((zzdcf) this.zza).zza();
        zzebz r3 = ((zzeca) this.zzb).zza();
        zzflt r4 = (zzflt) this.zzc.zzb();
        zzfho r5 = ((zzczc) this.zzd).zza();
        VersionInfoParcel r6 = ((zzcjv) this.zze).zza();
        zzfmq r7 = (zzfmq) this.zzf.zzb();
        zzfmn r8 = (zzfmn) this.zzg.zzb();
        Context r9 = ((zzcjj) this.zzh).zza();
        zzgge r10 = zzcci.zza;
        zzhkx.zzb(r10);
        return new zzecr(r2, r3, r4, r5, r6, r7, r8, r9, r10);
    }

    @Override // com.google.android.gms.internal.ads.zzhlg
    public final /* bridge */ /* synthetic */ Object zzb() {
        return zza();
    }
}
