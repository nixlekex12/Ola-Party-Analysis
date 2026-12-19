package com.google.android.gms.ads.admanager;

import android.content.Context;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.google.android.gms.ads.internal.client.zzba;
import com.google.android.gms.ads.interstitial.InterstitialAd;
import com.google.android.gms.common.internal.Preconditions;
import com.google.android.gms.internal.ads.zzbeg;
import com.google.android.gms.internal.ads.zzbep;
import com.google.android.gms.internal.ads.zzbgi;
import com.google.android.gms.internal.ads.zzboj;

/* JADX INFO: loaded from: classes2.dex */
public abstract class AdManagerInterstitialAd extends InterstitialAd {
    public AdManagerInterstitialAd() {
    }

    public static void load(@NonNull final Context r2, @NonNull final String r3, @NonNull final AdManagerAdRequest r4, @NonNull final AdManagerInterstitialAdLoadCallback r5) {
        Preconditions.checkNotNull(r2, "Context cannot be null.");
        Preconditions.checkNotNull(r3, "AdUnitId cannot be null.");
        Preconditions.checkNotNull(r4, "AdManagerAdRequest cannot be null.");
        Preconditions.checkNotNull(r5, "LoadCallback cannot be null.");
        Preconditions.checkMainThread("#008 Must be called on the main UI thread.");
        zzbep.zza(r2);
        if (((Boolean) zzbgi.zzi.zze()).booleanValue() == false) goto L8;
        zzbeg r0 = zzbep.zzlg;
        if (((Boolean) zzba.zzc().zza(r0)).booleanValue() == false) goto L8;
        com.google.android.gms.ads.internal.util.client.zzb.zzb.execute(new zzc(r2, r3, r4, r5));
        return;
    L8:
        new zzboj(r2, r3).zza(r4.zza(), r5);
    }

    @Nullable
    public abstract AppEventListener getAppEventListener();

    public abstract void setAppEventListener(@Nullable AppEventListener r1);
}
