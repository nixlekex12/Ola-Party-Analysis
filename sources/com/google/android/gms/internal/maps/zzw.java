package com.google.android.gms.internal.maps;

import android.os.IInterface;
import android.os.RemoteException;
import com.google.android.gms.dynamic.IObjectWrapper;
import com.google.android.gms.maps.model.LatLng;
import com.google.android.gms.maps.model.PatternItem;
import java.util.List;

/* JADX INFO: loaded from: classes3.dex */
public interface zzw extends IInterface {
    int getFillColor() throws RemoteException;

    List getHoles() throws RemoteException;

    String getId() throws RemoteException;

    List<LatLng> getPoints() throws RemoteException;

    int getStrokeColor() throws RemoteException;

    int getStrokeJointType() throws RemoteException;

    List<PatternItem> getStrokePattern() throws RemoteException;

    float getStrokeWidth() throws RemoteException;

    float getZIndex() throws RemoteException;

    boolean isClickable() throws RemoteException;

    boolean isGeodesic() throws RemoteException;

    boolean isVisible() throws RemoteException;

    void remove() throws RemoteException;

    void setClickable(boolean r1) throws RemoteException;

    void setFillColor(int r1) throws RemoteException;

    void setGeodesic(boolean r1) throws RemoteException;

    void setHoles(List r1) throws RemoteException;

    void setPoints(List<LatLng> r1) throws RemoteException;

    void setStrokeColor(int r1) throws RemoteException;

    void setStrokeJointType(int r1) throws RemoteException;

    void setStrokePattern(List<PatternItem> r1) throws RemoteException;

    void setStrokeWidth(float r1) throws RemoteException;

    void setVisible(boolean r1) throws RemoteException;

    void setZIndex(float r1) throws RemoteException;

    boolean zzb(zzw r1) throws RemoteException;

    void zze(IObjectWrapper r1) throws RemoteException;

    int zzj() throws RemoteException;

    IObjectWrapper zzk() throws RemoteException;
}
