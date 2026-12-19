package com.google.android.gms.internal.ads;

import android.os.Bundle;
import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;
import android.os.RemoteException;
import com.google.android.gms.dynamic.IObjectWrapper;

/* JADX INFO: loaded from: classes3.dex */
public final class zzbyy extends zzbad implements zzbza {
    zzbyy(IBinder r2) {
        super(r2, "com.google.android.gms.ads.internal.rewarded.client.IRewardedAd");
    }

    @Override // com.google.android.gms.internal.ads.zzbza
    public final Bundle zzb() throws RemoteException {
        Parcel r0 = zzdb(9, zza());
        Bundle r1 = (Bundle) zzbaf.zza(r0, Bundle.CREATOR);
        r0.recycle();
        return r1;
    }

    @Override // com.google.android.gms.internal.ads.zzbza
    public final com.google.android.gms.ads.internal.client.zzdn zzc() throws RemoteException {
        Parcel r0 = zzdb(12, zza());
        com.google.android.gms.ads.internal.client.zzdn r1 = com.google.android.gms.ads.internal.client.zzdm.zzb(r0.readStrongBinder());
        r0.recycle();
        return r1;
    }

    @Override // com.google.android.gms.internal.ads.zzbza
    public final zzbyx zzd() throws RemoteException {
        Parcel r0 = zzdb(11, zza());
        IBinder r1 = r0.readStrongBinder();
        if (r1 != null) goto L5;
        zzbyx r2 = null;
    L9:
        r0.recycle();
        return r2;
    L5:
        IInterface r3 = r1.queryLocalInterface("com.google.android.gms.ads.internal.rewarded.client.IRewardItem");
        if ((r3 instanceof zzbyx) == false) goto L8;
        r2 = (zzbyx) r3;
        goto L9
    L8:
        r2 = new zzbyv(r1);
        goto L9
    }

    @Override // com.google.android.gms.internal.ads.zzbza
    public final String zze() throws RemoteException {
        throw null;
    }

    @Override // com.google.android.gms.internal.ads.zzbza
    public final void zzf(com.google.android.gms.ads.internal.client.zzl r2, zzbzh r3) throws RemoteException {
        Parcel r0 = zza();
        zzbaf.zzd(r0, r2);
        zzbaf.zzf(r0, r3);
        zzdc(1, r0);
    }

    @Override // com.google.android.gms.internal.ads.zzbza
    public final void zzg(com.google.android.gms.ads.internal.client.zzl r2, zzbzh r3) throws RemoteException {
        Parcel r0 = zza();
        zzbaf.zzd(r0, r2);
        zzbaf.zzf(r0, r3);
        zzdc(14, r0);
    }

    @Override // com.google.android.gms.internal.ads.zzbza
    public final void zzh(boolean r3) throws RemoteException {
        Parcel r0 = zza();
        int r1 = zzbaf.zza;
        r0.writeInt(r3 ? 1 : 0);
        zzdc(15, r0);
    }

    @Override // com.google.android.gms.internal.ads.zzbza
    public final void zzi(com.google.android.gms.ads.internal.client.zzdd r2) throws RemoteException {
        Parcel r0 = zza();
        zzbaf.zzf(r0, r2);
        zzdc(8, r0);
    }

    @Override // com.google.android.gms.internal.ads.zzbza
    public final void zzj(com.google.android.gms.ads.internal.client.zzdg r2) throws RemoteException {
        Parcel r0 = zza();
        zzbaf.zzf(r0, r2);
        zzdc(13, r0);
    }

    @Override // com.google.android.gms.internal.ads.zzbza
    public final void zzk(zzbzd r2) throws RemoteException {
        Parcel r0 = zza();
        zzbaf.zzf(r0, r2);
        zzdc(2, r0);
    }

    @Override // com.google.android.gms.internal.ads.zzbza
    public final void zzl(zzbzo r2) throws RemoteException {
        Parcel r0 = zza();
        zzbaf.zzd(r0, r2);
        zzdc(7, r0);
    }

    @Override // com.google.android.gms.internal.ads.zzbza
    public final void zzm(IObjectWrapper r2) throws RemoteException {
        Parcel r0 = zza();
        zzbaf.zzf(r0, r2);
        zzdc(5, r0);
    }

    @Override // com.google.android.gms.internal.ads.zzbza
    public final void zzn(IObjectWrapper r1, boolean r2) throws RemoteException {
        throw null;
    }

    @Override // com.google.android.gms.internal.ads.zzbza
    public final boolean zzo() throws RemoteException {
        throw null;
    }

    @Override // com.google.android.gms.internal.ads.zzbza
    public final void zzp(zzbzi r1) throws RemoteException {
        throw null;
    }
}
