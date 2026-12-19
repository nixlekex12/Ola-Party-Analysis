package com.google.android.gms.ads.interstitial;

import android.app.Activity;
import android.content.Context;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.google.android.gms.ads.AdRequest;
import com.google.android.gms.ads.FullScreenContentCallback;
import com.google.android.gms.ads.OnPaidEventListener;
import com.google.android.gms.ads.ResponseInfo;
import com.google.android.gms.ads.internal.client.zzba;
import com.google.android.gms.ads.internal.util.client.zzb;
import com.google.android.gms.common.internal.Preconditions;
import com.google.android.gms.internal.ads.zzbeg;
import com.google.android.gms.internal.ads.zzbep;
import com.google.android.gms.internal.ads.zzbgi;
import com.google.android.gms.internal.ads.zzboj;

/* JADX INFO: loaded from: classes2.dex */
public abstract class InterstitialAd {
    public InterstitialAd() {
    }

    public static void load(@NonNull final Context r2, @NonNull final String r3, @NonNull final AdRequest r4, @NonNull final InterstitialAdLoadCallback r5) {
        Preconditions.checkNotNull(r2, "Context cannot be null.");
        Preconditions.checkNotNull(r3, "AdUnitId cannot be null.");
        Preconditions.checkNotNull(r4, "AdRequest cannot be null.");
        Preconditions.checkNotNull(r5, "LoadCallback cannot be null.");
        Preconditions.checkMainThread("#008 Must be called on the main UI thread.");
        zzbep.zza(r2);
        if (((Boolean) zzbgi.zzi.zze()).booleanValue() == false) goto L8;
        zzbeg r0 = zzbep.zzlg;
        if (((Boolean) zzba.zzc().zza(r0)).booleanValue() == false) goto L8;
        zzb.zzb.execute(new zza(r2, r3, r4, r5));
        return;
    L8:
        new zzboj(r2, r3).zza(r4.zza(), r5);
    }

    @NonNull
    public abstract String getAdUnitId();

    @Nullable
    public abstract FullScreenContentCallback getFullScreenContentCallback();

    @Nullable
    public abstract OnPaidEventListener getOnPaidEventListener();

    @NonNull
    public abstract ResponseInfo getResponseInfo();

    public abstract void setFullScreenContentCallback(@Nullable FullScreenContentCallback r1);

    public abstract void setImmersiveMode(boolean r1);

    public abstract void setOnPaidEventListener(@Nullable OnPaidEventListener r1);

    public abstract void show(@NonNull Activity r1);
}
