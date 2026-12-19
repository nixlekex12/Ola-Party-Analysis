package com.google.android.gms.internal.maps;

import android.os.IInterface;
import android.os.RemoteException;
import com.google.android.gms.dynamic.IObjectWrapper;
import com.google.android.gms.maps.model.LatLng;
import com.google.android.gms.maps.model.PatternItem;
import java.util.List;

/* JADX INFO: loaded from: classes3.dex */
public interface zzh extends IInterface {
    LatLng getCenter() throws RemoteException;

    int getFillColor() throws RemoteException;

    String getId() throws RemoteException;

    double getRadius() throws RemoteException;

    int getStrokeColor() throws RemoteException;

    List<PatternItem> getStrokePattern() throws RemoteException;

    float getStrokeWidth() throws RemoteException;

    float getZIndex() throws RemoteException;

    boolean isClickable() throws RemoteException;

    boolean isVisible() throws RemoteException;

    void remove() throws RemoteException;

    void setCenter(LatLng r1) throws RemoteException;

    void setClickable(boolean r1) throws RemoteException;

    void setFillColor(int r1) throws RemoteException;

    void setRadius(double r1) throws RemoteException;

    void setStrokeColor(int r1) throws RemoteException;

    void setStrokePattern(List<PatternItem> r1) throws RemoteException;

    void setStrokeWidth(float r1) throws RemoteException;

    void setVisible(boolean r1) throws RemoteException;

    void setZIndex(float r1) throws RemoteException;

    boolean zzb(zzh r1) throws RemoteException;

    void zze(IObjectWrapper r1) throws RemoteException;

    int zzj() throws RemoteException;

    IObjectWrapper zzk() throws RemoteException;
}
