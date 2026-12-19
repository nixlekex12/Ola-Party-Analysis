package com.google.android.gms.maps.internal;

import android.os.IInterface;
import android.os.RemoteException;
import com.google.android.gms.dynamic.IObjectWrapper;
import com.google.android.gms.maps.model.LatLng;
import com.google.android.gms.maps.model.StreetViewPanoramaCamera;
import com.google.android.gms.maps.model.StreetViewPanoramaLocation;
import com.google.android.gms.maps.model.StreetViewPanoramaOrientation;
import com.google.android.gms.maps.model.StreetViewSource;

/* JADX INFO: loaded from: classes3.dex */
public interface IStreetViewPanoramaDelegate extends IInterface {
    void animateTo(StreetViewPanoramaCamera r1, long r2) throws RemoteException;

    void enablePanning(boolean r1) throws RemoteException;

    void enableStreetNames(boolean r1) throws RemoteException;

    void enableUserNavigation(boolean r1) throws RemoteException;

    void enableZoom(boolean r1) throws RemoteException;

    StreetViewPanoramaCamera getPanoramaCamera() throws RemoteException;

    StreetViewPanoramaLocation getStreetViewPanoramaLocation() throws RemoteException;

    boolean isPanningGesturesEnabled() throws RemoteException;

    boolean isStreetNamesEnabled() throws RemoteException;

    boolean isUserNavigationEnabled() throws RemoteException;

    boolean isZoomGesturesEnabled() throws RemoteException;

    IObjectWrapper orientationToPoint(StreetViewPanoramaOrientation r1) throws RemoteException;

    StreetViewPanoramaOrientation pointToOrientation(IObjectWrapper r1) throws RemoteException;

    void setOnStreetViewPanoramaCameraChangeListener(zzbh r1) throws RemoteException;

    void setOnStreetViewPanoramaChangeListener(zzbj r1) throws RemoteException;

    void setOnStreetViewPanoramaClickListener(zzbl r1) throws RemoteException;

    void setOnStreetViewPanoramaLongClickListener(zzbn r1) throws RemoteException;

    void setPosition(LatLng r1) throws RemoteException;

    void setPositionWithID(String r1) throws RemoteException;

    void setPositionWithRadius(LatLng r1, int r2) throws RemoteException;

    void setPositionWithRadiusAndSource(LatLng r1, int r2, StreetViewSource r3) throws RemoteException;

    void setPositionWithSource(LatLng r1, StreetViewSource r2) throws RemoteException;
}
