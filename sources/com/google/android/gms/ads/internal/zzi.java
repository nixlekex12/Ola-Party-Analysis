package com.google.android.gms.ads.internal;

import com.google.android.gms.internal.ads.zzfsl;

/* JADX INFO: loaded from: classes2.dex */
final class zzi implements zzfsl {
    final /* synthetic */ zzj zza;

    zzi(zzj r1) {
        this.zza = r1;
    }

    @Override // com.google.android.gms.internal.ads.zzfsl
    public final void zza(int r4, long r5) {
        zzj.zza(this.zza).zzd(r4, System.currentTimeMillis() - r5);
    }

    @Override // com.google.android.gms.internal.ads.zzfsl
    public final void zzb(int r4, long r5, String r7) {
        zzj.zza(this.zza).zze(r4, System.currentTimeMillis() - r5, r7);
    }
}
