package com.google.android.gms.internal.ads;

/* JADX INFO: loaded from: classes3.dex */
public final class zzevm implements zzexw {
    private final zzfgs zza;

    zzevm(zzfgs r1) {
        this.zza = r1;
    }

    @Override // com.google.android.gms.internal.ads.zzexw
    public final int zza() {
        return 25;
    }

    @Override // com.google.android.gms.internal.ads.zzexw
    public final com.google.common.util.concurrent.m zzb() {
        return zzgft.zzh(new zzevn(this.zza));
    }
}
