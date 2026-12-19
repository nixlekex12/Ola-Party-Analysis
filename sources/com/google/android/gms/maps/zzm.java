package com.google.android.gms.maps;

import android.location.Location;
import android.os.RemoteException;
import com.google.android.gms.maps.model.RuntimeRemoteException;

/* JADX INFO: loaded from: classes3.dex */
final class zzm implements LocationSource.OnLocationChangedListener {
    private final /* synthetic */ com.google.android.gms.maps.internal.zzah zzu;

    zzm(zzl r1, com.google.android.gms.maps.internal.zzah r2) {
        this.zzu = r2;
    }

    @Override // com.google.android.gms.maps.LocationSource.OnLocationChangedListener
    public final void onLocationChanged(Location r2) {
        this.zzu.zza(r2);     // Catch: RemoteException -> L4
        return;
    L4:
        e = move-exception;
        throw new RuntimeRemoteException(e);
    }
}
