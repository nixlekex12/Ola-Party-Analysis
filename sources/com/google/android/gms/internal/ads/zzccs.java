package com.google.android.gms.internal.ads;

import androidx.annotation.Nullable;

/* JADX INFO: loaded from: classes3.dex */
final class zzccs implements zzgfp {
    final /* synthetic */ zzccu zza;

    zzccs(zzccu r1) {
        this.zza = r1;
    }

    @Override // com.google.android.gms.internal.ads.zzgfp
    public final void zza(Throwable r2) {
        zzccu.zzf(this.zza).set(-1);
    }

    @Override // com.google.android.gms.internal.ads.zzgfp
    public final void zzb(@Nullable Object r2) {
        zzccu.zzf(this.zza).set(1);
    }
}
