package com.google.android.gms.maps.internal;

import android.os.IInterface;
import android.os.RemoteException;
import com.google.android.gms.maps.model.CameraPosition;

/* JADX INFO: loaded from: classes3.dex */
public interface zzl extends IInterface {
    void onCameraChange(CameraPosition r1) throws RemoteException;
}
