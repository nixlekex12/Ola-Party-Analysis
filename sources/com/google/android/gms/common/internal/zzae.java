package com.google.android.gms.common.internal;

import android.os.IBinder;
import android.os.Parcel;
import android.os.RemoteException;
import com.google.android.gms.dynamic.IObjectWrapper;

/* JADX INFO: loaded from: classes2.dex */
public final class zzae extends com.google.android.gms.internal.common.zza implements zzag {
    zzae(IBinder r2) {
        super(r2, "com.google.android.gms.common.internal.IGoogleCertificatesApi");
    }

    @Override // com.google.android.gms.common.internal.zzag
    public final com.google.android.gms.common.zzq zze(com.google.android.gms.common.zzo r2) throws RemoteException {
        Parcel r0 = zza();
        com.google.android.gms.internal.common.zzc.zzc(r0, r2);
        Parcel r3 = zzB(6, r0);
        com.google.android.gms.common.zzq r1 = (com.google.android.gms.common.zzq) com.google.android.gms.internal.common.zzc.zza(r3, com.google.android.gms.common.zzq.CREATOR);
        r3.recycle();
        return r1;
    }

    @Override // com.google.android.gms.common.internal.zzag
    public final com.google.android.gms.common.zzq zzf(com.google.android.gms.common.zzo r2) throws RemoteException {
        Parcel r0 = zza();
        com.google.android.gms.internal.common.zzc.zzc(r0, r2);
        Parcel r3 = zzB(8, r0);
        com.google.android.gms.common.zzq r1 = (com.google.android.gms.common.zzq) com.google.android.gms.internal.common.zzc.zza(r3, com.google.android.gms.common.zzq.CREATOR);
        r3.recycle();
        return r1;
    }

    @Override // com.google.android.gms.common.internal.zzag
    public final boolean zzg() throws RemoteException {
        Parcel r0 = zzB(9, zza());
        boolean r1 = com.google.android.gms.internal.common.zzc.zzf(r0);
        r0.recycle();
        return r1;
    }

    @Override // com.google.android.gms.common.internal.zzag
    public final boolean zzh(com.google.android.gms.common.zzs r2, IObjectWrapper r3) throws RemoteException {
        Parcel r0 = zza();
        com.google.android.gms.internal.common.zzc.zzc(r0, r2);
        com.google.android.gms.internal.common.zzc.zze(r0, r3);
        Parcel r4 = zzB(5, r0);
        boolean r5 = com.google.android.gms.internal.common.zzc.zzf(r4);
        r4.recycle();
        return r5;
    }

    @Override // com.google.android.gms.common.internal.zzag
    public final boolean zzi() throws RemoteException {
        Parcel r0 = zzB(7, zza());
        boolean r1 = com.google.android.gms.internal.common.zzc.zzf(r0);
        r0.recycle();
        return r1;
    }
}
