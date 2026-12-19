package com.google.android.gms.ads.admanager;

import android.content.Context;
import android.util.AttributeSet;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.annotation.RequiresPermission;
import com.google.android.gms.ads.AdSize;
import com.google.android.gms.ads.BaseAdView;
import com.google.android.gms.ads.VideoController;
import com.google.android.gms.ads.VideoOptions;
import com.google.android.gms.ads.internal.client.zzba;
import com.google.android.gms.ads.internal.client.zzbu;
import com.google.android.gms.common.internal.Preconditions;
import com.google.android.gms.internal.ads.zzbeg;
import com.google.android.gms.internal.ads.zzbep;
import com.google.android.gms.internal.ads.zzbgi;
import com.google.android.gms.internal.ads.zzbwj;

/* JADX INFO: loaded from: classes2.dex */
public final class AdManagerAdView extends BaseAdView {
    public AdManagerAdView(@NonNull Context r2) {
        super(r2, 0);
        Preconditions.checkNotNull(r2, "Context cannot be null");
    }

    public AdManagerAdView(@NonNull Context r2, @NonNull AttributeSet r3) {
        super(r2, r3, true);
        Preconditions.checkNotNull(r2, "Context cannot be null");
    }

    public AdManagerAdView(@NonNull Context r7, @NonNull AttributeSet r8, int r9) {
        super(r7, r8, r9, 0, true);
        Preconditions.checkNotNull(r7, "Context cannot be null");
    }

    @Nullable
    public AdSize[] getAdSizes() {
        return this.zza.zzC();
    }

    @Nullable
    public AppEventListener getAppEventListener() {
        return this.zza.zzh();
    }

    @NonNull
    public VideoController getVideoController() {
        return this.zza.zzf();
    }

    @Nullable
    public VideoOptions getVideoOptions() {
        return this.zza.zzg();
    }

    @RequiresPermission
    public void loadAd(@NonNull final AdManagerAdRequest r3) {
        Preconditions.checkMainThread("#008 Must be called on the main UI thread.");
        zzbep.zza(getContext());
        if (((Boolean) zzbgi.zzf.zze()).booleanValue() == false) goto L8;
        zzbeg r0 = zzbep.zzlg;
        if (((Boolean) zzba.zzc().zza(r0)).booleanValue() == false) goto L8;
        com.google.android.gms.ads.internal.util.client.zzb.zzb.execute(new zzb(this, r3));
        return;
    L8:
        this.zza.zzm(r3.zza());
    }

    public void recordManualImpression() {
        this.zza.zzo();
    }

    public void setAdSizes(@NonNull AdSize... r2) {
        if (r2 == null) goto L8;
        if (r2.length <= 0) goto L8;
        this.zza.zzt(r2);
        return;
    L8:
        throw new IllegalArgumentException("The supported ad sizes must contain at least one valid ad size.");
    }

    public void setAppEventListener(@Nullable AppEventListener r2) {
        this.zza.zzv(r2);
    }

    public void setManualImpressionsEnabled(boolean r2) {
        this.zza.zzw(r2);
    }

    public void setVideoOptions(@NonNull VideoOptions r2) {
        this.zza.zzy(r2);
    }

    final /* synthetic */ void zza(AdManagerAdRequest r3) {
        this.zza.zzm(r3.zza());     // Catch: IllegalStateException -> L4
        return;
    L4:
        e = move-exception;
        zzbwj.zza(getContext()).zzh(e, "AdManagerAdView.loadAd");
    }

    public final boolean zzb(zzbu r2) {
        return this.zza.zzz(r2);
    }
}
