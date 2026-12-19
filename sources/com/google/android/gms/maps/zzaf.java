package com.google.android.gms.maps;

import com.google.android.gms.maps.internal.zzbm;
import com.google.android.gms.maps.model.StreetViewPanoramaOrientation;

/* JADX INFO: loaded from: classes3.dex */
final class zzaf extends zzbm {
    private final /* synthetic */ StreetViewPanorama.OnStreetViewPanoramaClickListener zzbr;

    zzaf(StreetViewPanorama r1, StreetViewPanorama.OnStreetViewPanoramaClickListener r2) {
        this.zzbr = r2;
    }

    @Override // com.google.android.gms.maps.internal.zzbl
    public final void onStreetViewPanoramaClick(StreetViewPanoramaOrientation r2) {
        this.zzbr.onStreetViewPanoramaClick(r2);
    }
}
