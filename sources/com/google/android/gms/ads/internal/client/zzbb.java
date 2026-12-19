package com.google.android.gms.ads.internal.client;

import androidx.annotation.Nullable;
import com.google.android.gms.ads.FullScreenContentCallback;

/* JADX INFO: loaded from: classes2.dex */
public final class zzbb extends zzch {

    @Nullable
    private final FullScreenContentCallback zza;

    public zzbb(@Nullable FullScreenContentCallback r1) {
        this.zza = r1;
    }

    @Override // com.google.android.gms.ads.internal.client.zzci
    public final void zzb() {
        FullScreenContentCallback r0 = this.zza;
        if (r0 == null) goto L6;
        r0.onAdClicked();
        return;
    }

    @Override // com.google.android.gms.ads.internal.client.zzci
    public final void zzc() {
        FullScreenContentCallback r0 = this.zza;
        if (r0 == null) goto L6;
        r0.onAdDismissedFullScreenContent();
        return;
    }

    @Override // com.google.android.gms.ads.internal.client.zzci
    public final void zzd(zze r2) {
        FullScreenContentCallback r0 = this.zza;
        if (r0 == null) goto L6;
        r0.onAdFailedToShowFullScreenContent(r2.zza());
        return;
    }

    @Override // com.google.android.gms.ads.internal.client.zzci
    public final void zze() {
        FullScreenContentCallback r0 = this.zza;
        if (r0 == null) goto L6;
        r0.onAdImpression();
        return;
    }

    @Override // com.google.android.gms.ads.internal.client.zzci
    public final void zzf() {
        FullScreenContentCallback r0 = this.zza;
        if (r0 == null) goto L6;
        r0.onAdShowedFullScreenContent();
        return;
    }
}
