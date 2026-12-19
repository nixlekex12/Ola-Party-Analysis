package com.google.android.gms.ads.internal.client;

import com.google.android.gms.ads.AdListener;

/* JADX INFO: loaded from: classes2.dex */
public final class zzg extends zzbg {
    private final AdListener zza;

    public zzg(AdListener r1) {
        this.zza = r1;
    }

    public final AdListener zzb() {
        return this.zza;
    }

    @Override // com.google.android.gms.ads.internal.client.zzbh
    public final void zzc() {
        AdListener r0 = this.zza;
        if (r0 == null) goto L6;
        r0.onAdClicked();
        return;
    }

    @Override // com.google.android.gms.ads.internal.client.zzbh
    public final void zzd() {
        AdListener r0 = this.zza;
        if (r0 == null) goto L6;
        r0.onAdClosed();
        return;
    }

    @Override // com.google.android.gms.ads.internal.client.zzbh
    public final void zze(int r1) {
    }

    @Override // com.google.android.gms.ads.internal.client.zzbh
    public final void zzf(zze r2) {
        AdListener r0 = this.zza;
        if (r0 == null) goto L6;
        r0.onAdFailedToLoad(r2.zzb());
        return;
    }

    @Override // com.google.android.gms.ads.internal.client.zzbh
    public final void zzg() {
        AdListener r0 = this.zza;
        if (r0 == null) goto L6;
        r0.onAdImpression();
        return;
    }

    @Override // com.google.android.gms.ads.internal.client.zzbh
    public final void zzh() {
    }

    @Override // com.google.android.gms.ads.internal.client.zzbh
    public final void zzi() {
        AdListener r0 = this.zza;
        if (r0 == null) goto L6;
        r0.onAdLoaded();
        return;
    }

    @Override // com.google.android.gms.ads.internal.client.zzbh
    public final void zzj() {
        AdListener r0 = this.zza;
        if (r0 == null) goto L6;
        r0.onAdOpened();
        return;
    }

    @Override // com.google.android.gms.ads.internal.client.zzbh
    public final void zzk() {
        AdListener r0 = this.zza;
        if (r0 == null) goto L6;
        r0.onAdSwipeGestureClicked();
        return;
    }
}
