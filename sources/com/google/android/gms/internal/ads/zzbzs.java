package com.google.android.gms.internal.ads;

import androidx.annotation.Nullable;
import com.google.android.gms.ads.FullScreenContentCallback;
import com.google.android.gms.ads.OnUserEarnedRewardListener;

/* JADX INFO: loaded from: classes3.dex */
public final class zzbzs extends zzbzc {

    @Nullable
    private FullScreenContentCallback zza;
    private OnUserEarnedRewardListener zzb;

    public zzbzs() {
    }

    public final void zzb(@Nullable FullScreenContentCallback r1) {
        this.zza = r1;
    }

    public final void zzc(OnUserEarnedRewardListener r1) {
        this.zzb = r1;
    }

    @Override // com.google.android.gms.internal.ads.zzbzd
    public final void zze() {
        FullScreenContentCallback r0 = this.zza;
        if (r0 == null) goto L6;
        r0.onAdClicked();
        return;
    }

    @Override // com.google.android.gms.internal.ads.zzbzd
    public final void zzf() {
        FullScreenContentCallback r0 = this.zza;
        if (r0 == null) goto L6;
        r0.onAdImpression();
        return;
    }

    @Override // com.google.android.gms.internal.ads.zzbzd
    public final void zzg() {
        FullScreenContentCallback r0 = this.zza;
        if (r0 == null) goto L6;
        r0.onAdDismissedFullScreenContent();
        return;
    }

    @Override // com.google.android.gms.internal.ads.zzbzd
    public final void zzh(int r1) {
    }

    @Override // com.google.android.gms.internal.ads.zzbzd
    public final void zzi(com.google.android.gms.ads.internal.client.zze r2) {
        FullScreenContentCallback r0 = this.zza;
        if (r0 == null) goto L6;
        r0.onAdFailedToShowFullScreenContent(r2.zza());
        return;
    }

    @Override // com.google.android.gms.internal.ads.zzbzd
    public final void zzj() {
        FullScreenContentCallback r0 = this.zza;
        if (r0 == null) goto L6;
        r0.onAdShowedFullScreenContent();
        return;
    }

    @Override // com.google.android.gms.internal.ads.zzbzd
    public final void zzk(zzbyx r3) {
        OnUserEarnedRewardListener r0 = this.zzb;
        if (r0 == null) goto L6;
        r0.onUserEarnedReward(new zzbzk(r3));
        return;
    }
}
