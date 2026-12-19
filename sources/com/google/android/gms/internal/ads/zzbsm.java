package com.google.android.gms.internal.ads;

import android.os.Bundle;
import android.view.View;
import androidx.annotation.Nullable;
import com.google.android.gms.ads.formats.NativeAd;
import com.google.android.gms.ads.mediation.UnifiedNativeAdMapper;
import com.google.android.gms.dynamic.IObjectWrapper;
import com.google.android.gms.dynamic.ObjectWrapper;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: loaded from: classes3.dex */
public final class zzbsm extends zzbrt {
    private final UnifiedNativeAdMapper zza;

    public zzbsm(UnifiedNativeAdMapper r1) {
        this.zza = r1;
    }

    @Override // com.google.android.gms.internal.ads.zzbru
    public final boolean zzA() {
        return this.zza.getOverrideClickHandling();
    }

    @Override // com.google.android.gms.internal.ads.zzbru
    public final boolean zzB() {
        return this.zza.getOverrideImpressionRecording();
    }

    @Override // com.google.android.gms.internal.ads.zzbru
    public final double zze() {
        if (this.zza.getStarRating() != null) goto L5;
        return -1.0d;
    L5:
        return this.zza.getStarRating().doubleValue();
    }

    @Override // com.google.android.gms.internal.ads.zzbru
    public final float zzf() {
        return this.zza.getMediaContentAspectRatio();
    }

    @Override // com.google.android.gms.internal.ads.zzbru
    public final float zzg() {
        return this.zza.getCurrentTime();
    }

    @Override // com.google.android.gms.internal.ads.zzbru
    public final float zzh() {
        return this.zza.getDuration();
    }

    @Override // com.google.android.gms.internal.ads.zzbru
    public final Bundle zzi() {
        return this.zza.getExtras();
    }

    @Override // com.google.android.gms.internal.ads.zzbru
    @Nullable
    public final com.google.android.gms.ads.internal.client.zzdq zzj() {
        if (this.zza.zzb() != null) goto L5;
        return null;
    L5:
        return this.zza.zzb().zza();
    }

    @Override // com.google.android.gms.internal.ads.zzbru
    @Nullable
    public final zzbho zzk() {
        return null;
    }

    @Override // com.google.android.gms.internal.ads.zzbru
    @Nullable
    public final zzbhv zzl() {
        NativeAd.Image r0 = this.zza.getIcon();
        if (r0 != null) goto L5;
        return null;
    L5:
        return new zzbhi(r0.getDrawable(), r0.getUri(), r0.getScale(), r0.zzb(), r0.zza());
    }

    @Override // com.google.android.gms.internal.ads.zzbru
    @Nullable
    public final IObjectWrapper zzm() {
        View r0 = this.zza.getAdChoicesContent();
        if (r0 != null) goto L7;
        return null;
    L7:
        return ObjectWrapper.wrap(r0);
    }

    @Override // com.google.android.gms.internal.ads.zzbru
    @Nullable
    public final IObjectWrapper zzn() {
        View r0 = this.zza.zza();
        if (r0 != null) goto L7;
        return null;
    L7:
        return ObjectWrapper.wrap(r0);
    }

    @Override // com.google.android.gms.internal.ads.zzbru
    @Nullable
    public final IObjectWrapper zzo() {
        Object r0 = this.zza.zzc();
        if (r0 != null) goto L7;
        return null;
    L7:
        return ObjectWrapper.wrap(r0);
    }

    @Override // com.google.android.gms.internal.ads.zzbru
    public final String zzp() {
        return this.zza.getAdvertiser();
    }

    @Override // com.google.android.gms.internal.ads.zzbru
    public final String zzq() {
        return this.zza.getBody();
    }

    @Override // com.google.android.gms.internal.ads.zzbru
    public final String zzr() {
        return this.zza.getCallToAction();
    }

    @Override // com.google.android.gms.internal.ads.zzbru
    public final String zzs() {
        return this.zza.getHeadline();
    }

    @Override // com.google.android.gms.internal.ads.zzbru
    public final String zzt() {
        return this.zza.getPrice();
    }

    @Override // com.google.android.gms.internal.ads.zzbru
    public final String zzu() {
        return this.zza.getStore();
    }

    @Override // com.google.android.gms.internal.ads.zzbru
    public final List zzv() {
        List<NativeAd.Image> r0 = this.zza.getImages();
        ArrayList r1 = new ArrayList();
        if (r0 == null) goto L9;
        Iterator<NativeAd.Image> r2 = r0.iterator();
    L7:
        if (r2.hasNext() == false) goto L9;
        NativeAd.Image r3 = r2.next();
        r1.add(new zzbhi(r3.getDrawable(), r3.getUri(), r3.getScale(), r3.zzb(), r3.zza()));
    L9:
        return r1;
    }

    @Override // com.google.android.gms.internal.ads.zzbru
    public final void zzw(IObjectWrapper r2) {
        View r3 = (View) ObjectWrapper.unwrap(r2);
        this.zza.handleClick(r3);
    }

    @Override // com.google.android.gms.internal.ads.zzbru
    public final void zzx() {
        this.zza.recordImpression();
    }

    @Override // com.google.android.gms.internal.ads.zzbru
    public final void zzy(IObjectWrapper r2, IObjectWrapper r3, IObjectWrapper r4) {
        HashMap r5 = (HashMap) ObjectWrapper.unwrap(r3);
        HashMap r6 = (HashMap) ObjectWrapper.unwrap(r4);
        View r7 = (View) ObjectWrapper.unwrap(r2);
        this.zza.trackViews(r7, r5, r6);
    }

    @Override // com.google.android.gms.internal.ads.zzbru
    public final void zzz(IObjectWrapper r2) {
        View r3 = (View) ObjectWrapper.unwrap(r2);
        this.zza.untrackView(r3);
    }
}
