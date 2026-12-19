package com.google.android.gms.internal.ads;

import android.app.Activity;
import android.content.Context;
import android.os.Bundle;
import android.os.RemoteException;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.google.android.gms.ads.FullScreenContentCallback;
import com.google.android.gms.ads.OnPaidEventListener;
import com.google.android.gms.ads.OnUserEarnedRewardListener;
import com.google.android.gms.ads.ResponseInfo;
import com.google.android.gms.ads.rewarded.OnAdMetadataChangedListener;
import com.google.android.gms.ads.rewarded.RewardItem;
import com.google.android.gms.ads.rewarded.ServerSideVerificationOptions;
import com.google.android.gms.ads.rewardedinterstitial.RewardedInterstitialAd;
import com.google.android.gms.ads.rewardedinterstitial.RewardedInterstitialAdLoadCallback;
import com.google.android.gms.dynamic.ObjectWrapper;
import javax.annotation.ParametersAreNonnullByDefault;

/* JADX INFO: loaded from: classes3.dex */
@ParametersAreNonnullByDefault
public final class zzbzu extends RewardedInterstitialAd {
    private final String zza;
    private final zzbza zzb;
    private final Context zzc;
    private final zzbzs zzd;

    @Nullable
    private FullScreenContentCallback zze;

    @Nullable
    private OnAdMetadataChangedListener zzf;

    @Nullable
    private OnPaidEventListener zzg;

    public zzbzu(Context r3, String r4) {
        this.zza = r4;
        this.zzc = r3.getApplicationContext();
        this.zzb = com.google.android.gms.ads.internal.client.zzay.zza().zzq(r3, r4, new zzbrb());
        this.zzd = new zzbzs();
    }

    @Override // com.google.android.gms.ads.rewardedinterstitial.RewardedInterstitialAd
    public final Bundle getAdMetadata() {
        zzbza r0 = this.zzb;     // Catch: RemoteException -> L6
        if (r0 == null) goto L9;
        return r0.zzb();
    L9:
        return new Bundle();
    L6:
        e = move-exception;
        com.google.android.gms.ads.internal.util.client.zzm.zzl("#007 Could not call remote method.", e);
        goto L9
    }

    @Override // com.google.android.gms.ads.rewardedinterstitial.RewardedInterstitialAd
    public final String getAdUnitId() {
        return this.zza;
    }

    @Override // com.google.android.gms.ads.rewardedinterstitial.RewardedInterstitialAd
    @Nullable
    public final FullScreenContentCallback getFullScreenContentCallback() {
        return this.zze;
    }

    @Override // com.google.android.gms.ads.rewardedinterstitial.RewardedInterstitialAd
    @Nullable
    public final OnAdMetadataChangedListener getOnAdMetadataChangedListener() {
        return this.zzf;
    }

    @Override // com.google.android.gms.ads.rewardedinterstitial.RewardedInterstitialAd
    @Nullable
    public final OnPaidEventListener getOnPaidEventListener() {
        return this.zzg;
    }

    @Override // com.google.android.gms.ads.rewardedinterstitial.RewardedInterstitialAd
    @NonNull
    public final ResponseInfo getResponseInfo() {
        com.google.android.gms.ads.internal.client.zzdn r0 = null;
        zzbza r1 = this.zzb;     // Catch: RemoteException -> L7
        if (r1 == null) goto L10;
        r0 = r1.zzc();     // Catch: RemoteException -> L7
    L10:
        return ResponseInfo.zzb(r0);
    L7:
        e = move-exception;
        com.google.android.gms.ads.internal.util.client.zzm.zzl("#007 Could not call remote method.", e);
        goto L10
    }

    @Override // com.google.android.gms.ads.rewardedinterstitial.RewardedInterstitialAd
    @NonNull
    public final RewardItem getRewardItem() {
        zzbza r0 = this.zzb;     // Catch: RemoteException -> L9
        if (r0 == null) goto L5;
        zzbyx r1 = r0.zzd();     // Catch: RemoteException -> L9
    L6:
        if (r1 == null) goto L12;
        return new zzbzk(r1);
    L12:
        return RewardItem.DEFAULT_REWARD;
    L5:
        r1 = null;
    L9:
        e = move-exception;
        com.google.android.gms.ads.internal.util.client.zzm.zzl("#007 Could not call remote method.", e);
        goto L12
    }

