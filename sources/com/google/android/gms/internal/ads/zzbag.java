package com.google.android.gms.internal.ads;

import android.os.IBinder;
import android.os.Parcel;
import android.os.RemoteException;
import com.google.android.gms.dynamic.IObjectWrapper;

/* JADX INFO: loaded from: classes3.dex */
public final class zzbag extends zzbad implements zzbai {
    zzbag(IBinder r2) {
        super(r2, "com.google.android.gms.ads.clearcut.IClearcut");
    }

    @Override // com.google.android.gms.internal.ads.zzbai
    public final void zze(IObjectWrapper r1, String r2) throws RemoteException {
        Parcel r3 = zza();
        zzbaf.zzf(r3, r1);
        r3.writeString("GMA_SDK");
        zzdc(2, r3);
    }

    @Override // com.google.android.gms.internal.ads.zzbai
    public final void zzf() throws RemoteException {
        zzdc(3, zza());
    }

    @Override // com.google.android.gms.internal.ads.zzbai
    public final void zzg(int r2) throws RemoteException {
        Parcel r0 = zza();
        r0.writeInt(r2);
        zzdc(7, r0);
    }

    @Override // com.google.android.gms.internal.ads.zzbai
    public final void zzh(int[] r2) throws RemoteException {
        Parcel r3 = zza();
        r3.writeIntArray(null);
        zzdc(4, r3);
    }

    @Override // com.google.android.gms.internal.ads.zzbai
    public final void zzi(int r2) throws RemoteException {
        Parcel r3 = zza();
        r3.writeInt(0);
        zzdc(6, r3);
    }

    @Override // com.google.android.gms.internal.ads.zzbai
    public final void zzj(byte[] r2) throws RemoteException {
        Parcel r0 = zza();
        r0.writeByteArray(r2);
        zzdc(5, r0);
    }
}
