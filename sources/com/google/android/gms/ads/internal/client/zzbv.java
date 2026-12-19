package com.google.android.gms.ads.internal.client;

import android.os.IBinder;
import android.os.Parcel;
import android.os.RemoteException;
import com.google.android.gms.dynamic.IObjectWrapper;
import com.google.android.gms.internal.ads.zzbad;
import com.google.android.gms.internal.ads.zzbaf;
import com.google.android.gms.internal.ads.zzbrf;

/* JADX INFO: loaded from: classes2.dex */
public final class zzbv extends zzbad {
    zzbv(IBinder r2) {
        super(r2, "com.google.android.gms.ads.internal.client.IAdManagerCreator");
    }

    public final IBinder zze(IObjectWrapper r1, zzq r2, String r3, zzbrf r4, int r5, int r6) throws RemoteException {
        Parcel r7 = zza();
        zzbaf.zzf(r7, r1);
        zzbaf.zzd(r7, r2);
        r7.writeString(r3);
        zzbaf.zzf(r7, r4);
        r7.writeInt(241806000);
        r7.writeInt(r6);
        Parcel r8 = zzdb(2, r7);
        IBinder r9 = r8.readStrongBinder();
        r8.recycle();
        return r9;
    }
}
