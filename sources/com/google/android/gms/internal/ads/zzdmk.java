package com.google.android.gms.internal.ads;

/* JADX INFO: loaded from: classes3.dex */
public final class zzdmk implements zzhkp {
    private final zzdmf zza;
    private final zzhlg zzb;
    private final zzhlg zzc;

    public zzdmk(zzdmf r1, zzhlg r2, zzhlg r3) {
        this.zza = r1;
        this.zzb = r2;
        this.zzc = r3;
    }

    public final zzcaq zza() {
        return new zzcaq(((zzcjj) this.zzb).zza(), ((zzczc) this.zzc).zza().zzf);
    }

    @Override // com.google.android.gms.internal.ads.zzhlg
    public final /* bridge */ /* synthetic */ Object zzb() {
        return zza();
    }
}
