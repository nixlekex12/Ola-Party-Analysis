package com.google.android.gms.internal.ads;

import com.google.android.gms.common.util.Clock;

/* JADX INFO: loaded from: classes3.dex */
public final class zzcwu implements zzdew, zzdaz {
    private final Clock zza;
    private final zzcww zzb;
    private final zzfho zzc;
    private final String zzd;

    zzcwu(Clock r1, zzcww r2, zzfho r3, String r4) {
        this.zza = r1;
        this.zzb = r2;
        this.zzc = r3;
        this.zzd = r4;
    }

    @Override // com.google.android.gms.internal.ads.zzdew
    public final void zza() {
        Clock r0 = this.zza;
        this.zzb.zze(this.zzd, r0.elapsedRealtime());
    }

    @Override // com.google.android.gms.internal.ads.zzdaz
    public final void zzs() {
        zzfho r0 = this.zzc;
        zzcww r1 = this.zzb;
        String r2 = r0.zzf;
        Clock r3 = this.zza;
        r1.zzd(r2, this.zzd, r3.elapsedRealtime());
    }
}
