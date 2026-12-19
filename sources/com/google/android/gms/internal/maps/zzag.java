package com.google.android.gms.internal.maps;

import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;
import android.os.RemoteException;
import com.google.android.gms.maps.model.Tile;

/* JADX INFO: loaded from: classes3.dex */
public abstract class zzag extends zzb implements zzaf {
    public zzag() {
        super("com.google.android.gms.maps.model.internal.ITileProviderDelegate");
    }

    public static zzaf zzk(IBinder r2) {
        if (r2 != null) goto L5;
        return null;
    L5:
        IInterface r0 = r2.queryLocalInterface("com.google.android.gms.maps.model.internal.ITileProviderDelegate");
        if ((r0 instanceof zzaf) == false) goto L10;
        return (zzaf) r0;
    L10:
        return new zzah(r2);
    }

    @Override // com.google.android.gms.internal.maps.zzb
    protected final boolean dispatchTransaction(int r2, Parcel r3, Parcel r4, int r5) throws RemoteException {
        if (r2 != 1) goto L6;
        Tile r6 = getTile(r3.readInt(), r3.readInt(), r3.readInt());
        r4.writeNoException();
        zzc.zzb(r4, r6);
        return true;
    L6:
        return false;
    }
}
