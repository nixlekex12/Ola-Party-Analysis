package com.google.android.gms.maps;

import com.google.android.gms.maps.internal.zzbo;
import com.google.android.gms.maps.model.StreetViewPanoramaOrientation;

/* JADX INFO: loaded from: classes3.dex */
final class zzag extends zzbo {
    private final /* synthetic */ StreetViewPanorama.OnStreetViewPanoramaLongClickListener zzbs;

    zzag(StreetViewPanorama r1, StreetViewPanorama.OnStreetViewPanoramaLongClickListener r2) {
        this.zzbs = r2;
    }

    @Override // com.google.android.gms.maps.internal.zzbn
    public final void onStreetViewPanoramaLongClick(StreetViewPanoramaOrientation r2) {
        this.zzbs.onStreetViewPanoramaLongClick(r2);
    }
}
