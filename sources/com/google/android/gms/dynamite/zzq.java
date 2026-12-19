package com.google.android.gms.dynamite;

import android.os.IBinder;
import android.os.Parcel;
import android.os.RemoteException;
import com.google.android.gms.dynamic.IObjectWrapper;

/* JADX INFO: loaded from: classes2.dex */
public final class zzq extends com.google.android.gms.internal.common.zza {
    zzq(IBinder r2) {
        super(r2, "com.google.android.gms.dynamite.IDynamiteLoader");
    }

    public final int zze() throws RemoteException {
        Parcel r0 = zzB(6, zza());
        int r1 = r0.readInt();
        r0.recycle();
        return r1;
    }

    public final int zzf(IObjectWrapper r2, String r3, boolean r4) throws RemoteException {
        Parcel r0 = zza();
        com.google.android.gms.internal.common.zzc.zze(r0, r2);
        r0.writeString(r3);
        r0.writeInt(r4 ? 1 : 0);
        Parcel r5 = zzB(3, r0);
        int r6 = r5.readInt();
        r5.recycle();
        return r6;
    }

    public final int zzg(IObjectWrapper r2, String r3, boolean r4) throws RemoteException {
        Parcel r0 = zza();
        com.google.android.gms.internal.common.zzc.zze(r0, r2);
        r0.writeString(r3);
        r0.writeInt(r4 ? 1 : 0);
        Parcel r5 = zzB(5, r0);
        int r6 = r5.readInt();
        r5.recycle();
        return r6;
    }

    public final IObjectWrapper zzh(IObjectWrapper r2, String r3, int r4) throws RemoteException {
        Parcel r0 = zza();
        com.google.android.gms.internal.common.zzc.zze(r0, r2);
        r0.writeString(r3);
        r0.writeInt(r4);
        Parcel r5 = zzB(2, r0);
        IObjectWrapper r6 = IObjectWrapper.Stub.asInterface(r5.readStrongBinder());
        r5.recycle();
        return r6;
    }

    public final IObjectWrapper zzi(IObjectWrapper r2, String r3, int r4, IObjectWrapper r5) throws RemoteException {
        Parcel r0 = zza();
        com.google.android.gms.internal.common.zzc.zze(r0, r2);
        r0.writeString(r3);
        r0.writeInt(r4);
        com.google.android.gms.internal.common.zzc.zze(r0, r5);
        Parcel r6 = zzB(8, r0);
        IObjectWrapper r7 = IObjectWrapper.Stub.asInterface(r6.readStrongBinder());
        r6.recycle();
        return r7;
    }

    public final IObjectWrapper zzj(IObjectWrapper r2, String r3, int r4) throws RemoteException {
        Parcel r0 = zza();
        com.google.android.gms.internal.common.zzc.zze(r0, r2);
        r0.writeString(r3);
        r0.writeInt(r4);
        Parcel r5 = zzB(4, r0);
        IObjectWrapper r6 = IObjectWrapper.Stub.asInterface(r5.readStrongBinder());
        r5.recycle();
        return r6;
    }

    public final IObjectWrapper zzk(IObjectWrapper r2, String r3, boolean r4, long r5) throws RemoteException {
        Parcel r0 = zza();
        com.google.android.gms.internal.common.zzc.zze(r0, r2);
        r0.writeString(r3);
        r0.writeInt(r4 ? 1 : 0);
        r0.writeLong(r5);
        Parcel r6 = zzB(7, r0);
        IObjectWrapper r7 = IObjectWrapper.Stub.asInterface(r6.readStrongBinder());
        r6.recycle();
        return r7;
    }
}
