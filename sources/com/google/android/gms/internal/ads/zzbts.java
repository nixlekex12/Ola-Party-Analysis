package com.google.android.gms.internal.ads;

import android.os.RemoteException;
import com.google.android.gms.ads.AdError;
import com.google.android.gms.ads.mediation.MediationAppOpenAdCallback;
import com.google.android.gms.ads.mediation.MediationBannerAdCallback;
import com.google.android.gms.ads.mediation.MediationInterstitialAdCallback;
import com.google.android.gms.ads.mediation.MediationNativeAdCallback;
import com.google.android.gms.ads.mediation.MediationRewardedAdCallback;
import com.google.android.gms.ads.rewarded.RewardItem;

/* JADX INFO: loaded from: classes3.dex */
final class zzbts implements MediationBannerAdCallback, MediationInterstitialAdCallback, MediationRewardedAdCallback, MediationNativeAdCallback, MediationAppOpenAdCallback {
    final zzbrl zza;

    zzbts(zzbrl r1) {
        this.zza = r1;
    }

    @Override // com.google.android.gms.ads.mediation.MediationAdCallback
    public final void onAdClosed() {
        this.zza.zzf();     // Catch: RemoteException -> L4
        return;
    }

    @Override // com.google.android.gms.ads.mediation.MediationInterstitialAdCallback, com.google.android.gms.ads.mediation.MediationAppOpenAdCallback
    public final void onAdFailedToShow(AdError r6) {
        com.google.android.gms.ads.internal.util.client.zzm.zzj("Mediated ad failed to show: Error Code = " + r6.getCode() + ". Error Message = " + r6.getMessage() + " Error Domain = " + r6.getDomain());     // Catch: RemoteException -> L4
        this.zza.zzk(r6.zza());     // Catch: RemoteException -> L4
        return;
    }

    @Override // com.google.android.gms.ads.mediation.MediationInterstitialAdCallback
    public final void onAdFailedToShow(String r3) {
        com.google.android.gms.ads.internal.util.client.zzm.zzj("Mediated ad failed to show: " + r3);     // Catch: RemoteException -> L4
        this.zza.zzl(r3);     // Catch: RemoteException -> L4
        return;
    }

    @Override // com.google.android.gms.ads.mediation.MediationBannerAdCallback, com.google.android.gms.ads.mediation.MediationInterstitialAdCallback, com.google.android.gms.ads.mediation.MediationNativeAdCallback
    public final void onAdLeftApplication() {
        this.zza.zzn();     // Catch: RemoteException -> L4
        return;
    }

    @Override // com.google.android.gms.ads.mediation.MediationAdCallback
    public final void onAdOpened() {
        this.zza.zzp();     // Catch: RemoteException -> L4
        return;
    }

    @Override // com.google.android.gms.ads.mediation.MediationRewardedAdCallback
    public final void onUserEarnedReward(RewardItem r3) {
        this.zza.zzt(new zzbzr(r3));     // Catch: RemoteException -> L4
        return;
    }

    @Override // com.google.android.gms.ads.mediation.MediationRewardedAdCallback, com.google.android.gms.ads.mediation.MediationNativeAdCallback
    public final void onVideoComplete() {
        this.zza.zzv();     // Catch: RemoteException -> L4
        return;
    }

    @Override // com.google.android.gms.ads.mediation.MediationNativeAdCallback
    public final void onVideoMute() {
    }

    @Override // com.google.android.gms.ads.mediation.MediationNativeAdCallback
    public final void onVideoPause() {
        this.zza.zzw();     // Catch: RemoteException -> L4
        return;
    }

    @Override // com.google.android.gms.ads.mediation.MediationNativeAdCallback
    public final void onVideoPlay() {
        this.zza.zzx();     // Catch: RemoteException -> L4
        return;
    }

    @Override // com.google.android.gms.ads.mediation.MediationRewardedAdCallback
    public final void onVideoStart() {
        this.zza.zzy();     // Catch: RemoteException -> L4
        return;
    }

    @Override // com.google.android.gms.ads.mediation.MediationNativeAdCallback
    public final void onVideoUnmute() {
    }

    @Override // com.google.android.gms.ads.mediation.MediationAdCallback
    public final void reportAdClicked() {
        this.zza.zze();     // Catch: RemoteException -> L4
        return;
    }

    @Override // com.google.android.gms.ads.mediation.MediationAdCallback
    public final void reportAdImpression() {
        this.zza.zzm();     // Catch: RemoteException -> L4
        return;
    }
}
