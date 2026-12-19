package com.google.android.gms.maps.internal;

import android.os.IBinder;
import android.os.Parcel;
import android.os.RemoteException;
import com.google.android.gms.dynamic.IObjectWrapper;
import com.google.android.gms.maps.model.LatLng;
import com.google.android.gms.maps.model.VisibleRegion;

/* JADX INFO: loaded from: classes3.dex */
public final class zzbr extends com.google.android.gms.internal.maps.zza implements IProjectionDelegate {
    zzbr(IBinder r2) {
        super(r2, "com.google.android.gms.maps.internal.IProjectionDelegate");
    }

    @Override // com.google.android.gms.maps.internal.IProjectionDelegate
    public final LatLng fromScreenLocation(IObjectWrapper r2) throws RemoteException {
        Parcel r0 = zza();
        com.google.android.gms.internal.maps.zzc.zza(r0, r2);
        Parcel r3 = zza(1, r0);
        LatLng r1 = (LatLng) com.google.android.gms.internal.maps.zzc.zza(r3, LatLng.CREATOR);
        r3.recycle();
        return r1;
    }

    @Override // com.google.android.gms.maps.internal.IProjectionDelegate
    public final VisibleRegion getVisibleRegion() throws RemoteException {
        Parcel r0 = zza(3, zza());
        VisibleRegion r1 = (VisibleRegion) com.google.android.gms.internal.maps.zzc.zza(r0, VisibleRegion.CREATOR);
        r0.recycle();
        return r1;
    }

    @Override // com.google.android.gms.maps.internal.IProjectionDelegate
    public final IObjectWrapper toScreenLocation(LatLng r2) throws RemoteException {
        Parcel r0 = zza();
        com.google.android.gms.internal.maps.zzc.zza(r0, r2);
        Parcel r3 = zza(2, r0);
        IObjectWrapper r1 = IObjectWrapper.Stub.asInterface(r3.readStrongBinder());
        r3.recycle();
        return r1;
    }
}
