package com.google.android.gms.internal.ads;

import java.util.concurrent.Callable;

/* JADX INFO: loaded from: classes3.dex */
public final class zzeta implements zzexw {
    private final zzgge zza;
    private final zzdsy zzb;
    private final String zzc;
    private final zzfho zzd;

    public zzeta(zzgge r1, zzdsy r2, zzfho r3, String r4) {
        this.zza = r1;
        this.zzb = r2;
        this.zzd = r3;
        this.zzc = r4;
    }

    @Override // com.google.android.gms.internal.ads.zzexw
    public final int zza() {
        return 17;
    }

    @Override // com.google.android.gms.internal.ads.zzexw
    public final com.google.common.util.concurrent.m zzb() {
        Callable r0 = new zzesz(this);
        return this.zza.zzb(r0);
    }

    final /* synthetic */ zzetb zzc() throws Exception {
        zzfho r0 = this.zzd;
        zzdsy r1 = this.zzb;
        return new zzetb(r1.zzb(r0.zzf, this.zzc), r1.zza());
    }
}
