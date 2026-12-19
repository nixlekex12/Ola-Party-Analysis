package com.google.android.gms.ads.rewardedinterstitial;

import android.app.Activity;
import android.content.Context;
import android.os.Bundle;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.google.android.gms.ads.AdRequest;
import com.google.android.gms.ads.FullScreenContentCallback;
import com.google.android.gms.ads.OnPaidEventListener;
import com.google.android.gms.ads.OnUserEarnedRewardListener;
import com.google.android.gms.ads.ResponseInfo;
import com.google.android.gms.ads.admanager.AdManagerAdRequest;
import com.google.android.gms.ads.internal.client.zzba;
import com.google.android.gms.ads.rewarded.OnAdMetadataChangedListener;
import com.google.android.gms.ads.rewarded.RewardItem;
import com.google.android.gms.ads.rewarded.ServerSideVerificationOptions;
import com.google.android.gms.common.internal.Preconditions;
import com.google.android.gms.internal.ads.zzbeg;
import com.google.android.gms.internal.ads.zzbep;
import com.google.android.gms.internal.ads.zzbgi;
import com.google.android.gms.internal.ads.zzbzu;

/* JADX INFO: loaded from: classes2.dex */
public abstract class RewardedInterstitialAd {
    public RewardedInterstitialAd() {
    }

    public static void load(@NonNull final Context r2, @NonNull final String r3, @NonNull final AdRequest r4, @NonNull final RewardedInterstitialAdLoadCallback r5) {
        Preconditions.checkNotNull(r2, "Context cannot be null.");
        Preconditions.checkNotNull(r3, "AdUnitId cannot be null.");
        Preconditions.checkNotNull(r4, "AdRequest cannot be null.");
        Preconditions.checkNotNull(r5, "LoadCallback cannot be null.");
        Preconditions.checkMainThread("#008 Must be called on the main UI thread.");
        zzbep.zza(r2);
        if (((Boolean) zzbgi.zzl.zze()).booleanValue() == false) goto L8;
        zzbeg r0 = zzbep.zzlg;
        if (((Boolean) zzba.zzc().zza(r0)).booleanValue() == false) goto L8;
        com.google.android.gms.ads.internal.util.client.zzb.zzb.execute(new zzb(r2, r3, r4, r5));
        return;
    L8:
        new zzbzu(r2, r3).zza(r4.zza(), r5);
    }

    public static void load(@NonNull final Context r2, @NonNull final String r3, @NonNull final AdManagerAdRequest r4, @NonNull final RewardedInterstitialAdLoadCallback r5) {
        Preconditions.checkNotNull(r2, "Context cannot be null.");
        Preconditions.checkNotNull(r3, "AdUnitId cannot be null.");
        Preconditions.checkNotNull(r4, "AdManagerAdRequest cannot be null.");
        Preconditions.checkNotNull(r5, "LoadCallback cannot be null.");
        Preconditions.checkMainThread("#008 Must be called on the main UI thread.");
        zzbep.zza(r2);
        if (((Boolean) zzbgi.zzl.zze()).booleanValue() == false) goto L8;
        zzbeg r0 = zzbep.zzlg;
        if (((Boolean) zzba.zzc().zza(r0)).booleanValue() == false) goto L8;
        com.google.android.gms.ads.internal.util.client.zzb.zzb.execute(new zza(r2, r3, r4, r5));
        return;
    L8:
        new zzbzu(r2, r3).zza(r4.zza(), r5);
    }

    @NonNull
    public abstract Bundle getAdMetadata();

    @NonNull
    public abstract String getAdUnitId();

    @Nullable
    public abstract FullScreenContentCallback getFullScreenContentCallback();

    @Nullable
    public abstract OnAdMetadataChangedListener getOnAdMetadataChangedListener();

    @Nullable
    public abstract OnPaidEventListener getOnPaidEventListener();

    @NonNull
    public abstract ResponseInfo getResponseInfo();

    @NonNull
    public abstract RewardItem getRewardItem();

    public abstract void setFullScreenContentCallback(@Nullable FullScreenContentCallback r1);

    public abstract void setImmersiveMode(boolean r1);

    public abstract void setOnAdMetadataChangedListener(@Nullable OnAdMetadataChangedListener r1);

    public abstract void setOnPaidEventListener(@Nullable OnPaidEventListener r1);

    public abstract void setServerSideVerificationOptions(@NonNull ServerSideVerificationOptions r1);

    public abstract void show(@NonNull Activity r1, @NonNull OnUserEarnedRewardListener r2);
}
