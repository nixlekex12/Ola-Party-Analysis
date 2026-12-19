package com.google.android.gms.internal.ads;

/* JADX INFO: loaded from: classes3.dex */
final class zzckq implements zzezj {
    private final zzcla zza;
    private zzfar zzb;

    /* synthetic */ zzckq(zzcla r1, zzckp r2) {
        this.zza = r1;
    }

    @Override // com.google.android.gms.internal.ads.zzezj
    public final /* synthetic */ zzezj zza(zzfar r1) {
        this.zzb = r1;
        return this;
    }

    @Override // com.google.android.gms.internal.ads.zzezj
    public final zzezk zzb() {
        zzhkx.zzc(this.zzb, zzfar.class);
        return new zzcks(this.zza, this.zzb, null);
    }
}
