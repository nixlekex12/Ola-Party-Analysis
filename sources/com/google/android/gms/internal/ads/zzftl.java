package com.google.android.gms.internal.ads;

import android.os.IBinder;
import android.os.Parcel;
import android.os.RemoteException;
import com.google.android.gms.dynamic.IObjectWrapper;

/* JADX INFO: loaded from: classes3.dex */
public final class zzftl extends zzbad implements zzftn {
    zzftl(IBinder r2) {
        super(r2, "com.google.android.gms.gass.internal.clearcut.IGassClearcut");
    }

    @Override // com.google.android.gms.internal.ads.zzftn
    public final void zze(IObjectWrapper r1, String r2, String r3) throws RemoteException {
        Parcel r4 = zza();
        zzbaf.zzf(r4, r1);
        r4.writeString(r2);
        r4.writeString(null);
        zzdc(8, r4);
    }

    @Override // com.google.android.gms.internal.ads.zzftn
    public final void zzf() throws RemoteException {
        zzdc(3, zza());
    }

    @Override // com.google.android.gms.internal.ads.zzftn
    public final void zzg(int r2) throws RemoteException {
        Parcel r0 = zza();
        r0.writeInt(r2);
        zzdc(7, r0);
    }

    @Override // com.google.android.gms.internal.ads.zzftn
    public final void zzh(int[] r2) throws RemoteException {
        Parcel r3 = zza();
        r3.writeIntArray(null);
        zzdc(4, r3);
    }

    @Override // com.google.android.gms.internal.ads.zzftn
    public final void zzi(int r2) throws RemoteException {
        Parcel r0 = zza();
        r0.writeInt(r2);
        zzdc(6, r0);
    }

    @Override // com.google.android.gms.internal.ads.zzftn
    public final void zzj(byte[] r2) throws RemoteException {
        Parcel r0 = zza();
        r0.writeByteArray(r2);
        zzdc(5, r0);
    }
}
