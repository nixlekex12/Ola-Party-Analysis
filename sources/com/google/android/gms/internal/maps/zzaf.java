package com.google.android.gms.internal.maps;

import android.os.IInterface;
import android.os.RemoteException;
import com.google.android.gms.maps.model.Tile;

/* JADX INFO: loaded from: classes3.dex */
public interface zzaf extends IInterface {
    Tile getTile(int r1, int r2, int r3) throws RemoteException;
}
