package com.google.android.gms.internal.ads;

import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;
import android.os.RemoteException;

/* JADX INFO: loaded from: classes3.dex */
public abstract class zzbmn extends zzbae implements zzbmo {
    public zzbmn() {
        super("com.google.android.gms.ads.internal.h5.client.IH5AdsEventListener");
    }

    public static zzbmo zzc(IBinder r2) {
        if (r2 != null) goto L5;
        return null;
    L5:
        IInterface r0 = r2.queryLocalInterface("com.google.android.gms.ads.internal.h5.client.IH5AdsEventListener");
        if ((r0 instanceof zzbmo) == false) goto L10;
        return (zzbmo) r0;
    L10:
        return new zzbmm(r2);
    }

    @Override // com.google.android.gms.internal.ads.zzbae
    protected final boolean zzdF(int r1, Parcel r2, Parcel r3, int r4) throws RemoteException {
        if (r1 != 1) goto L6;
        String r5 = r2.readString();
        zzbaf.zzc(r2);
        zzb(r5);
        r3.writeNoException();
        return true;
    L6:
        return false;
    }
}
