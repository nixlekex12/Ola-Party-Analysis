package com.google.android.gms.maps;

import com.google.android.gms.maps.internal.zzao;
import com.google.android.gms.maps.model.LatLng;

/* JADX INFO: loaded from: classes3.dex */
final class zzz extends zzao {
    private final /* synthetic */ GoogleMap.OnMapLongClickListener zzah;

    zzz(GoogleMap r1, GoogleMap.OnMapLongClickListener r2) {
        this.zzah = r2;
    }

    @Override // com.google.android.gms.maps.internal.zzan
    public final void onMapLongClick(LatLng r2) {
        this.zzah.onMapLongClick(r2);
    }
}
