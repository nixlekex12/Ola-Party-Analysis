package com.google.android.gms.maps;

import android.os.RemoteException;
import com.google.android.gms.maps.internal.IGoogleMapDelegate;
import com.google.android.gms.maps.internal.zzaq;

/* JADX INFO: loaded from: classes3.dex */
final class zzak extends zzaq {
    private final /* synthetic */ OnMapReadyCallback zzbc;

    zzak(SupportMapFragment.zza r1, OnMapReadyCallback r2) {
        this.zzbc = r2;
    }

    @Override // com.google.android.gms.maps.internal.zzap
    public final void zza(IGoogleMapDelegate r3) throws RemoteException {
        this.zzbc.onMapReady(new GoogleMap(r3));
    }
}
