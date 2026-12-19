package com.google.android.gms.maps;

import android.os.RemoteException;
import com.google.android.gms.maps.internal.IStreetViewPanoramaDelegate;
import com.google.android.gms.maps.internal.zzbq;

/* JADX INFO: loaded from: classes3.dex */
final class zzal extends zzbq {
    private final /* synthetic */ OnStreetViewPanoramaReadyCallback zzbv;

    zzal(SupportStreetViewPanoramaFragment.zza r1, OnStreetViewPanoramaReadyCallback r2) {
        this.zzbv = r2;
    }

    @Override // com.google.android.gms.maps.internal.zzbp
    public final void zza(IStreetViewPanoramaDelegate r3) throws RemoteException {
        this.zzbv.onStreetViewPanoramaReady(new StreetViewPanorama(r3));
    }
}
