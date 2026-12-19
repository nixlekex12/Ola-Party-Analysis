package com.google.android.gms.maps.internal;

import android.os.Bundle;
import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;
import android.os.RemoteException;
import com.google.android.gms.dynamic.IObjectWrapper;

/* JADX INFO: loaded from: classes3.dex */
public final class zzbw extends com.google.android.gms.internal.maps.zza implements IStreetViewPanoramaViewDelegate {
    zzbw(IBinder r2) {
        super(r2, "com.google.android.gms.maps.internal.IStreetViewPanoramaViewDelegate");
    }

    @Override // com.google.android.gms.maps.internal.IStreetViewPanoramaViewDelegate
    public final IStreetViewPanoramaDelegate getStreetViewPanorama() throws RemoteException {
        Parcel r0 = zza(1, zza());
        IBinder r1 = r0.readStrongBinder();
        if (r1 != null) goto L5;
        IStreetViewPanoramaDelegate r2 = null;
    L9:
        r0.recycle();
        return r2;
    L5:
        IInterface r3 = r1.queryLocalInterface("com.google.android.gms.maps.internal.IStreetViewPanoramaDelegate");
        if ((r3 instanceof IStreetViewPanoramaDelegate) == false) goto L8;
        r2 = (IStreetViewPanoramaDelegate) r3;
        goto L9
    L8:
        r2 = new zzbu(r1);
        goto L9
    }

    @Override // com.google.android.gms.maps.internal.IStreetViewPanoramaViewDelegate
    public final void getStreetViewPanoramaAsync(zzbp r2) throws RemoteException {
        Parcel r0 = zza();
        com.google.android.gms.internal.maps.zzc.zza(r0, r2);
        zzb(9, r0);
    }

    @Override // com.google.android.gms.maps.internal.IStreetViewPanoramaViewDelegate
    public final IObjectWrapper getView() throws RemoteException {
        Parcel r0 = zza(8, zza());
        IObjectWrapper r1 = IObjectWrapper.Stub.asInterface(r0.readStrongBinder());
        r0.recycle();
        return r1;
    }

    @Override // com.google.android.gms.maps.internal.IStreetViewPanoramaViewDelegate
    public final void onCreate(Bundle r2) throws RemoteException {
        Parcel r0 = zza();
        com.google.android.gms.internal.maps.zzc.zza(r0, r2);
        zzb(2, r0);
    }

    @Override // com.google.android.gms.maps.internal.IStreetViewPanoramaViewDelegate
    public final void onDestroy() throws RemoteException {
        zzb(5, zza());
    }

    @Override // com.google.android.gms.maps.internal.IStreetViewPanoramaViewDelegate
    public final void onLowMemory() throws RemoteException {
        zzb(6, zza());
    }

    @Override // com.google.android.gms.maps.internal.IStreetViewPanoramaViewDelegate
    public final void onPause() throws RemoteException {
        zzb(4, zza());
    }

    @Override // com.google.android.gms.maps.internal.IStreetViewPanoramaViewDelegate
    public final void onResume() throws RemoteException {
        zzb(3, zza());
    }

    @Override // com.google.android.gms.maps.internal.IStreetViewPanoramaViewDelegate
    public final void onSaveInstanceState(Bundle r3) throws RemoteException {
        Parcel r0 = zza();
        com.google.android.gms.internal.maps.zzc.zza(r0, r3);
        Parcel r1 = zza(7, r0);
        if (r1.readInt() == 0) goto L5;
        r3.readFromParcel(r1);
    L5:
        r1.recycle();
    }

    @Override // com.google.android.gms.maps.internal.IStreetViewPanoramaViewDelegate
    public final void onStart() throws RemoteException {
        zzb(10, zza());
    }

    @Override // com.google.android.gms.maps.internal.IStreetViewPanoramaViewDelegate
    public final void onStop() throws RemoteException {
        zzb(11, zza());
    }
}
