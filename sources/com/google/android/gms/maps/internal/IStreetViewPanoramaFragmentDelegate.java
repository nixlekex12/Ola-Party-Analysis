package com.google.android.gms.maps.internal;

import android.os.Bundle;
import android.os.IInterface;
import android.os.RemoteException;
import com.google.android.gms.dynamic.IObjectWrapper;
import com.google.android.gms.maps.StreetViewPanoramaOptions;

/* JADX INFO: loaded from: classes3.dex */
public interface IStreetViewPanoramaFragmentDelegate extends IInterface {
    IStreetViewPanoramaDelegate getStreetViewPanorama() throws RemoteException;

    void getStreetViewPanoramaAsync(zzbp r1) throws RemoteException;

    boolean isReady() throws RemoteException;

    void onCreate(Bundle r1) throws RemoteException;

    IObjectWrapper onCreateView(IObjectWrapper r1, IObjectWrapper r2, Bundle r3) throws RemoteException;

    void onDestroy() throws RemoteException;

    void onDestroyView() throws RemoteException;

    void onInflate(IObjectWrapper r1, StreetViewPanoramaOptions r2, Bundle r3) throws RemoteException;

    void onLowMemory() throws RemoteException;

    void onPause() throws RemoteException;

    void onResume() throws RemoteException;

    void onSaveInstanceState(Bundle r1) throws RemoteException;

    void onStart() throws RemoteException;

    void onStop() throws RemoteException;
}
