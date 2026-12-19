package com.google.android.gms.maps.internal;

import android.os.IInterface;
import android.os.RemoteException;

/* JADX INFO: loaded from: classes3.dex */
public interface IUiSettingsDelegate extends IInterface {
    boolean isCompassEnabled() throws RemoteException;

    boolean isIndoorLevelPickerEnabled() throws RemoteException;

    boolean isMapToolbarEnabled() throws RemoteException;

    boolean isMyLocationButtonEnabled() throws RemoteException;

    boolean isRotateGesturesEnabled() throws RemoteException;

    boolean isScrollGesturesEnabled() throws RemoteException;

    boolean isScrollGesturesEnabledDuringRotateOrZoom() throws RemoteException;

    boolean isTiltGesturesEnabled() throws RemoteException;

    boolean isZoomControlsEnabled() throws RemoteException;

    boolean isZoomGesturesEnabled() throws RemoteException;

    void setAllGesturesEnabled(boolean r1) throws RemoteException;

    void setCompassEnabled(boolean r1) throws RemoteException;

    void setIndoorLevelPickerEnabled(boolean r1) throws RemoteException;

    void setMapToolbarEnabled(boolean r1) throws RemoteException;

    void setMyLocationButtonEnabled(boolean r1) throws RemoteException;

    void setRotateGesturesEnabled(boolean r1) throws RemoteException;

    void setScrollGesturesEnabled(boolean r1) throws RemoteException;

    void setScrollGesturesEnabledDuringRotateOrZoom(boolean r1) throws RemoteException;

    void setTiltGesturesEnabled(boolean r1) throws RemoteException;

    void setZoomControlsEnabled(boolean r1) throws RemoteException;

    void setZoomGesturesEnabled(boolean r1) throws RemoteException;
}
