package com.google.android.gms.internal.ads;

import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;
import android.os.RemoteException;
import com.google.android.gms.dynamic.IObjectWrapper;

/* JADX INFO: loaded from: classes3.dex */
public abstract class zzbrn extends zzbae implements zzbro {
    public zzbrn() {
        super("com.google.android.gms.ads.internal.mediation.client.IMediationInterscrollerAd");
    }

    public static zzbro zzb(IBinder r2) {
        if (r2 != null) goto L5;
        return null;
    L5:
        IInterface r0 = r2.queryLocalInterface("com.google.android.gms.ads.internal.mediation.client.IMediationInterscrollerAd");
        if ((r0 instanceof zzbro) == false) goto L10;
        return (zzbro) r0;
    L10:
        return new zzbrm(r2);
    }

    @Override // com.google.android.gms.internal.ads.zzbae
    protected final boolean zzdF(int r1, Parcel r2, Parcel r3, int r4) throws RemoteException {
        if (r1 != 1) goto L5;
        IObjectWrapper r5 = zze();
        r3.writeNoException();
        zzbaf.zzf(r3, r5);
    L10:
        return true;
    L5:
        if (r1 == 2) goto L8;
        return false;
    L8:
        boolean r6 = zzf();
        r3.writeNoException();
        int r7 = zzbaf.zza;
        r3.writeInt(r6 ? 1 : 0);
        goto L10
    }
}
