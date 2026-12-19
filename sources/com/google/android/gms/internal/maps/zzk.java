package com.google.android.gms.internal.maps;

import android.os.IInterface;
import android.os.RemoteException;
import com.google.android.gms.dynamic.IObjectWrapper;
import com.google.android.gms.maps.model.LatLng;
import com.google.android.gms.maps.model.LatLngBounds;

/* JADX INFO: loaded from: classes3.dex */
public interface zzk extends IInterface {
    float getBearing() throws RemoteException;

    LatLngBounds getBounds() throws RemoteException;

    float getHeight() throws RemoteException;

    String getId() throws RemoteException;

    LatLng getPosition() throws RemoteException;

    float getTransparency() throws RemoteException;

    float getWidth() throws RemoteException;

    float getZIndex() throws RemoteException;

    boolean isClickable() throws RemoteException;

    boolean isVisible() throws RemoteException;

    void remove() throws RemoteException;

    void setBearing(float r1) throws RemoteException;

    void setClickable(boolean r1) throws RemoteException;

    void setDimensions(float r1) throws RemoteException;

    void setPosition(LatLng r1) throws RemoteException;

    void setPositionFromBounds(LatLngBounds r1) throws RemoteException;

    void setTransparency(float r1) throws RemoteException;

    void setVisible(boolean r1) throws RemoteException;

    void setZIndex(float r1) throws RemoteException;

    void zza(float r1, float r2) throws RemoteException;

    boolean zzb(zzk r1) throws RemoteException;

    void zze(IObjectWrapper r1) throws RemoteException;

    void zzf(IObjectWrapper r1) throws RemoteException;

    int zzj() throws RemoteException;

    IObjectWrapper zzk() throws RemoteException;
}
