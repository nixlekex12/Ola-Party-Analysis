package com.google.android.gms.maps;

import com.google.android.gms.maps.model.Marker;

/* JADX INFO: loaded from: classes3.dex */
final class zzd extends com.google.android.gms.maps.internal.zzac {
    private final /* synthetic */ GoogleMap.OnInfoWindowClickListener zzl;

    zzd(GoogleMap r1, GoogleMap.OnInfoWindowClickListener r2) {
        this.zzl = r2;
    }

    @Override // com.google.android.gms.maps.internal.zzab
    public final void zze(com.google.android.gms.internal.maps.zzt r3) {
        this.zzl.onInfoWindowClick(new Marker(r3));
    }
}
