package com.google.android.gms.internal.ads;

import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;
import android.os.RemoteException;
import com.google.android.gms.dynamic.IObjectWrapper;

/* JADX INFO: loaded from: classes3.dex */
public final class zzbms extends zzbad implements zzbmu {
    zzbms(IBinder r2) {
        super(r2, "com.google.android.gms.ads.internal.h5.client.IH5AdsManagerCreator");
    }

    @Override // com.google.android.gms.internal.ads.zzbmu
    public final zzbmr zze(IObjectWrapper r1, zzbrf r2, int r3, zzbmo r4) throws RemoteException {
        Parcel r5 = zza();
        zzbaf.zzf(r5, r1);
        zzbaf.zzf(r5, r2);
        r5.writeInt(241806000);
        zzbaf.zzf(r5, r4);
        Parcel r6 = zzdb(1, r5);
        IBinder r7 = r6.readStrongBinder();
        if (r7 != null) goto L5;
        zzbmr r8 = null;
    L9:
        r6.recycle();
        return r8;
    L5:
        IInterface r9 = r7.queryLocalInterface("com.google.android.gms.ads.internal.h5.client.IH5AdsManager");
        if ((r9 instanceof zzbmr) == false) goto L8;
        r8 = (zzbmr) r9;
        goto L9
    L8:
        r8 = new zzbmp(r7);
        goto L9
    }
}
