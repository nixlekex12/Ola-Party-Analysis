package com.google.android.gms.internal.maps;

import android.os.IInterface;
import android.os.RemoteException;
import com.google.android.gms.dynamic.IObjectWrapper;
import com.google.android.gms.maps.model.LatLng;

/* JADX INFO: loaded from: classes3.dex */
public interface zzt extends IInterface {
    float getAlpha() throws RemoteException;

    String getId() throws RemoteException;

    LatLng getPosition() throws RemoteException;

    float getRotation() throws RemoteException;

    String getSnippet() throws RemoteException;

    String getTitle() throws RemoteException;

    float getZIndex() throws RemoteException;

    void hideInfoWindow() throws RemoteException;

    boolean isDraggable() throws RemoteException;

    boolean isFlat() throws RemoteException;

    boolean isInfoWindowShown() throws RemoteException;

    boolean isVisible() throws RemoteException;

    void remove() throws RemoteException;

    void setAlpha(float r1) throws RemoteException;

    void setAnchor(float r1, float r2) throws RemoteException;

    void setDraggable(boolean r1) throws RemoteException;

    void setFlat(boolean r1) throws RemoteException;

    void setInfoWindowAnchor(float r1, float r2) throws RemoteException;

    void setPosition(LatLng r1) throws RemoteException;

    void setRotation(float r1) throws RemoteException;

    void setSnippet(String r1) throws RemoteException;

    void setTitle(String r1) throws RemoteException;

    void setVisible(boolean r1) throws RemoteException;

    void setZIndex(float r1) throws RemoteException;

    void showInfoWindow() throws RemoteException;

    void zze(IObjectWrapper r1) throws RemoteException;

    void zzg(IObjectWrapper r1) throws RemoteException;

    int zzj() throws RemoteException;

    boolean zzj(zzt r1) throws RemoteException;

    IObjectWrapper zzk() throws RemoteException;
}
