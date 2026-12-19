package com.google.android.gms.maps;

import android.location.Location;
import android.os.RemoteException;
import androidx.annotation.NonNull;
import com.google.android.gms.maps.internal.zzba;

/* JADX INFO: loaded from: classes3.dex */
final class zzj extends zzba {
    private final /* synthetic */ GoogleMap.OnMyLocationClickListener zzr;

    zzj(GoogleMap r1, GoogleMap.OnMyLocationClickListener r2) {
        this.zzr = r2;
    }

    @Override // com.google.android.gms.maps.internal.zzaz
    public final void onMyLocationClick(@NonNull Location r2) throws RemoteException {
        this.zzr.onMyLocationClick(r2);
    }
}
