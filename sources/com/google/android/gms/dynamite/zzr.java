package com.google.android.gms.dynamite;

import android.os.IBinder;
import android.os.Parcel;
import android.os.RemoteException;
import com.google.android.gms.dynamic.IObjectWrapper;

/* JADX INFO: loaded from: classes2.dex */
public final class zzr extends com.google.android.gms.internal.common.zza {
    zzr(IBinder r2) {
        super(r2, "com.google.android.gms.dynamite.IDynamiteLoaderV2");
    }

    public final IObjectWrapper zze(IObjectWrapper r2, String r3, int r4, IObjectWrapper r5) throws RemoteException {
        Parcel r0 = zza();
        com.google.android.gms.internal.common.zzc.zze(r0, r2);
        r0.writeString(r3);
        r0.writeInt(r4);
        com.google.android.gms.internal.common.zzc.zze(r0, r5);
        Parcel r6 = zzB(2, r0);
        IObjectWrapper r7 = IObjectWrapper.Stub.asInterface(r6.readStrongBinder());
        r6.recycle();
        return r7;
    }

    public final IObjectWrapper zzf(IObjectWrapper r2, String r3, int r4, IObjectWrapper r5) throws RemoteException {
        Parcel r0 = zza();
        com.google.android.gms.internal.common.zzc.zze(r0, r2);
        r0.writeString(r3);
        r0.writeInt(r4);
        com.google.android.gms.internal.common.zzc.zze(r0, r5);
        Parcel r6 = zzB(3, r0);
        IObjectWrapper r7 = IObjectWrapper.Stub.asInterface(r6.readStrongBinder());
        r6.recycle();
        return r7;
    }
}
