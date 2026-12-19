package com.google.android.gms.internal.p001authapiphone;

import android.os.IBinder;
import android.os.Parcel;
import android.os.RemoteException;
import com.google.android.gms.common.api.internal.IStatusCallback;

/* JADX INFO: loaded from: classes3.dex */
public final class zzh extends zza {
    zzh(IBinder r2) {
        super(r2, "com.google.android.gms.auth.api.phone.internal.ISmsRetrieverApiService");
    }

    public final void zzc(zze r2) throws RemoteException {
        Parcel r0 = zza();
        zzc.zzb(r0, r2);
        zzb(4, r0);
    }

    public final void zzd(String r2, zzg r3) throws RemoteException {
        Parcel r0 = zza();
        r0.writeString(r2);
        zzc.zzb(r0, r3);
        zzb(5, r0);
    }

    public final void zze(IStatusCallback r2) throws RemoteException {
        Parcel r0 = zza();
        zzc.zzb(r0, r2);
        zzb(3, r0);
    }

    public final void zzf(IStatusCallback r2) throws RemoteException {
        Parcel r0 = zza();
        zzc.zzb(r0, r2);
        zzb(6, r0);
    }

    public final void zzg(zzj r2) throws RemoteException {
        Parcel r0 = zza();
        zzc.zzb(r0, r2);
        zzb(1, r0);
    }

    public final void zzh(String r2, zzj r3) throws RemoteException {
        Parcel r0 = zza();
        r0.writeString(r2);
        zzc.zzb(r0, r3);
        zzb(2, r0);
    }
}
