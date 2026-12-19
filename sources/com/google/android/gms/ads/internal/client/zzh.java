package com.google.android.gms.ads.internal.client;

import com.google.android.gms.ads.AdLoadCallback;

/* JADX INFO: loaded from: classes2.dex */
public final class zzh extends zzbj {
    private final AdLoadCallback zza;
    private final Object zzb;

    public zzh(AdLoadCallback r1, Object r2) {
        this.zza = r1;
        this.zzb = r2;
    }

    @Override // com.google.android.gms.ads.internal.client.zzbk
    public final void zzb(zze r2) {
        AdLoadCallback r0 = this.zza;
        if (r0 == null) goto L6;
        r0.onAdFailedToLoad(r2.zzb());
        return;
    }

    @Override // com.google.android.gms.ads.internal.client.zzbk
    public final void zzc() {
        AdLoadCallback r0 = this.zza;
        if (r0 == null) goto L8;
        Object r1 = this.zzb;
        if (r1 == null) goto L9;
        r0.onAdLoaded(r1);
        return;
    L9:
        return;
    }
}
