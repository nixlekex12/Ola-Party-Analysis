package com.google.android.gms.internal.maps;

import android.os.IInterface;
import android.os.RemoteException;
import com.google.android.gms.dynamic.IObjectWrapper;
import com.google.android.gms.maps.model.Cap;
import com.google.android.gms.maps.model.LatLng;
import com.google.android.gms.maps.model.PatternItem;
import java.util.List;

/* JADX INFO: loaded from: classes3.dex */
public interface zzz extends IInterface {
    int getColor() throws RemoteException;

    Cap getEndCap() throws RemoteException;

    String getId() throws RemoteException;

    int getJointType() throws RemoteException;

    List<PatternItem> getPattern() throws RemoteException;

    List<LatLng> getPoints() throws RemoteException;

    Cap getStartCap() throws RemoteException;

    float getWidth() throws RemoteException;

    float getZIndex() throws RemoteException;

    boolean isClickable() throws RemoteException;

    boolean isGeodesic() throws RemoteException;

    boolean isVisible() throws RemoteException;

    void remove() throws RemoteException;

    void setClickable(boolean r1) throws RemoteException;

    void setColor(int r1) throws RemoteException;

    void setEndCap(Cap r1) throws RemoteException;

    void setGeodesic(boolean r1) throws RemoteException;

    void setJointType(int r1) throws RemoteException;

    void setPattern(List<PatternItem> r1) throws RemoteException;

    void setPoints(List<LatLng> r1) throws RemoteException;

    void setStartCap(Cap r1) throws RemoteException;

    void setVisible(boolean r1) throws RemoteException;

    void setWidth(float r1) throws RemoteException;

    void setZIndex(float r1) throws RemoteException;

    boolean zzb(zzz r1) throws RemoteException;

    void zze(IObjectWrapper r1) throws RemoteException;

    int zzj() throws RemoteException;

    IObjectWrapper zzk() throws RemoteException;
}
