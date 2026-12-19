package com.google.android.gms.internal.ads;

import android.os.IBinder;
import android.os.Parcel;
import android.os.RemoteException;
import com.google.android.gms.dynamic.IObjectWrapper;

/* JADX INFO: loaded from: classes3.dex */
public final class zzbce extends zzbad implements zzbcg {
    zzbce(IBinder r2) {
        super(r2, "com.google.android.gms.ads.internal.appopen.client.IAppOpenAd");
    }

    @Override // com.google.android.gms.internal.ads.zzbcg
    public final com.google.android.gms.ads.internal.client.zzbu zze() throws RemoteException {
        throw null;
    }

    @Override // com.google.android.gms.internal.ads.zzbcg
    public final com.google.android.gms.ads.internal.client.zzdn zzf() throws RemoteException {
        Parcel r0 = zzdb(5, zza());
        com.google.android.gms.ads.internal.client.zzdn r1 = com.google.android.gms.ads.internal.client.zzdm.zzb(r0.readStrongBinder());
        r0.recycle();
        return r1;
    }

    @Override // com.google.android.gms.internal.ads.zzbcg
    public final void zzg(boolean r3) throws RemoteException {
        Parcel r0 = zza();
        int r1 = zzbaf.zza;
        r0.writeInt(r3 ? 1 : 0);
        zzdc(6, r0);
    }

    @Override // com.google.android.gms.internal.ads.zzbcg
    public final void zzh(com.google.android.gms.ads.internal.client.zzdg r2) throws RemoteException {
        Parcel r0 = zza();
        zzbaf.zzf(r0, r2);
        zzdc(7, r0);
    }

    @Override // com.google.android.gms.internal.ads.zzbcg
    public final void zzi(IObjectWrapper r2, zzbcn r3) throws RemoteException {
        Parcel r0 = zza();
        zzbaf.zzf(r0, r2);
        zzbaf.zzf(r0, r3);
        zzdc(4, r0);
    }
}
