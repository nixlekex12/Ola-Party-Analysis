package com.google.android.gms.maps.internal;

import android.os.IInterface;
import android.os.RemoteException;
import com.google.android.gms.dynamic.IObjectWrapper;
import com.google.android.gms.maps.GoogleMapOptions;
import com.google.android.gms.maps.StreetViewPanoramaOptions;

/* JADX INFO: loaded from: classes3.dex */
public interface zze extends IInterface {
    IMapViewDelegate zza(IObjectWrapper r1, GoogleMapOptions r2) throws RemoteException;

    IStreetViewPanoramaViewDelegate zza(IObjectWrapper r1, StreetViewPanoramaOptions r2) throws RemoteException;

    void zza(IObjectWrapper r1, int r2) throws RemoteException;

    IMapFragmentDelegate zzc(IObjectWrapper r1) throws RemoteException;

    IStreetViewPanoramaFragmentDelegate zzd(IObjectWrapper r1) throws RemoteException;

    ICameraUpdateFactoryDelegate zze() throws RemoteException;

    com.google.android.gms.internal.maps.zze zzf() throws RemoteException;
}
