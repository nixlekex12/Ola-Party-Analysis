package com.google.android.gms.internal.ads;

import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;
import android.os.RemoteException;

/* JADX INFO: loaded from: classes3.dex */
public abstract class zzbyw extends zzbae implements zzbyx {
    public zzbyw() {
        super("com.google.android.gms.ads.internal.rewarded.client.IRewardItem");
    }

    public static zzbyx zzb(IBinder r2) {
        if (r2 != null) goto L5;
        return null;
    L5:
        IInterface r0 = r2.queryLocalInterface("com.google.android.gms.ads.internal.rewarded.client.IRewardItem");
        if ((r0 instanceof zzbyx) == false) goto L10;
        return (zzbyx) r0;
    L10:
        return new zzbyv(r2);
    }

    @Override // com.google.android.gms.internal.ads.zzbae
    protected final boolean zzdF(int r1, Parcel r2, Parcel r3, int r4) throws RemoteException {
        if (r1 != 1) goto L5;
        String r5 = zzf();
        r3.writeNoException();
        r3.writeString(r5);
    L10:
        return true;
    L5:
        if (r1 == 2) goto L8;
        return false;
    L8:
        int r6 = zze();
        r3.writeNoException();
        r3.writeInt(r6);
        goto L10
    }
}
