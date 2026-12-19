package com.google.android.gms.internal.ads;

import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;
import android.os.RemoteException;
import com.google.android.gms.dynamic.IObjectWrapper;

/* JADX INFO: loaded from: classes3.dex */
public final class zzbva extends zzbad implements zzbvc {
    zzbva(IBinder r2) {
        super(r2, "com.google.android.gms.ads.internal.offline.IOfflineUtilsCreator");
    }

    @Override // com.google.android.gms.internal.ads.zzbvc
    public final zzbuz zze(IObjectWrapper r2, zzbrf r3, int r4) throws RemoteException {
        Parcel r5 = zza();
        zzbaf.zzf(r5, r2);
        zzbaf.zzf(r5, r3);
        r5.writeInt(241806000);
        Parcel r6 = zzdb(1, r5);
        IBinder r7 = r6.readStrongBinder();
        if (r7 != null) goto L5;
        zzbuz r8 = null;
    L9:
        r6.recycle();
        return r8;
    L5:
        IInterface r9 = r7.queryLocalInterface("com.google.android.gms.ads.internal.offline.IOfflineUtils");
        if ((r9 instanceof zzbuz) == false) goto L8;
        r8 = (zzbuz) r9;
        goto L9
    L8:
        r8 = new zzbux(r7);
        goto L9
    }
}
