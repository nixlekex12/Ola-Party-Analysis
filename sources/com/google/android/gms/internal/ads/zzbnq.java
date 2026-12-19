package com.google.android.gms.internal.ads;

import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;
import android.os.RemoteException;

/* JADX INFO: loaded from: classes3.dex */
public abstract class zzbnq extends zzbae implements zzbnr {
    public zzbnq() {
        super("com.google.android.gms.ads.internal.initialization.IAdapterInitializationCallback");
    }

    public static zzbnr zzb(IBinder r2) {
        if (r2 != null) goto L5;
        return null;
    L5:
        IInterface r0 = r2.queryLocalInterface("com.google.android.gms.ads.internal.initialization.IAdapterInitializationCallback");
        if ((r0 instanceof zzbnr) == false) goto L10;
        return (zzbnr) r0;
    L10:
        return new zzbnp(r2);
    }

    @Override // com.google.android.gms.internal.ads.zzbae
    protected final boolean zzdF(int r1, Parcel r2, Parcel r3, int r4) throws RemoteException {
        if (r1 != 2) goto L5;
        zzf();
    L10:
        r3.writeNoException();
        return true;
    L5:
        if (r1 == 3) goto L8;
        return false;
    L8:
        String r5 = r2.readString();
        zzbaf.zzc(r2);
        zze(r5);
        goto L10
    }
}
