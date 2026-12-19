package com.google.android.gms.internal.ads;

import com.google.android.gms.common.util.Clock;

/* JADX INFO: loaded from: classes3.dex */
public final class zzeqi implements zzexw {
    private final Clock zza;
    private final zzfho zzb;

    zzeqi(Clock r1, zzfho r2) {
        this.zza = r1;
        this.zzb = r2;
    }

    @Override // com.google.android.gms.internal.ads.zzexw
    public final int zza() {
        return 4;
    }

    @Override // com.google.android.gms.internal.ads.zzexw
    public final com.google.common.util.concurrent.m zzb() {
        Clock r1 = this.zza;
        return zzgft.zzh(new zzeqj(this.zzb, r1.currentTimeMillis()));
    }
}
