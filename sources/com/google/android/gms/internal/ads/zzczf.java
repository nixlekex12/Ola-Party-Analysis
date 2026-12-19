package com.google.android.gms.internal.ads;

/* JADX INFO: loaded from: classes3.dex */
public final class zzczf implements zzhkp {
    private final zzhlg zza;
    private final zzhlg zzb;
    private final zzhlg zzc;
    private final zzhlg zzd;
    private final zzhlg zze;

    public zzczf(zzhlg r1, zzhlg r2, zzhlg r3, zzhlg r4, zzhlg r5) {
        this.zza = r1;
        this.zzb = r2;
        this.zzc = r3;
        this.zzd = r4;
        this.zze = r5;
    }

    public final zzcze zza() {
        return new zzcze(((zzcvg) this.zza).zza(), ((zzcvh) this.zzb).zza(), (zzehq) this.zzc.zzb(), ((zzcvi) this.zzd).zza(), (String) this.zze.zzb());
    }

    @Override // com.google.android.gms.internal.ads.zzhlg
    public final /* bridge */ /* synthetic */ Object zzb() {
        return zza();
    }
}
