package com.google.android.gms.maps;

import android.os.RemoteException;
import com.google.android.gms.maps.internal.zzbc;
import com.google.android.gms.maps.model.PointOfInterest;

/* JADX INFO: loaded from: classes3.dex */
final class zzs extends zzbc {
    private final /* synthetic */ GoogleMap.OnPoiClickListener zzaa;

    zzs(GoogleMap r1, GoogleMap.OnPoiClickListener r2) {
        this.zzaa = r2;
    }

    @Override // com.google.android.gms.maps.internal.zzbb
    public final void zza(PointOfInterest r2) throws RemoteException {
        this.zzaa.onPoiClick(r2);
    }
}
