package com.google.android.gms.internal.ads;

import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;
import android.os.RemoteException;
import java.util.ArrayList;

/* JADX INFO: loaded from: classes3.dex */
public abstract class zzbnt extends zzbae implements zzbnu {
    public zzbnt() {
        super("com.google.android.gms.ads.internal.initialization.IInitializationCallback");
    }

    public static zzbnu zzc(IBinder r2) {
        if (r2 != null) goto L5;
        return null;
    L5:
        IInterface r0 = r2.queryLocalInterface("com.google.android.gms.ads.internal.initialization.IInitializationCallback");
        if ((r0 instanceof zzbnu) == false) goto L10;
        return (zzbnu) r0;
    L10:
        return new zzbns(r2);
    }

    @Override // com.google.android.gms.internal.ads.zzbae
    protected final boolean zzdF(int r1, Parcel r2, Parcel r3, int r4) throws RemoteException {
        if (r1 != 1) goto L6;
        ArrayList r5 = r2.createTypedArrayList(zzbnn.CREATOR);
        zzbaf.zzc(r2);
        zzb(r5);
        r3.writeNoException();
        return true;
    L6:
        return false;
    }
}
