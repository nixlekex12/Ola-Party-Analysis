package com.google.android.gms.internal.ads;

/* JADX INFO: loaded from: classes3.dex */
public final class zzesj implements zzexw {
    private final zzgge zza;
    private final zzfho zzb;

    zzesj(zzgge r1, zzfho r2) {
        this.zza = r1;
        this.zzb = r2;
    }

    @Override // com.google.android.gms.internal.ads.zzexw
    public final int zza() {
        return 58;
    }

    @Override // com.google.android.gms.internal.ads.zzexw
    public final com.google.common.util.concurrent.m zzb() {
        return zzgft.zzh(new zzesk(this.zzb.zzp));
    }
}
