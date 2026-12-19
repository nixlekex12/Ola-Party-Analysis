package com.google.android.gms.maps.internal;

import android.os.IInterface;
import android.os.RemoteException;
import com.google.android.gms.dynamic.IObjectWrapper;
import com.google.android.gms.maps.model.CameraPosition;
import com.google.android.gms.maps.model.LatLng;
import com.google.android.gms.maps.model.LatLngBounds;

/* JADX INFO: loaded from: classes3.dex */
public interface ICameraUpdateFactoryDelegate extends IInterface {
    IObjectWrapper newCameraPosition(CameraPosition r1) throws RemoteException;

    IObjectWrapper newLatLng(LatLng r1) throws RemoteException;

    IObjectWrapper newLatLngBounds(LatLngBounds r1, int r2) throws RemoteException;

    IObjectWrapper newLatLngBoundsWithSize(LatLngBounds r1, int r2, int r3, int r4) throws RemoteException;

    IObjectWrapper newLatLngZoom(LatLng r1, float r2) throws RemoteException;

    IObjectWrapper scrollBy(float r1, float r2) throws RemoteException;

    IObjectWrapper zoomBy(float r1) throws RemoteException;

    IObjectWrapper zoomByWithFocus(float r1, int r2, int r3) throws RemoteException;

    IObjectWrapper zoomIn() throws RemoteException;

    IObjectWrapper zoomOut() throws RemoteException;

    IObjectWrapper zoomTo(float r1) throws RemoteException;
}
