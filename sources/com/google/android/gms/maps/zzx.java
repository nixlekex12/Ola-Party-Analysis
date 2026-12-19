package com.google.android.gms.maps;

/* JADX INFO: loaded from: classes3.dex */
final class zzx extends com.google.android.gms.maps.internal.zzo {
    private final /* synthetic */ GoogleMap.OnCameraIdleListener zzaf;

    zzx(GoogleMap r1, GoogleMap.OnCameraIdleListener r2) {
        this.zzaf = r2;
    }

    @Override // com.google.android.gms.maps.internal.zzn
    public final void onCameraIdle() {
        this.zzaf.onCameraIdle();
    }
}
