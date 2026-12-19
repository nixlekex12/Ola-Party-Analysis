package com.google.android.gms.internal.ads;

import java.util.List;

/* JADX INFO: loaded from: classes3.dex */
final class zzux implements zzxh {
    private final zzxh zza;
    private final zzgbc zzb;

    public zzux(zzxh r1, List r2) {
        this.zza = r1;
        this.zzb = zzgbc.zzk(r2);
    }

    public final zzgbc zza() {
        return this.zzb;
    }

    @Override // com.google.android.gms.internal.ads.zzxh
    public final long zzb() {
        return this.zza.zzb();
    }

    @Override // com.google.android.gms.internal.ads.zzxh
    public final long zzc() {
        return this.zza.zzc();
    }

    @Override // com.google.android.gms.internal.ads.zzxh
    public final void zzm(long r2) {
        this.zza.zzm(r2);
    }

    @Override // com.google.android.gms.internal.ads.zzxh
    public final boolean zzo(zzlo r2) {
        return this.zza.zzo(r2);
    }

    @Override // com.google.android.gms.internal.ads.zzxh
    public final boolean zzp() {
        return this.zza.zzp();
    }
}
