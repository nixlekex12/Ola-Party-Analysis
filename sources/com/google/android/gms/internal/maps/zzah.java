package com.google.android.gms.internal.maps;

import android.os.IBinder;
import android.os.Parcel;
import android.os.RemoteException;
import com.google.android.gms.maps.model.Tile;

/* JADX INFO: loaded from: classes3.dex */
public final class zzah extends zza implements zzaf {
    zzah(IBinder r2) {
        super(r2, "com.google.android.gms.maps.model.internal.ITileProviderDelegate");
    }

    @Override // com.google.android.gms.internal.maps.zzaf
    public final Tile getTile(int r2, int r3, int r4) throws RemoteException {
        Parcel r0 = zza();
        r0.writeInt(r2);
        r0.writeInt(r3);
        r0.writeInt(r4);
        Parcel r5 = zza(1, r0);
        Tile r6 = (Tile) zzc.zza(r5, Tile.CREATOR);
        r5.recycle();
        return r6;
    }
}
