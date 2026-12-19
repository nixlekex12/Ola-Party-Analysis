package com.google.android.gms.internal.ads;

import android.os.IBinder;
import android.os.Parcel;
import android.os.RemoteException;

/* JADX INFO: loaded from: classes3.dex */
public final class zzbrj extends zzbad implements zzbrl {
    zzbrj(IBinder r2) {
        super(r2, "com.google.android.gms.ads.internal.mediation.client.IMediationAdapterListener");
    }

    @Override // com.google.android.gms.internal.ads.zzbrl
    public final void zze() throws RemoteException {
        zzdc(1, zza());
    }

    @Override // com.google.android.gms.internal.ads.zzbrl
    public final void zzf() throws RemoteException {
        zzdc(2, zza());
    }

    @Override // com.google.android.gms.internal.ads.zzbrl
    public final void zzg(int r2) throws RemoteException {
        Parcel r0 = zza();
        r0.writeInt(r2);
        zzdc(3, r0);
    }

    @Override // com.google.android.gms.internal.ads.zzbrl
    public final void zzh(com.google.android.gms.ads.internal.client.zze r2) throws RemoteException {
        Parcel r0 = zza();
        zzbaf.zzd(r0, r2);
        zzdc(23, r0);
    }

    @Override // com.google.android.gms.internal.ads.zzbrl
    public final void zzi(int r2, String r3) throws RemoteException {
        Parcel r0 = zza();
        r0.writeInt(r2);
        r0.writeString(r3);
        zzdc(22, r0);
    }

    @Override // com.google.android.gms.internal.ads.zzbrl
    public final void zzj(int r1) throws RemoteException {
        throw null;
    }

    @Override // com.google.android.gms.internal.ads.zzbrl
    public final void zzk(com.google.android.gms.ads.internal.client.zze r2) throws RemoteException {
        Parcel r0 = zza();
        zzbaf.zzd(r0, r2);
        zzdc(24, r0);
    }

    @Override // com.google.android.gms.internal.ads.zzbrl
    public final void zzl(String r2) throws RemoteException {
        Parcel r0 = zza();
        r0.writeString(r2);
        zzdc(21, r0);
    }

    @Override // com.google.android.gms.internal.ads.zzbrl
    public final void zzm() throws RemoteException {
        zzdc(8, zza());
    }

    @Override // com.google.android.gms.internal.ads.zzbrl
    public final void zzn() throws RemoteException {
        zzdc(4, zza());
    }

    @Override // com.google.android.gms.internal.ads.zzbrl
    public final void zzo() throws RemoteException {
        zzdc(6, zza());
    }

    @Override // com.google.android.gms.internal.ads.zzbrl
    public final void zzp() throws RemoteException {
        zzdc(5, zza());
    }

    @Override // com.google.android.gms.internal.ads.zzbrl
    public final void zzq(String r2, String r3) throws RemoteException {
        Parcel r0 = zza();
        r0.writeString(r2);
        r0.writeString(r3);
        zzdc(9, r0);
    }

    @Override // com.google.android.gms.internal.ads.zzbrl
    public final void zzr(zzbip r2, String r3) throws RemoteException {
        Parcel r0 = zza();
        zzbaf.zzf(r0, r2);
        r0.writeString(r3);
        zzdc(10, r0);
    }

    @Override // com.google.android.gms.internal.ads.zzbrl
    public final void zzs(zzbyt r1) throws RemoteException {
        throw null;
    }

    @Override // com.google.android.gms.internal.ads.zzbrl
    public final void zzt(zzbyx r2) throws RemoteException {
        Parcel r0 = zza();
        zzbaf.zzf(r0, r2);
        zzdc(16, r0);
    }

    @Override // com.google.android.gms.internal.ads.zzbrl
    public final void zzu() throws RemoteException {
        zzdc(18, zza());
    }

    @Override // com.google.android.gms.internal.ads.zzbrl
    public final void zzv() throws RemoteException {
        zzdc(11, zza());
    }

    @Override // com.google.android.gms.internal.ads.zzbrl
    public final void zzw() throws RemoteException {
        zzdc(15, zza());
    }

    @Override // com.google.android.gms.internal.ads.zzbrl
    public final void zzx() throws RemoteException {
        zzdc(20, zza());
    }

    @Override // com.google.android.gms.internal.ads.zzbrl
    public final void zzy() throws RemoteException {
        zzdc(13, zza());
    }
}
