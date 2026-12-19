package com.google.android.gms.maps.internal;

import android.os.Bundle;
import android.os.IInterface;
import android.os.RemoteException;
import com.google.android.gms.dynamic.IObjectWrapper;
import com.google.android.gms.maps.GoogleMapOptions;

/* JADX INFO: loaded from: classes3.dex */
public interface IMapFragmentDelegate extends IInterface {
    IGoogleMapDelegate getMap() throws RemoteException;

    void getMapAsync(zzap r1) throws RemoteException;

    boolean isReady() throws RemoteException;

    void onCreate(Bundle r1) throws RemoteException;

    IObjectWrapper onCreateView(IObjectWrapper r1, IObjectWrapper r2, Bundle r3) throws RemoteException;

    void onDestroy() throws RemoteException;

    void onDestroyView() throws RemoteException;

    void onEnterAmbient(Bundle r1) throws RemoteException;

    void onExitAmbient() throws RemoteException;

    void onInflate(IObjectWrapper r1, GoogleMapOptions r2, Bundle r3) throws RemoteException;

    void onLowMemory() throws RemoteException;

    void onPause() throws RemoteException;

    void onResume() throws RemoteException;

    void onSaveInstanceState(Bundle r1) throws RemoteException;

    void onStart() throws RemoteException;

    void onStop() throws RemoteException;
}
