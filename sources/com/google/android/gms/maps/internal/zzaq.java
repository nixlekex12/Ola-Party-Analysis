package com.google.android.gms.maps.internal;

import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;
import android.os.RemoteException;

/* JADX INFO: loaded from: classes3.dex */
public abstract class zzaq extends com.google.android.gms.internal.maps.zzb implements zzap {
    public zzaq() {
        super("com.google.android.gms.maps.internal.IOnMapReadyCallback");
    }

    @Override // com.google.android.gms.internal.maps.zzb
    protected final boolean dispatchTransaction(int r2, Parcel r3, Parcel r4, int r5) throws RemoteException {
        if (r2 != 1) goto L13;
        IBinder r6 = r3.readStrongBinder();
        if (r6 != null) goto L7;
        IGoogleMapDelegate r7 = null;
    L11:
        zza(r7);
        r4.writeNoException();
        return true;
    L7:
        IInterface r8 = r6.queryLocalInterface("com.google.android.gms.maps.internal.IGoogleMapDelegate");
        if ((r8 instanceof IGoogleMapDelegate) == false) goto L10;
        r7 = (IGoogleMapDelegate) r8;
        goto L11
    L10:
        r7 = new zzg(r6);
        goto L11
    L13:
        return false;
    }
}
