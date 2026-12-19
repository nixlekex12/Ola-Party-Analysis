package com.google.android.gms.maps;

import com.google.android.gms.maps.model.GroundOverlay;

/* JADX INFO: loaded from: classes3.dex */
final class zzn extends com.google.android.gms.maps.internal.zzy {
    private final /* synthetic */ GoogleMap.OnGroundOverlayClickListener zzv;

    zzn(GoogleMap r1, GoogleMap.OnGroundOverlayClickListener r2) {
        this.zzv = r2;
    }

    @Override // com.google.android.gms.maps.internal.zzx
    public final void zza(com.google.android.gms.internal.maps.zzk r3) {
        this.zzv.onGroundOverlayClick(new GroundOverlay(r3));
    }
}