    @Override // com.google.android.gms.ads.rewardedinterstitial.RewardedInterstitialAd
    public final void setFullScreenContentCallback(@Nullable FullScreenContentCallback r2) {
        this.zze = r2;
        this.zzd.zzb(r2);
    }

    @Override // com.google.android.gms.ads.rewardedinterstitial.RewardedInterstitialAd
    public final void setImmersiveMode(boolean r2) {
        zzbza r0 = this.zzb;     // Catch: RemoteException -> L6
        if (r0 == null) goto L11;
        r0.zzh(r2);     // Catch: RemoteException -> L6
        return;
    L11:
        return;
    L6:
        e = move-exception;
        com.google.android.gms.ads.internal.util.client.zzm.zzl("#007 Could not call remote method.", e);
    }

    @Override // com.google.android.gms.ads.rewardedinterstitial.RewardedInterstitialAd
    public final void setOnAdMetadataChangedListener(@Nullable OnAdMetadataChangedListener r3) {
        this.zzf = r3;
        zzbza r0 = this.zzb;     // Catch: RemoteException -> L7
        if (r0 == null) goto L12;
        r0.zzi(new com.google.android.gms.ads.internal.client.zzfd(r3));     // Catch: RemoteException -> L7
        return;
    L12:
        return;
    L7:
        e = move-exception;
        com.google.android.gms.ads.internal.util.client.zzm.zzl("#007 Could not call remote method.", e);
    }

    @Override // com.google.android.gms.ads.rewardedinterstitial.RewardedInterstitialAd
    public final void setOnPaidEventListener(@Nullable OnPaidEventListener r3) {
        this.zzg = r3;
        zzbza r0 = this.zzb;     // Catch: RemoteException -> L7
        if (r0 == null) goto L12;
        r0.zzj(new com.google.android.gms.ads.internal.client.zzfe(r3));     // Catch: RemoteException -> L7
        return;
    L12:
        return;
    L7:
        e = move-exception;
        com.google.android.gms.ads.internal.util.client.zzm.zzl("#007 Could not call remote method.", e);
    }

    @Override // com.google.android.gms.ads.rewardedinterstitial.RewardedInterstitialAd
    public final void setServerSideVerificationOptions(ServerSideVerificationOptions r3) {
        zzbza r0 = this.zzb;     // Catch: RemoteException -> L6
        if (r0 == null) goto L11;
        r0.zzl(new zzbzo(r3));     // Catch: RemoteException -> L6
        return;
    L11:
        return;
    L6:
        e = move-exception;
        com.google.android.gms.ads.internal.util.client.zzm.zzl("#007 Could not call remote method.", e);
    }

    @Override // com.google.android.gms.ads.rewardedinterstitial.RewardedInterstitialAd
    public final void show(@NonNull Activity r2, @NonNull OnUserEarnedRewardListener r3) {
        this.zzd.zzc(r3);
        zzbza r4 = this.zzb;     // Catch: RemoteException -> L7
        if (r4 == null) goto L12;
        r4.zzk(this.zzd);     // Catch: RemoteException -> L7
        this.zzb.zzm(ObjectWrapper.wrap(r2));     // Catch: RemoteException -> L7
        return;
    L12:
        return;
    L7:
        e = move-exception;
        com.google.android.gms.ads.internal.util.client.zzm.zzl("#007 Could not call remote method.", e);
    }

    public final void zza(com.google.android.gms.ads.internal.client.zzdx r4, RewardedInterstitialAdLoadCallback r5) {
        zzbza r0 = this.zzb;     // Catch: RemoteException -> L6
        if (r0 == null) goto L11;
        r0.zzg(com.google.android.gms.ads.internal.client.zzp.zza.zza(this.zzc, r4), new zzbzt(r5, this));     // Catch: RemoteException -> L6
        return;
    L11:
        return;
    L6:
        e = move-exception;
        com.google.android.gms.ads.internal.util.client.zzm.zzl("#007 Could not call remote method.", e);
    }
}
