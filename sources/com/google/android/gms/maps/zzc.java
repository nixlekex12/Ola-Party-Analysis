package com.google.android.gms.maps;

import com.google.android.gms.maps.internal.zzau;
import com.google.android.gms.maps.model.Marker;

/* JADX INFO: loaded from: classes3.dex */
final class zzc extends zzau {
    private final /* synthetic */ GoogleMap.OnMarkerDragListener zzk;

    zzc(GoogleMap r1, GoogleMap.OnMarkerDragListener r2) {
        this.zzk = r2;
    }

    @Override // com.google.android.gms.maps.internal.zzat
    public final void zzb(com.google.android.gms.internal.maps.zzt r3) {
        this.zzk.onMarkerDragStart(new Marker(r3));
    }

    @Override // com.google.android.gms.maps.internal.zzat
    public final void zzc(com.google.android.gms.internal.maps.zzt r3) {
        this.zzk.onMarkerDragEnd(new Marker(r3));
    }

    @Override // com.google.android.gms.maps.internal.zzat
    public final void zzd(com.google.android.gms.internal.maps.zzt r3) {
        this.zzk.onMarkerDrag(new Marker(r3));
    }
}
