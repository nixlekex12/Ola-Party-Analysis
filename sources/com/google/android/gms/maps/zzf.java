package com.google.android.gms.maps;

import com.google.android.gms.maps.model.Marker;

/* JADX INFO: loaded from: classes3.dex */
final class zzf extends com.google.android.gms.maps.internal.zzae {
    private final /* synthetic */ GoogleMap.OnInfoWindowCloseListener zzn;

    zzf(GoogleMap r1, GoogleMap.OnInfoWindowCloseListener r2) {
        this.zzn = r2;
    }

    @Override // com.google.android.gms.maps.internal.zzad
    public final void zzg(com.google.android.gms.internal.maps.zzt r3) {
        this.zzn.onInfoWindowClose(new Marker(r3));
    }
}
