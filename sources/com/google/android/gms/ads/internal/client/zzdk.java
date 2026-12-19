package com.google.android.gms.ads.internal.client;

import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;
import android.os.RemoteException;
import com.google.android.gms.dynamic.IObjectWrapper;
import com.google.android.gms.internal.ads.zzbad;
import com.google.android.gms.internal.ads.zzbaf;
import com.google.android.gms.internal.ads.zzbrf;

/* JADX INFO: loaded from: classes2.dex */
public final class zzdk extends zzbad {
    zzdk(IBinder r2) {
        super(r2, "com.google.android.gms.ads.internal.client.IOutOfContextTesterCreator");
    }

    public final zzdj zze(IObjectWrapper r2, zzbrf r3, int r4) throws RemoteException {
        Parcel r5 = zza();
        zzbaf.zzf(r5, r2);
        zzbaf.zzf(r5, r3);
        r5.writeInt(241806000);
        Parcel r6 = zzdb(1, r5);
        IBinder r7 = r6.readStrongBinder();
        if (r7 != null) goto L5;
        zzdj r8 = null;
    L9:
        r6.recycle();
        return r8;
    L5:
        IInterface r9 = r7.queryLocalInterface("com.google.android.gms.ads.internal.client.IOutOfContextTester");
        if ((r9 instanceof zzdj) == false) goto L8;
        r8 = (zzdj) r9;
        goto L9
    L8:
        r8 = new zzdh(r7);
        goto L9
    }
}
