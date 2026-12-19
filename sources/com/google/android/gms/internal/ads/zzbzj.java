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
import com.google.android.gms.ads.rewarded.RewardedAd;
import com.google.android.gms.ads.rewarded.RewardedAdLoadCallback;
import com.google.android.gms.ads.rewarded.ServerSideVerificationOptions;
import com.google.android.gms.dynamic.ObjectWrapper;
import javax.annotation.ParametersAreNonnullByDefault;

/* JADX INFO: loaded from: classes3.dex */
@ParametersAreNonnullByDefault
public final class zzbzj extends RewardedAd {
    private final String zza;
    private final zzbza zzb;
    private final Context zzc;
    private final zzbzs zzd;

    @Nullable
    private OnAdMetadataChangedListener zze;

    @Nullable
    private OnPaidEventListener zzf;

    @Nullable
    private FullScreenContentCallback zzg;

    public zzbzj(Context r3, String r4) {
        this.zzc = r3.getApplicationContext();
        this.zza = r4;
        this.zzb = com.google.android.gms.ads.internal.client.zzay.zza().zzq(r3, r4, new zzbrb());
        this.zzd = new zzbzs();
    }

    @Override // com.google.android.gms.ads.rewarded.RewardedAd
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

    @Override // com.google.android.gms.ads.rewarded.RewardedAd
    @NonNull
    public final String getAdUnitId() {
        return this.zza;
    }

    @Override // com.google.android.gms.ads.rewarded.RewardedAd
    @Nullable
    public final FullScreenContentCallback getFullScreenContentCallback() {
        return this.zzg;
    }

    @Override // com.google.android.gms.ads.rewarded.RewardedAd
    @Nullable
    public final OnAdMetadataChangedListener getOnAdMetadataChangedListener() {
        return this.zze;
    }

    @Override // com.google.android.gms.ads.rewarded.RewardedAd
    @Nullable
    public final OnPaidEventListener getOnPaidEventListener() {
        return this.zzf;
    }

    @Override // com.google.android.gms.ads.rewarded.RewardedAd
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

    @Override // com.google.android.gms.ads.rewarded.RewardedAd
    @NonNull
    public final RewardItem getRewardItem() {
        zzbza r0 = this.zzb;     // Catch: RemoteException -> L11
        if (r0 == null) goto L5;
        zzbyx r1 = r0.zzd();     // Catch: RemoteException -> L11
    L6:
        if (r1 != null) goto L10;
        return RewardItem.DEFAULT_REWARD;
    L10:
        return new zzbzk(r1);
    L5:
        r1 = null;
    L11:
        e = move-exception;
        com.google.android.gms.ads.internal.util.client.zzm.zzl("#007 Could not call remote method.", e);
        return RewardItem.DEFAULT_REWARD;
    }

    @Override // com.google.android.gms.ads.rewarded.RewardedAd
    public final void setFullScreenContentCallback(@Nullable FullScreenContentCallback r2) {
        this.zzg = r2;
        this.zzd.zzb(r2);
    }

    @Override // com.google.android.gms.ads.rewarded.RewardedAd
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

    @Override // com.google.android.gms.ads.rewarded.RewardedAd
    public final void setOnAdMetadataChangedListener(@Nullable OnAdMetadataChangedListener r3) {
        this.zze = r3;     // Catch: RemoteException -> L6
        zzbza r0 = this.zzb;     // Catch: RemoteException -> L6
        if (r0 == null) goto L11;
        r0.zzi(new com.google.android.gms.ads.internal.client.zzfd(r3));     // Catch: RemoteException -> L6
        return;
    L11:
        return;
    L6:
        e = move-exception;
        com.google.android.gms.ads.internal.util.client.zzm.zzl("#007 Could not call remote method.", e);
    }

    @Override // com.google.android.gms.ads.rewarded.RewardedAd
    public final void setOnPaidEventListener(@Nullable OnPaidEventListener r3) {
        this.zzf = r3;     // Catch: RemoteException -> L6
        zzbza r0 = this.zzb;     // Catch: RemoteException -> L6
        if (r0 == null) goto L11;
        r0.zzj(new com.google.android.gms.ads.internal.client.zzfe(r3));     // Catch: RemoteException -> L6
        return;
    L11:
        return;
    L6:
        e = move-exception;
        com.google.android.gms.ads.internal.util.client.zzm.zzl("#007 Could not call remote method.", e);
    }

    @Override // com.google.android.gms.ads.rewarded.RewardedAd
    public final void setServerSideVerificationOptions(@Nullable ServerSideVerificationOptions r3) {
        if (r3 == null) goto L12;
        zzbza r0 = this.zzb;     // Catch: RemoteException -> L7
        if (r0 == null) goto L13;
        r0.zzl(new zzbzo(r3));     // Catch: RemoteException -> L7
        return;
    L13:
        return;
    L7:
        e = move-exception;
        com.google.android.gms.ads.internal.util.client.zzm.zzl("#007 Could not call remote method.", e);
        return;
    }

    @Override // com.google.android.gms.ads.rewarded.RewardedAd
    public final void show(@NonNull Activity r2, @NonNull OnUserEarnedRewardListener r3) {
        this.zzd.zzc(r3);
        if (r2 != null) goto L12;
        com.google.android.gms.ads.internal.util.client.zzm.zzj("The activity for show is null, will proceed with show using the context provided when loading the ad.");
    L12:
        zzbza r4 = this.zzb;     // Catch: RemoteException -> L9
        if (r4 == null) goto L14;
        r4.zzk(this.zzd);     // Catch: RemoteException -> L9
        this.zzb.zzm(ObjectWrapper.wrap(r2));     // Catch: RemoteException -> L9
        return;
    L14:
        return;
    L9:
        e = move-exception;
        com.google.android.gms.ads.internal.util.client.zzm.zzl("#007 Could not call remote method.", e);
    }

    public final void zza(com.google.android.gms.ads.internal.client.zzdx r4, RewardedAdLoadCallback r5) {
        zzbza r0 = this.zzb;     // Catch: RemoteException -> L6
        if (r0 == null) goto L11;
        r0.zzf(com.google.android.gms.ads.internal.client.zzp.zza.zza(this.zzc, r4), new zzbzn(r5, this));     // Catch: RemoteException -> L6
        return;
    L11:
        return;
    L6:
        e = move-exception;
        com.google.android.gms.ads.internal.util.client.zzm.zzl("#007 Could not call remote method.", e);
    }
}
