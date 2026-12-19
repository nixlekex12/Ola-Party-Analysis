package com.google.android.gms.maps;

/* JADX INFO: loaded from: classes3.dex */
final class zzw extends com.google.android.gms.maps.internal.zzq {
    private final /* synthetic */ GoogleMap.OnCameraMoveCanceledListener zzae;

    zzw(GoogleMap r1, GoogleMap.OnCameraMoveCanceledListener r2) {
        this.zzae = r2;
    }

    @Override // com.google.android.gms.maps.internal.zzp
    public final void onCameraMoveCanceled() {
        this.zzae.onCameraMoveCanceled();
    }
}
