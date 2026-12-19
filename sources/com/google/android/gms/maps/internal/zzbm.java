package com.google.android.gms.maps.internal;

import android.os.Parcel;
import android.os.RemoteException;
import com.google.android.gms.maps.model.StreetViewPanoramaOrientation;

/* JADX INFO: loaded from: classes3.dex */
public abstract class zzbm extends com.google.android.gms.internal.maps.zzb implements zzbl {
    public zzbm() {
        super("com.google.android.gms.maps.internal.IOnStreetViewPanoramaClickListener");
    }

    @Override // com.google.android.gms.internal.maps.zzb
    protected final boolean dispatchTransaction(int r1, Parcel r2, Parcel r3, int r4) throws RemoteException {
        if (r1 != 1) goto L6;
        onStreetViewPanoramaClick((StreetViewPanoramaOrientation) com.google.android.gms.internal.maps.zzc.zza(r2, StreetViewPanoramaOrientation.CREATOR));
        r3.writeNoException();
        return true;
    L6:
        return false;
    }
}
