package com.google.android.gms.maps;

import com.google.android.gms.maps.model.LatLng;

/* JADX INFO: loaded from: classes3.dex */
final class zzy extends com.google.android.gms.maps.internal.zzak {
    private final /* synthetic */ GoogleMap.OnMapClickListener zzag;

    zzy(GoogleMap r1, GoogleMap.OnMapClickListener r2) {
        this.zzag = r2;
    }

    @Override // com.google.android.gms.maps.internal.zzaj
    public final void onMapClick(LatLng r2) {
        this.zzag.onMapClick(r2);
    }
}
