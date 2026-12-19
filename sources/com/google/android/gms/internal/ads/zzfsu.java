package com.google.android.gms.internal.ads;

import android.os.IBinder;
import android.os.Parcel;
import android.os.RemoteException;

/* JADX INFO: loaded from: classes3.dex */
public final class zzfsu extends zzbad {
    zzfsu(IBinder r2) {
        super(r2, "com.google.android.gms.gass.internal.IGassService");
    }

    public final zzfss zze(zzfsq r2) throws RemoteException {
        Parcel r0 = zza();
        zzbaf.zzd(r0, r2);
        Parcel r3 = zzdb(1, r0);
        zzfss r1 = (zzfss) zzbaf.zza(r3, zzfss.CREATOR);
        r3.recycle();
        return r1;
    }

    public final zzftb zzf(zzfsz r2) throws RemoteException {
        Parcel r0 = zza();
        zzbaf.zzd(r0, r2);
        Parcel r3 = zzdb(3, r0);
        zzftb r1 = (zzftb) zzbaf.zza(r3, zzftb.CREATOR);
        r3.recycle();
        return r1;
    }

    public final void zzg(zzfsn r2) throws RemoteException {
        Parcel r0 = zza();
        zzbaf.zzd(r0, r2);
        zzdc(2, r0);
    }
}
