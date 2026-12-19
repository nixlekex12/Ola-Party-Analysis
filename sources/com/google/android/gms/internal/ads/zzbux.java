package com.google.android.gms.internal.ads;

import android.content.Intent;
import android.os.IBinder;
import android.os.Parcel;
import android.os.RemoteException;
import com.google.android.gms.dynamic.IObjectWrapper;

/* JADX INFO: loaded from: classes3.dex */
public final class zzbux extends zzbad implements zzbuz {
    zzbux(IBinder r2) {
        super(r2, "com.google.android.gms.ads.internal.offline.IOfflineUtils");
    }

    @Override // com.google.android.gms.internal.ads.zzbuz
    public final void zze(Intent r2) throws RemoteException {
        Parcel r0 = zza();
        zzbaf.zzd(r0, r2);
        zzdc(1, r0);
    }

    @Override // com.google.android.gms.internal.ads.zzbuz
    public final void zzf(String[] r2, int[] r3, IObjectWrapper r4) throws RemoteException {
        Parcel r0 = zza();
        r0.writeStringArray(r2);
        r0.writeIntArray(r3);
        zzbaf.zzf(r0, r4);
        zzdc(5, r0);
    }

    @Override // com.google.android.gms.internal.ads.zzbuz
    public final void zzg(IObjectWrapper r2) throws RemoteException {
        Parcel r0 = zza();
        zzbaf.zzf(r0, r2);
        zzdc(4, r0);
    }

    @Override // com.google.android.gms.internal.ads.zzbuz
    public final void zzh() throws RemoteException {
        zzdc(3, zza());
    }

    @Override // com.google.android.gms.internal.ads.zzbuz
    public final void zzi(IObjectWrapper r1, String r2, String r3) throws RemoteException {
        throw null;
    }

    @Override // com.google.android.gms.internal.ads.zzbuz
    public final void zzj(IObjectWrapper r2, com.google.android.gms.ads.internal.offline.buffering.zza r3) throws RemoteException {
        Parcel r0 = zza();
        zzbaf.zzf(r0, r2);
        zzbaf.zzd(r0, r3);
        zzdc(6, r0);
    }
}
