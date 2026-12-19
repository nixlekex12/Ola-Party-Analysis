package com.google.android.gms.maps.internal;

import android.os.IBinder;
import android.os.Parcel;
import android.os.RemoteException;
import com.google.android.gms.dynamic.IObjectWrapper;
import com.google.android.gms.maps.model.CameraPosition;
import com.google.android.gms.maps.model.LatLng;
import com.google.android.gms.maps.model.LatLngBounds;

/* JADX INFO: loaded from: classes3.dex */
public final class zzb extends com.google.android.gms.internal.maps.zza implements ICameraUpdateFactoryDelegate {
    zzb(IBinder r2) {
        super(r2, "com.google.android.gms.maps.internal.ICameraUpdateFactoryDelegate");
    }

    @Override // com.google.android.gms.maps.internal.ICameraUpdateFactoryDelegate
    public final IObjectWrapper newCameraPosition(CameraPosition r2) throws RemoteException {
        Parcel r0 = zza();
        com.google.android.gms.internal.maps.zzc.zza(r0, r2);
        Parcel r3 = zza(7, r0);
        IObjectWrapper r1 = IObjectWrapper.Stub.asInterface(r3.readStrongBinder());
        r3.recycle();
        return r1;
    }

    @Override // com.google.android.gms.maps.internal.ICameraUpdateFactoryDelegate
    public final IObjectWrapper newLatLng(LatLng r2) throws RemoteException {
        Parcel r0 = zza();
        com.google.android.gms.internal.maps.zzc.zza(r0, r2);
        Parcel r3 = zza(8, r0);
        IObjectWrapper r1 = IObjectWrapper.Stub.asInterface(r3.readStrongBinder());
        r3.recycle();
        return r1;
    }

    @Override // com.google.android.gms.maps.internal.ICameraUpdateFactoryDelegate
    public final IObjectWrapper newLatLngBounds(LatLngBounds r2, int r3) throws RemoteException {
        Parcel r0 = zza();
        com.google.android.gms.internal.maps.zzc.zza(r0, r2);
        r0.writeInt(r3);
        Parcel r4 = zza(10, r0);
        IObjectWrapper r5 = IObjectWrapper.Stub.asInterface(r4.readStrongBinder());
        r4.recycle();
        return r5;
    }

    @Override // com.google.android.gms.maps.internal.ICameraUpdateFactoryDelegate
    public final IObjectWrapper newLatLngBoundsWithSize(LatLngBounds r2, int r3, int r4, int r5) throws RemoteException {
        Parcel r0 = zza();
        com.google.android.gms.internal.maps.zzc.zza(r0, r2);
        r0.writeInt(r3);
        r0.writeInt(r4);
        r0.writeInt(r5);
        Parcel r6 = zza(11, r0);
        IObjectWrapper r7 = IObjectWrapper.Stub.asInterface(r6.readStrongBinder());
        r6.recycle();
        return r7;
    }

    @Override // com.google.android.gms.maps.internal.ICameraUpdateFactoryDelegate
    public final IObjectWrapper newLatLngZoom(LatLng r2, float r3) throws RemoteException {
        Parcel r0 = zza();
        com.google.android.gms.internal.maps.zzc.zza(r0, r2);
        r0.writeFloat(r3);
        Parcel r4 = zza(9, r0);
        IObjectWrapper r5 = IObjectWrapper.Stub.asInterface(r4.readStrongBinder());
        r4.recycle();
        return r5;
    }

    @Override // com.google.android.gms.maps.internal.ICameraUpdateFactoryDelegate
    public final IObjectWrapper scrollBy(float r2, float r3) throws RemoteException {
        Parcel r0 = zza();
        r0.writeFloat(r2);
        r0.writeFloat(r3);
        Parcel r4 = zza(3, r0);
        IObjectWrapper r5 = IObjectWrapper.Stub.asInterface(r4.readStrongBinder());
        r4.recycle();
        return r5;
    }

    @Override // com.google.android.gms.maps.internal.ICameraUpdateFactoryDelegate
    public final IObjectWrapper zoomBy(float r2) throws RemoteException {
        Parcel r0 = zza();
        r0.writeFloat(r2);
        Parcel r3 = zza(5, r0);
        IObjectWrapper r1 = IObjectWrapper.Stub.asInterface(r3.readStrongBinder());
        r3.recycle();
        return r1;
    }

    @Override // com.google.android.gms.maps.internal.ICameraUpdateFactoryDelegate
    public final IObjectWrapper zoomByWithFocus(float r2, int r3, int r4) throws RemoteException {
        Parcel r0 = zza();
        r0.writeFloat(r2);
        r0.writeInt(r3);
        r0.writeInt(r4);
        Parcel r5 = zza(6, r0);
        IObjectWrapper r6 = IObjectWrapper.Stub.asInterface(r5.readStrongBinder());
        r5.recycle();
        return r6;
    }

    @Override // com.google.android.gms.maps.internal.ICameraUpdateFactoryDelegate
    public final IObjectWrapper zoomIn() throws RemoteException {
        Parcel r0 = zza(1, zza());
        IObjectWrapper r1 = IObjectWrapper.Stub.asInterface(r0.readStrongBinder());
        r0.recycle();
        return r1;
    }

    @Override // com.google.android.gms.maps.internal.ICameraUpdateFactoryDelegate
    public final IObjectWrapper zoomOut() throws RemoteException {
        Parcel r0 = zza(2, zza());
        IObjectWrapper r1 = IObjectWrapper.Stub.asInterface(r0.readStrongBinder());
        r0.recycle();
        return r1;
    }

    @Override // com.google.android.gms.maps.internal.ICameraUpdateFactoryDelegate
    public final IObjectWrapper zoomTo(float r2) throws RemoteException {
        Parcel r0 = zza();
        r0.writeFloat(r2);
        Parcel r3 = zza(4, r0);
        IObjectWrapper r1 = IObjectWrapper.Stub.asInterface(r3.readStrongBinder());
        r3.recycle();
        return r1;
    }
}
