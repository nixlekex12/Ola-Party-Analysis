package com.google.android.gms.maps;

import android.location.Location;
import com.google.android.gms.dynamic.IObjectWrapper;
import com.google.android.gms.dynamic.ObjectWrapper;
import com.google.android.gms.maps.internal.zzay;

/* JADX INFO: loaded from: classes3.dex */
final class zzh extends zzay {
    private final /* synthetic */ GoogleMap.OnMyLocationChangeListener zzp;

    zzh(GoogleMap r1, GoogleMap.OnMyLocationChangeListener r2) {
        this.zzp = r2;
    }

    @Override // com.google.android.gms.maps.internal.zzax
    public final void zza(IObjectWrapper r2) {
        this.zzp.onMyLocationChange((Location) ObjectWrapper.unwrap(r2));
    }
}
