package com.google.android.gms.ads.search;

import android.content.Context;
import android.util.AttributeSet;
import android.view.View;
import android.view.ViewGroup;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.annotation.RequiresPermission;
import com.google.android.gms.ads.AdListener;
import com.google.android.gms.ads.AdSize;
import com.google.android.gms.ads.internal.client.zzea;
import com.google.android.gms.ads.internal.util.client.zzm;
import org.checkerframework.checker.initialization.qual.NotOnlyInitialized;

/* JADX INFO: loaded from: classes2.dex */
public final class SearchAdView extends ViewGroup {

    @NotOnlyInitialized
    private final zzea zza;

    public SearchAdView(@NonNull Context r1) {
        super(r1);
        this.zza = new zzea(this);
    }

    public SearchAdView(@NonNull Context r2, @NonNull AttributeSet r3) {
        super(r2, r3);
        this.zza = new zzea(this, r3, false);
    }

    public SearchAdView(@NonNull Context r1, @NonNull AttributeSet r2, int r3) {
        super(r1, r2, r3);
        this.zza = new zzea(this, r2, false);
    }

    public void destroy() {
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

    @RequiresPermission
    public void loadAd(@NonNull DynamicHeightSearchAdRequest r3) {
        if (AdSize.SEARCH.equals(getAdSize()) == false) goto L7;
        this.zza.zzm(r3.zza());
        return;
    L7:
        throw new IllegalStateException("You must use AdSize.SEARCH for a DynamicHeightSearchAdRequest");
    }

    @RequiresPermission
    public void loadAd(@NonNull SearchAdRequest r2) {
        this.zza.zzm(r2.zza());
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
        this.zza.zzn();
    }

    public void resume() {
        this.zza.zzp();
    }

    public void setAdListener(@NonNull AdListener r2) {
        this.zza.zzr(r2);
    }

    public void setAdSize(@NonNull AdSize r3) {
        this.zza.zzs(new AdSize[]{r3});
    }

    public void setAdUnitId(@NonNull String r2) {
        this.zza.zzu(r2);
    }
}
