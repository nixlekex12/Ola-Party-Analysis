package com.google.android.gms.internal.ads;

import androidx.annotation.VisibleForTesting;

/* JADX INFO: loaded from: classes3.dex */
public final class zzehm implements zzehl {

    @VisibleForTesting
    public final zzehl zza;
    private final zzfxu zzb;

    public zzehm(zzehl r1, zzfxu r2) {
        this.zza = r1;
        this.zzb = r2;
    }

    @Override // com.google.android.gms.internal.ads.zzehl
    public final com.google.common.util.concurrent.m zza(zzfhf r2, zzfgt r3) {
        return zzgft.zzm(this.zza.zza(r2, r3), this.zzb, zzcci.zza);
    }

    @Override // com.google.android.gms.internal.ads.zzehl
    public final boolean zzb(zzfhf r2, zzfgt r3) {
        return this.zza.zzb(r2, r3);
    }
}
