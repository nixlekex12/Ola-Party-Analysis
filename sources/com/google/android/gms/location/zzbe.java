package com.google.android.gms.location;

import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;
import android.os.RemoteException;

/* JADX INFO: loaded from: classes3.dex */
public class zzbe extends com.google.android.gms.internal.location.zzb implements zzbf {
    public static zzbf zzb(IBinder r2) {
        IInterface r0 = r2.queryLocalInterface("com.google.android.gms.location.IDeviceOrientationListener");
        if ((r0 instanceof zzbf) == false) goto L7;
        return (zzbf) r0;
    L7:
        return new zzbd(r2);
    }

    @Override // com.google.android.gms.internal.location.zzb
    protected final boolean zza(int r1, Parcel r2, Parcel r3, int r4) throws RemoteException {
        throw null;
    }
}
