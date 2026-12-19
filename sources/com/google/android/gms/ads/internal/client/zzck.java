package com.google.android.gms.ads.internal.client;

import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;
import android.os.RemoteException;
import com.google.android.gms.internal.ads.zzbae;
import com.google.android.gms.internal.ads.zzbaf;
import com.google.android.gms.internal.ads.zzbrf;

/* JADX INFO: loaded from: classes2.dex */
public abstract class zzck extends zzbae implements zzcl {
    public zzck() {
        super("com.google.android.gms.ads.internal.client.ILiteSdkInfo");
    }

    public static zzcl asInterface(IBinder r2) {
        if (r2 != null) goto L5;
        return null;
    L5:
        IInterface r0 = r2.queryLocalInterface("com.google.android.gms.ads.internal.client.ILiteSdkInfo");
        if ((r0 instanceof zzcl) == false) goto L10;
        return (zzcl) r0;
    L10:
        return new zzcj(r2);
    }

    @Override // com.google.android.gms.internal.ads.zzbae
    protected final boolean zzdF(int r1, Parcel r2, Parcel r3, int r4) throws RemoteException {
        if (r1 != 1) goto L5;
        zzen r5 = getLiteSdkVersion();
        r3.writeNoException();
        zzbaf.zze(r3, r5);
    L10:
        return true;
    L5:
        if (r1 == 2) goto L8;
        return false;
    L8:
        zzbrf r6 = getAdapterCreator();
        r3.writeNoException();
        zzbaf.zzf(r3, r6);
        goto L10
    }
}
