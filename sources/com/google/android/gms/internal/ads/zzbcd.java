package com.google.android.gms.internal.ads;

import androidx.annotation.Nullable;
import com.google.android.gms.ads.FullScreenContentCallback;

/* JADX INFO: loaded from: classes3.dex */
public final class zzbcd extends zzbcm {

    @Nullable
    private FullScreenContentCallback zza;

    public zzbcd() {
    }

    @Override // com.google.android.gms.internal.ads.zzbcn
    public final void zzb() {
        FullScreenContentCallback r0 = this.zza;
        if (r0 == null) goto L6;
        r0.onAdClicked();
        return;
    }

    @Override // com.google.android.gms.internal.ads.zzbcn
    public final void zzc() {
        FullScreenContentCallback r0 = this.zza;
        if (r0 == null) goto L6;
        r0.onAdDismissedFullScreenContent();
        return;
    }

    @Override // com.google.android.gms.internal.ads.zzbcn
    public final void zzd(com.google.android.gms.ads.internal.client.zze r2) {
        FullScreenContentCallback r0 = this.zza;
        if (r0 == null) goto L6;
        r0.onAdFailedToShowFullScreenContent(r2.zza());
        return;
    }

    @Override // com.google.android.gms.internal.ads.zzbcn
    public final void zze() {
        FullScreenContentCallback r0 = this.zza;
        if (r0 == null) goto L6;
        r0.onAdImpression();
        return;
    }

    @Override // com.google.android.gms.internal.ads.zzbcn
    public final void zzf() {
        FullScreenContentCallback r0 = this.zza;
        if (r0 == null) goto L6;
        r0.onAdShowedFullScreenContent();
        return;
    }

    public final void zzg(@Nullable FullScreenContentCallback r1) {
        this.zza = r1;
    }
}
