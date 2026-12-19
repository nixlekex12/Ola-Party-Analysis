package com.google.android.gms.maps.internal;

import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;
import android.os.RemoteException;

/* JADX INFO: loaded from: classes3.dex */
public abstract class zzbq extends com.google.android.gms.internal.maps.zzb implements zzbp {
    public zzbq() {
        super("com.google.android.gms.maps.internal.IOnStreetViewPanoramaReadyCallback");
    }

    @Override // com.google.android.gms.internal.maps.zzb
    protected final boolean dispatchTransaction(int r2, Parcel r3, Parcel r4, int r5) throws RemoteException {
        if (r2 != 1) goto L13;
        IBinder r6 = r3.readStrongBinder();
        if (r6 != null) goto L7;
        IStreetViewPanoramaDelegate r7 = null;
    L11:
        zza(r7);
        r4.writeNoException();
        return true;
    L7:
        IInterface r8 = r6.queryLocalInterface("com.google.android.gms.maps.internal.IStreetViewPanoramaDelegate");
        if ((r8 instanceof IStreetViewPanoramaDelegate) == false) goto L10;
        r7 = (IStreetViewPanoramaDelegate) r8;
        goto L11
    L10:
        r7 = new zzbu(r6);
        goto L11
    L13:
        return false;
    }
}
