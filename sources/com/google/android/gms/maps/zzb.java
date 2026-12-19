package com.google.android.gms.maps;

import com.google.android.gms.maps.internal.zzas;
import com.google.android.gms.maps.model.Marker;

/* JADX INFO: loaded from: classes3.dex */
final class zzb extends zzas {
    private final /* synthetic */ GoogleMap.OnMarkerClickListener zzj;

    zzb(GoogleMap r1, GoogleMap.OnMarkerClickListener r2) {
        this.zzj = r2;
    }

    @Override // com.google.android.gms.maps.internal.zzar
    public final boolean zza(com.google.android.gms.internal.maps.zzt r3) {
        return this.zzj.onMarkerClick(new Marker(r3));
    }
}
