package com.google.android.gms.maps;

/* JADX INFO: loaded from: classes3.dex */
final class zzv extends com.google.android.gms.maps.internal.zzs {
    private final /* synthetic */ GoogleMap.OnCameraMoveListener zzad;

    zzv(GoogleMap r1, GoogleMap.OnCameraMoveListener r2) {
        this.zzad = r2;
    }

    @Override // com.google.android.gms.maps.internal.zzr
    public final void onCameraMove() {
        this.zzad.onCameraMove();
    }
}
