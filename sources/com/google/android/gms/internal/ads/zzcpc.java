package com.google.android.gms.internal.ads;

import androidx.annotation.VisibleForTesting;
import java.util.Map;

/* JADX INFO: loaded from: classes3.dex */
final class zzcpc implements zzcot {

    @VisibleForTesting
    com.google.common.util.concurrent.m zza;
    private final zzehj zzb;

    zzcpc(zzehj r1) {
        this.zzb = r1;
    }

    @Override // com.google.android.gms.internal.ads.zzcot
    public final void zza(Map r4) {
        zzbeg r5 = zzbep.zzkt;
        if (((Boolean) com.google.android.gms.ads.internal.client.zzba.zzc().zza(r5)).booleanValue() == true) goto L5;
        return;
    L5:
        this.zza = zzgft.zzf(zzgfk.zzu(this.zzb.zza(true)), Throwable.class, new zzcpb(), zzcci.zza);
    }
}
