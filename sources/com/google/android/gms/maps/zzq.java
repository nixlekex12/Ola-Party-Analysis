package com.google.android.gms.maps;

import com.google.android.gms.maps.internal.zzbg;
import com.google.android.gms.maps.model.Polyline;

/* JADX INFO: loaded from: classes3.dex */
final class zzq extends zzbg {
    private final /* synthetic */ GoogleMap.OnPolylineClickListener zzy;

    zzq(GoogleMap r1, GoogleMap.OnPolylineClickListener r2) {
        this.zzy = r2;
    }

    @Override // com.google.android.gms.maps.internal.zzbf
    public final void zza(com.google.android.gms.internal.maps.zzz r3) {
        this.zzy.onPolylineClick(new Polyline(r3));
    }
}
