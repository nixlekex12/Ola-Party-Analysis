package com.google.android.gms.maps;

import com.google.android.gms.dynamic.IObjectWrapper;
import com.google.android.gms.dynamic.ObjectWrapper;
import com.google.android.gms.maps.model.Marker;

/* JADX INFO: loaded from: classes3.dex */
final class zzg extends com.google.android.gms.maps.internal.zzi {
    private final /* synthetic */ GoogleMap.InfoWindowAdapter zzo;

    zzg(GoogleMap r1, GoogleMap.InfoWindowAdapter r2) {
        this.zzo = r2;
    }

    @Override // com.google.android.gms.maps.internal.zzh
    public final IObjectWrapper zzh(com.google.android.gms.internal.maps.zzt r3) {
        return ObjectWrapper.wrap(this.zzo.getInfoWindow(new Marker(r3)));
    }

    @Override // com.google.android.gms.maps.internal.zzh
    public final IObjectWrapper zzi(com.google.android.gms.internal.maps.zzt r3) {
        return ObjectWrapper.wrap(this.zzo.getInfoContents(new Marker(r3)));
    }
}
