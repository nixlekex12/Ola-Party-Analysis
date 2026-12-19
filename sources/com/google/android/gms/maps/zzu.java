package com.google.android.gms.maps;

/* JADX INFO: loaded from: classes3.dex */
final class zzu extends com.google.android.gms.maps.internal.zzu {
    private final /* synthetic */ GoogleMap.OnCameraMoveStartedListener zzac;

    zzu(GoogleMap r1, GoogleMap.OnCameraMoveStartedListener r2) {
        this.zzac = r2;
    }

    @Override // com.google.android.gms.maps.internal.zzt
    public final void onCameraMoveStarted(int r2) {
        this.zzac.onCameraMoveStarted(r2);
    }
}
