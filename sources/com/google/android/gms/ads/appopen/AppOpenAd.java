package com.google.android.gms.ads.appopen;

import android.app.Activity;
import android.content.Context;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.google.android.gms.ads.AdLoadCallback;
import com.google.android.gms.ads.AdRequest;
import com.google.android.gms.ads.FullScreenContentCallback;
import com.google.android.gms.ads.OnPaidEventListener;
import com.google.android.gms.ads.ResponseInfo;
import com.google.android.gms.ads.admanager.AdManagerAdRequest;
import com.google.android.gms.ads.internal.client.zzba;
import com.google.android.gms.common.internal.Preconditions;
import com.google.android.gms.internal.ads.zzbco;
import com.google.android.gms.internal.ads.zzbeg;
import com.google.android.gms.internal.ads.zzbep;
import com.google.android.gms.internal.ads.zzbgi;

/* JADX INFO: loaded from: classes2.dex */
public abstract class AppOpenAd {

    public static abstract class AppOpenAdLoadCallback extends AdLoadCallback<AppOpenAd> {
        public AppOpenAdLoadCallback() {
        }
    }

    public @interface AppOpenAdOrientation {
    }

    public AppOpenAd() {
    }

    @Deprecated
    public static void load(@NonNull final Context r8, @NonNull final String r9, @NonNull final AdRequest r10, @AppOpenAdOrientation final int r11, @NonNull final AppOpenAdLoadCallback r12) {
        Preconditions.checkNotNull(r8, "Context cannot be null.");
        Preconditions.checkNotNull(r9, "adUnitId cannot be null.");
        Preconditions.checkNotNull(r10, "AdRequest cannot be null.");
        Preconditions.checkMainThread("#008 Must be called on the main UI thread.");
        zzbep.zza(r8);
        if (((Boolean) zzbgi.zzd.zze()).booleanValue() == false) goto L8;
        zzbeg r0 = zzbep.zzlg;
        if (((Boolean) zzba.zzc().zza(r0)).booleanValue() == false) goto L8;
        com.google.android.gms.ads.internal.util.client.zzb.zzb.execute(new zzb(r8, r9, r10, r11, r12));
        return;
    L8:
        new zzbco(r8, r9, r10.zza(), r11, r12).zza();
    }

    public static void load(@NonNull final Context r8, @NonNull final String r9, @NonNull final AdRequest r10, @NonNull final AppOpenAdLoadCallback r11) {
        Preconditions.checkNotNull(r8, "Context cannot be null.");
        Preconditions.checkNotNull(r9, "adUnitId cannot be null.");
        Preconditions.checkNotNull(r10, "AdRequest cannot be null.");
        Preconditions.checkMainThread("#008 Must be called on the main UI thread.");
        zzbep.zza(r8);
        if (((Boolean) zzbgi.zzd.zze()).booleanValue() == false) goto L8;
        zzbeg r0 = zzbep.zzlg;
        if (((Boolean) zzba.zzc().zza(r0)).booleanValue() == false) goto L8;
        com.google.android.gms.ads.internal.util.client.zzb.zzb.execute(new zza(r8, r9, r10, r11));
        return;
    L8:
        new zzbco(r8, r9, r10.zza(), 3, r11).zza();
    }

    @Deprecated
    public static void load(@NonNull final Context r8, @NonNull final String r9, @NonNull final AdManagerAdRequest r10, @AppOpenAdOrientation final int r11, @NonNull final AppOpenAdLoadCallback r12) {
        Preconditions.checkNotNull(r8, "Context cannot be null.");
        Preconditions.checkNotNull(r9, "adUnitId cannot be null.");
        Preconditions.checkNotNull(r10, "AdManagerAdRequest cannot be null.");
        Preconditions.checkMainThread("#008 Must be called on the main UI thread.");
        zzbep.zza(r8);
        if (((Boolean) zzbgi.zzd.zze()).booleanValue() == false) goto L8;
        zzbeg r0 = zzbep.zzlg;
        if (((Boolean) zzba.zzc().zza(r0)).booleanValue() == false) goto L8;
        com.google.android.gms.ads.internal.util.client.zzb.zzb.execute(new zzc(r8, r9, r10, r11, r12));
        return;
    L8:
        new zzbco(r8, r9, r10.zza(), r11, r12).zza();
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
