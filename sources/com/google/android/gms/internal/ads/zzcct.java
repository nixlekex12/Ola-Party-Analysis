package com.google.android.gms.internal.ads;

import androidx.annotation.Nullable;

/* JADX INFO: loaded from: classes3.dex */
final class zzcct implements zzgfp {
    final /* synthetic */ zzccr zza;
    final /* synthetic */ zzccp zzb;

    zzcct(zzccu r1, zzccr r2, zzccp r3) {
        this.zza = r2;
        this.zzb = r3;
    }

    @Override // com.google.android.gms.internal.ads.zzgfp
    public final void zza(Throwable r1) {
        this.zzb.zza();
    }

    @Override // com.google.android.gms.internal.ads.zzgfp
    public final void zzb(@Nullable Object r2) {
        this.zza.zza(r2);
    }
}
