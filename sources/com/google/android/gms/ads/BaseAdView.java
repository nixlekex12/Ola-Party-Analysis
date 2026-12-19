package com.google.android.gms.ads;

import android.content.Context;
import android.util.AttributeSet;
import android.view.View;
import android.view.ViewGroup;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.annotation.RequiresPermission;
import com.google.android.gms.ads.admanager.AppEventListener;
import com.google.android.gms.ads.internal.client.zzba;
import com.google.android.gms.ads.internal.client.zzea;
import com.google.android.gms.ads.internal.util.client.zzm;
import com.google.android.gms.common.internal.Preconditions;
import com.google.android.gms.internal.ads.zzbeg;
import com.google.android.gms.internal.ads.zzbep;
import com.google.android.gms.internal.ads.zzbgi;
import org.checkerframework.checker.initialization.qual.NotOnlyInitialized;

/* JADX INFO: loaded from: classes2.dex */
public abstract class BaseAdView extends ViewGroup {

    @NotOnlyInitialized
    protected final zzea zza;

    protected BaseAdView(@NonNull Context r1, int r2) {
        super(r1);
        this.zza = new zzea(this, r2);
    }

    protected BaseAdView(@NonNull Context r2, @NonNull AttributeSet r3, int r4) {
        super(r2, r3);
        this.zza = new zzea(this, r3, false, r4);
    }

    protected BaseAdView(@NonNull Context r1, @NonNull AttributeSet r2, int r3, int r4) {
        super(r1, r2, r3);
        this.zza = new zzea(this, r2, false, r4);
    }

    protected BaseAdView(@NonNull Context r1, @NonNull AttributeSet r2, int r3, int r4, boolean r5) {
        super(r1, r2, r3);
        this.zza = new zzea(this, r2, r5, r4);
    }

    protected BaseAdView(@NonNull Context r1, @NonNull AttributeSet r2, boolean r3) {
        super(r1, r2);
        this.zza = new zzea(this, r2, r3);
    }

    public void destroy() {
        zzbep.zza(getContext());
        if (((Boolean) zzbgi.zze.zze()).booleanValue() == false) goto L8;
        zzbeg r0 = zzbep.zzld;
        if (((Boolean) zzba.zzc().zza(r0)).booleanValue() == false) goto L8;
        com.google.android.gms.ads.internal.util.client.zzb.zzb.execute(new zzd(this));
        return;
    L8:
        this.zza.zzk();
    }

    @NonNull
    public AdListener getAdListener() {
        return this.zza.zza();
    }

    @Nullable
    public AdSize getAdSize() {
        return this.zza.zzb();
    }

    @NonNull
    public String getAdUnitId() {
        return this.zza.zzj();
    }

    @Nullable
    public OnPaidEventListener getOnPaidEventListener() {
        return this.zza.zzc();
    }

    @Nullable
    public ResponseInfo getResponseInfo() {
        return this.zza.zzd();
    }

    public boolean isCollapsible() {
        return this.zza.zzA();
    }

    public boolean isLoading() {
        return this.zza.zzB();
    }

    @RequiresPermission
    public void loadAd(@NonNull final AdRequest r3) {
        Preconditions.checkMainThread("#008 Must be called on the main UI thread.");
        zzbep.zza(getContext());
        if (((Boolean) zzbgi.zzf.zze()).booleanValue() == false) goto L8;
        zzbeg r0 = zzbep.zzlg;
        if (((Boolean) zzba.zzc().zza(r0)).booleanValue() == false) goto L8;
        com.google.android.gms.ads.internal.util.client.zzb.zzb.execute(new zzf(this, r3));
        return;
    L8:
        this.zza.zzm(r3.zza);
    }

    @Override // android.view.ViewGroup, android.view.View
    protected void onLayout(boolean r3, int r4, int r5, int r6, int r7) {
        View r8 = getChildAt(0);
        if (r8 != null) goto L5;
        return;
    L5:
        if (r8.getVisibility() == 8) goto L9;
        int r0 = r8.getMeasuredWidth();
        int r1 = r8.getMeasuredHeight();
        int r9 = ((r6 - r4) - r0) / 2;
        int r10 = ((r7 - r5) - r1) / 2;
        r8.layout(r9, r10, r0 + r9, r1 + r10);
        return;
    }

    @Override // android.view.View
    protected void onMeasure(int r5, int r6) {
        int r0 = 0;
        View r1 = getChildAt(0);
        if (r1 != null) goto L5;
    L16:
        AdSize r2 = getAdSize();     // Catch: NullPointerException -> L9
    L11:
        if (r2 == null) goto L13;
        Context r3 = getContext();
        int r4 = r2.getWidthInPixels(r3);
        int r7 = r2.getHeightInPixels(r3);
        r0 = r4;
    L14:
        int r8 = Math.max(r0, getSuggestedMinimumWidth());
        int r9 = Math.max(r7, getSuggestedMinimumHeight());
        setMeasuredDimension(View.resolveSize(r8, r5), View.resolveSize(r9, r6));
        return;
    L13:
        r7 = 0;
    L9:
        e = move-exception;
        zzm.zzh("Unable to retrieve ad size.", e);
        r2 = null;
        goto L11
    L5:
        if (r1.getVisibility() == 8) goto L16;
        measureChild(r1, r5, r6);
        r0 = r1.getMeasuredWidth();
        r7 = r1.getMeasuredHeight();
        goto L14
    }

    public void pause() {
        zzbep.zza(getContext());
        if (((Boolean) zzbgi.zzg.zze()).booleanValue() == false) goto L8;
        zzbeg r0 = zzbep.zzle;
        if (((Boolean) zzba.zzc().zza(r0)).booleanValue() == false) goto L8;
        com.google.android.gms.ads.internal.util.client.zzb.zzb.execute(new zze(this));
        return;
    L8:
        this.zza.zzn();
    }

    public void resume() {
        zzbep.zza(getContext());
        if (((Boolean) zzbgi.zzh.zze()).booleanValue() == false) goto L8;
        zzbeg r0 = zzbep.zzlc;
        if (((Boolean) zzba.zzc().zza(r0)).booleanValue() == false) goto L8;
        com.google.android.gms.ads.internal.util.client.zzb.zzb.execute(new zzc(this));
        return;
    L8:
        this.zza.zzp();
    }

    /* JADX WARN: Multi-variable type inference failed */
    public void setAdListener(@NonNull AdListener r3) {
        this.zza.zzr(r3);
        if (r3 != 0) goto L7;
        this.zza.zzq(null);
        return;
    L7:
        if ((r3 instanceof com.google.android.gms.ads.internal.client.zza) == false) goto L10;
        this.zza.zzq((com.google.android.gms.ads.internal.client.zza) r3);
    L10:
        if ((r3 instanceof AppEventListener) == false) goto L13;
        this.zza.zzv((AppEventListener) r3);
        return;
    }

    public void setAdSize(@NonNull AdSize r3) {
        this.zza.zzs(new AdSize[]{r3});
    }

    public void setAdUnitId(@NonNull String r2) {
        this.zza.zzu(r2);
    }

    public void setOnPaidEventListener(@Nullable OnPaidEventListener r2) {
        this.zza.zzx(r2);
    }
}
