package com.google.android.gms.maps;

import com.google.android.gms.maps.internal.zzbk;
import com.google.android.gms.maps.model.StreetViewPanoramaLocation;

/* JADX INFO: loaded from: classes3.dex */
final class zzad extends zzbk {
    private final /* synthetic */ StreetViewPanorama.OnStreetViewPanoramaChangeListener zzbp;

    zzad(StreetViewPanorama r1, StreetViewPanorama.OnStreetViewPanoramaChangeListener r2) {
        this.zzbp = r2;
    }

    @Override // com.google.android.gms.maps.internal.zzbj
    public final void onStreetViewPanoramaChange(StreetViewPanoramaLocation r2) {
        this.zzbp.onStreetViewPanoramaChange(r2);
    }
}
