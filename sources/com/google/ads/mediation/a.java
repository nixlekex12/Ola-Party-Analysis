package com.google.ads.mediation;

import android.view.View;
import com.google.android.gms.ads.formats.UnifiedNativeAd;
import com.google.android.gms.ads.formats.zze;
import com.google.android.gms.ads.formats.zzj;
import com.google.android.gms.ads.mediation.UnifiedNativeAdMapper;
import java.util.Map;

/* JADX INFO: loaded from: classes2.dex */
final class a extends UnifiedNativeAdMapper {
    private final UnifiedNativeAd a;

    public a(UnifiedNativeAd r2) {
        this.a = r2;
        setHeadline(r2.zzh());
        setImages(r2.zzk());
        setBody(r2.zzf());
        setIcon(r2.zzb());
        setCallToAction(r2.zzg());
        setAdvertiser(r2.zze());
        setStarRating(r2.zzc());
        setStore(r2.zzj());
        setPrice(r2.zzi());
        zzd(r2.zzd());
        setOverrideImpressionRecording(true);
        setOverrideClickHandling(true);
        zze(r2.zza());
    }

    @Override // com.google.android.gms.ads.mediation.UnifiedNativeAdMapper
    public final void trackViews(View r1, Map<String, View> r2, Map<String, View> r3) {
        if ((r1 instanceof zzj) == false) goto L5;
        zzj r4 = (zzj) r1;
        throw null;
    L5:
        if (((zze) zze.zza.get(r1)) != null) goto L7;
        return;
    L7:
        throw null;
    }
}
