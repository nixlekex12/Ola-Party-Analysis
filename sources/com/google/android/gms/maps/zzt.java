package com.google.android.gms.maps;

import com.google.android.gms.maps.model.CameraPosition;

/* JADX INFO: loaded from: classes3.dex */
final class zzt extends com.google.android.gms.maps.internal.zzm {
    private final /* synthetic */ GoogleMap.OnCameraChangeListener zzab;

    zzt(GoogleMap r1, GoogleMap.OnCameraChangeListener r2) {
        this.zzab = r2;
    }

    @Override // com.google.android.gms.maps.internal.zzl
    public final void onCameraChange(CameraPosition r2) {
        this.zzab.onCameraChange(r2);
    }
}
