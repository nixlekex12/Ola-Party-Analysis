package com.google.android.gms.maps.internal;

import android.os.Bundle;
import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;
import android.os.RemoteException;
import com.google.android.gms.dynamic.IObjectWrapper;
import com.google.android.gms.maps.GoogleMapOptions;

/* JADX INFO: loaded from: classes3.dex */
public final class zzj extends com.google.android.gms.internal.maps.zza implements IMapFragmentDelegate {
    zzj(IBinder r2) {
        super(r2, "com.google.android.gms.maps.internal.IMapFragmentDelegate");
    }

    @Override // com.google.android.gms.maps.internal.IMapFragmentDelegate
    public final IGoogleMapDelegate getMap() throws RemoteException {
        Parcel r0 = zza(1, zza());
        IBinder r1 = r0.readStrongBinder();
        if (r1 != null) goto L5;
        IGoogleMapDelegate r2 = null;
    L9:
        r0.recycle();
        return r2;
    L5:
        IInterface r3 = r1.queryLocalInterface("com.google.android.gms.maps.internal.IGoogleMapDelegate");
        if ((r3 instanceof IGoogleMapDelegate) == false) goto L8;
        r2 = (IGoogleMapDelegate) r3;
        goto L9
    L8:
        r2 = new zzg(r1);
        goto L9
    }

    @Override // com.google.android.gms.maps.internal.IMapFragmentDelegate
    public final void getMapAsync(zzap r2) throws RemoteException {
        Parcel r0 = zza();
        com.google.android.gms.internal.maps.zzc.zza(r0, r2);
        zzb(12, r0);
    }

    @Override // com.google.android.gms.maps.internal.IMapFragmentDelegate
    public final boolean isReady() throws RemoteException {
        Parcel r0 = zza(11, zza());
        boolean r1 = com.google.android.gms.internal.maps.zzc.zza(r0);
        r0.recycle();
        return r1;
    }

    @Override // com.google.android.gms.maps.internal.IMapFragmentDelegate
    public final void onCreate(Bundle r2) throws RemoteException {
        Parcel r0 = zza();
        com.google.android.gms.internal.maps.zzc.zza(r0, r2);
        zzb(3, r0);
    }

    @Override // com.google.android.gms.maps.internal.IMapFragmentDelegate
    public final IObjectWrapper onCreateView(IObjectWrapper r2, IObjectWrapper r3, Bundle r4) throws RemoteException {
        Parcel r0 = zza();
        com.google.android.gms.internal.maps.zzc.zza(r0, r2);
        com.google.android.gms.internal.maps.zzc.zza(r0, r3);
        com.google.android.gms.internal.maps.zzc.zza(r0, r4);
        Parcel r5 = zza(4, r0);
        IObjectWrapper r6 = IObjectWrapper.Stub.asInterface(r5.readStrongBinder());
        r5.recycle();
        return r6;
    }

    @Override // com.google.android.gms.maps.internal.IMapFragmentDelegate
    public final void onDestroy() throws RemoteException {
        zzb(8, zza());
    }

    @Override // com.google.android.gms.maps.internal.IMapFragmentDelegate
    public final void onDestroyView() throws RemoteException {
        zzb(7, zza());
    }

    @Override // com.google.android.gms.maps.internal.IMapFragmentDelegate
    public final void onEnterAmbient(Bundle r2) throws RemoteException {
        Parcel r0 = zza();
        com.google.android.gms.internal.maps.zzc.zza(r0, r2);
        zzb(13, r0);
    }

    @Override // com.google.android.gms.maps.internal.IMapFragmentDelegate
    public final void onExitAmbient() throws RemoteException {
        zzb(14, zza());
    }

    @Override // com.google.android.gms.maps.internal.IMapFragmentDelegate
    public final void onInflate(IObjectWrapper r2, GoogleMapOptions r3, Bundle r4) throws RemoteException {
        Parcel r0 = zza();
        com.google.android.gms.internal.maps.zzc.zza(r0, r2);
        com.google.android.gms.internal.maps.zzc.zza(r0, r3);
        com.google.android.gms.internal.maps.zzc.zza(r0, r4);
        zzb(2, r0);
    }

    @Override // com.google.android.gms.maps.internal.IMapFragmentDelegate
    public final void onLowMemory() throws RemoteException {
        zzb(9, zza());
    }

    @Override // com.google.android.gms.maps.internal.IMapFragmentDelegate
    public final void onPause() throws RemoteException {
        zzb(6, zza());
    }

    @Override // com.google.android.gms.maps.internal.IMapFragmentDelegate
    public final void onResume() throws RemoteException {
        zzb(5, zza());
    }

    @Override // com.google.android.gms.maps.internal.IMapFragmentDelegate
    public final void onSaveInstanceState(Bundle r3) throws RemoteException {
        Parcel r0 = zza();
        com.google.android.gms.internal.maps.zzc.zza(r0, r3);
        Parcel r1 = zza(10, r0);
        if (r1.readInt() == 0) goto L5;
        r3.readFromParcel(r1);
    L5:
        r1.recycle();
    }

    @Override // com.google.android.gms.maps.internal.IMapFragmentDelegate
    public final void onStart() throws RemoteException {
        zzb(15, zza());
    }

    @Override // com.google.android.gms.maps.internal.IMapFragmentDelegate
    public final void onStop() throws RemoteException {
        zzb(16, zza());
    }
}
