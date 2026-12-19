package com.google.android.gms.internal.ads;

import androidx.annotation.VisibleForTesting;
import java.util.Set;

/* JADX INFO: loaded from: classes3.dex */
@VisibleForTesting
public final class zzczx extends zzdez implements zzczp {
    @VisibleForTesting
    public zzczx(Set r1) {
        super(r1);
    }

    @Override // com.google.android.gms.internal.ads.zzczp
    public final void zza(final com.google.android.gms.ads.internal.client.zze r2) {
        zzq(new zzczw(r2));
    }

    @Override // com.google.android.gms.internal.ads.zzczp
    public final void zzb() {
        zzq(new zzczv());
    }

    @Override // com.google.android.gms.internal.ads.zzczp
    public final void zzc(final zzdjo r2) {
        zzq(new zzczu(r2));
    }
}
