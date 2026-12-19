package com.google.android.gms.maps;

import com.google.android.gms.maps.internal.zzbi;
import com.google.android.gms.maps.model.StreetViewPanoramaCamera;

/* JADX INFO: loaded from: classes3.dex */
final class zzae extends zzbi {
    private final /* synthetic */ StreetViewPanorama.OnStreetViewPanoramaCameraChangeListener zzbq;

    zzae(StreetViewPanorama r1, StreetViewPanorama.OnStreetViewPanoramaCameraChangeListener r2) {
        this.zzbq = r2;
    }

    @Override // com.google.android.gms.maps.internal.zzbh
    public final void onStreetViewPanoramaCameraChange(StreetViewPanoramaCamera r2) {
        this.zzbq.onStreetViewPanoramaCameraChange(r2);
    }
}
