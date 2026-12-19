package com.google.android.gms.maps;

import com.google.android.gms.maps.model.Marker;

/* JADX INFO: loaded from: classes3.dex */
final class zze extends com.google.android.gms.maps.internal.zzag {
    private final /* synthetic */ GoogleMap.OnInfoWindowLongClickListener zzm;

    zze(GoogleMap r1, GoogleMap.OnInfoWindowLongClickListener r2) {
        this.zzm = r2;
    }

    @Override // com.google.android.gms.maps.internal.zzaf
    public final void zzf(com.google.android.gms.internal.maps.zzt r3) {
        this.zzm.onInfoWindowLongClick(new Marker(r3));
    }
}
