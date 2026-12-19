package com.google.android.gms.internal.ads;

import android.os.Bundle;
import android.os.IBinder;
import android.os.Parcel;
import android.os.RemoteException;
import com.google.android.gms.dynamic.IObjectWrapper;

/* JADX INFO: loaded from: classes3.dex */
public final class zzbtc extends zzbad implements zzbte {
    zzbtc(IBinder r2) {
        super(r2, "com.google.android.gms.ads.internal.mediation.client.rtb.IRtbAdapter");
    }

    @Override // com.google.android.gms.internal.ads.zzbte
    public final com.google.android.gms.ads.internal.client.zzdq zze() throws RemoteException {
        Parcel r0 = zzdb(5, zza());
        com.google.android.gms.ads.internal.client.zzdq r1 = com.google.android.gms.ads.internal.client.zzdp.zzb(r0.readStrongBinder());
        r0.recycle();
        return r1;
    }

    @Override // com.google.android.gms.internal.ads.zzbte
    public final zzbtt zzf() throws RemoteException {
        Parcel r0 = zzdb(2, zza());
        zzbtt r1 = (zzbtt) zzbaf.zza(r0, zzbtt.CREATOR);
        r0.recycle();
        return r1;
    }

    @Override // com.google.android.gms.internal.ads.zzbte
    public final zzbtt zzg() throws RemoteException {
        Parcel r0 = zzdb(3, zza());
        zzbtt r1 = (zzbtt) zzbaf.zza(r0, zzbtt.CREATOR);
        r0.recycle();
        return r1;
    }

    @Override // com.google.android.gms.internal.ads.zzbte
    public final void zzh(IObjectWrapper r2, String r3, Bundle r4, Bundle r5, com.google.android.gms.ads.internal.client.zzq r6, zzbth r7) throws RemoteException {
        Parcel r0 = zza();
        zzbaf.zzf(r0, r2);
        r0.writeString(r3);
        zzbaf.zzd(r0, r4);
        zzbaf.zzd(r0, r5);
        zzbaf.zzd(r0, r6);
        zzbaf.zzf(r0, r7);
        zzdc(1, r0);
    }

    @Override // com.google.android.gms.internal.ads.zzbte
    public final void zzi(String r2, String r3, com.google.android.gms.ads.internal.client.zzl r4, IObjectWrapper r5, zzbsp r6, zzbrl r7) throws RemoteException {
        Parcel r0 = zza();
        r0.writeString(r2);
        r0.writeString(r3);
        zzbaf.zzd(r0, r4);
        zzbaf.zzf(r0, r5);
        zzbaf.zzf(r0, r6);
        zzbaf.zzf(r0, r7);
        zzdc(23, r0);
    }

    @Override // com.google.android.gms.internal.ads.zzbte
    public final void zzj(String r2, String r3, com.google.android.gms.ads.internal.client.zzl r4, IObjectWrapper r5, zzbss r6, zzbrl r7, com.google.android.gms.ads.internal.client.zzq r8) throws RemoteException {
        Parcel r0 = zza();
        r0.writeString(r2);
        r0.writeString(r3);
        zzbaf.zzd(r0, r4);
        zzbaf.zzf(r0, r5);
        zzbaf.zzf(r0, r6);
        zzbaf.zzf(r0, r7);
        zzbaf.zzd(r0, r8);
        zzdc(13, r0);
    }

    @Override // com.google.android.gms.internal.ads.zzbte
    public final void zzk(String r2, String r3, com.google.android.gms.ads.internal.client.zzl r4, IObjectWrapper r5, zzbss r6, zzbrl r7, com.google.android.gms.ads.internal.client.zzq r8) throws RemoteException {
        Parcel r0 = zza();
        r0.writeString(r2);
        r0.writeString(r3);
        zzbaf.zzd(r0, r4);
        zzbaf.zzf(r0, r5);
        zzbaf.zzf(r0, r6);
        zzbaf.zzf(r0, r7);
        zzbaf.zzd(r0, r8);
        zzdc(21, r0);
    }

    @Override // com.google.android.gms.internal.ads.zzbte
    public final void zzl(String r2, String r3, com.google.android.gms.ads.internal.client.zzl r4, IObjectWrapper r5, zzbsv r6, zzbrl r7) throws RemoteException {
        Parcel r0 = zza();
        r0.writeString(r2);
        r0.writeString(r3);
        zzbaf.zzd(r0, r4);
        zzbaf.zzf(r0, r5);
        zzbaf.zzf(r0, r6);
        zzbaf.zzf(r0, r7);
        zzdc(14, r0);
    }

    @Override // com.google.android.gms.internal.ads.zzbte
    public final void zzm(String r2, String r3, com.google.android.gms.ads.internal.client.zzl r4, IObjectWrapper r5, zzbsy r6, zzbrl r7) throws RemoteException {
        Parcel r0 = zza();
        r0.writeString(r2);
        r0.writeString(r3);
        zzbaf.zzd(r0, r4);
        zzbaf.zzf(r0, r5);
        zzbaf.zzf(r0, r6);
        zzbaf.zzf(r0, r7);
        zzdc(18, r0);
    }

    @Override // com.google.android.gms.internal.ads.zzbte
    public final void zzn(String r2, String r3, com.google.android.gms.ads.internal.client.zzl r4, IObjectWrapper r5, zzbsy r6, zzbrl r7, zzbhk r8) throws RemoteException {
        Parcel r0 = zza();
        r0.writeString(r2);
        r0.writeString(r3);
        zzbaf.zzd(r0, r4);
        zzbaf.zzf(r0, r5);
        zzbaf.zzf(r0, r6);
        zzbaf.zzf(r0, r7);
        zzbaf.zzd(r0, r8);
        zzdc(22, r0);
    }

    @Override // com.google.android.gms.internal.ads.zzbte
    public final void zzo(String r2, String r3, com.google.android.gms.ads.internal.client.zzl r4, IObjectWrapper r5, zzbtb r6, zzbrl r7) throws RemoteException {
        Parcel r0 = zza();
        r0.writeString(r2);
        r0.writeString(r3);
        zzbaf.zzd(r0, r4);
        zzbaf.zzf(r0, r5);
        zzbaf.zzf(r0, r6);
        zzbaf.zzf(r0, r7);
        zzdc(20, r0);
    }

    @Override // com.google.android.gms.internal.ads.zzbte
    public final void zzp(String r2, String r3, com.google.android.gms.ads.internal.client.zzl r4, IObjectWrapper r5, zzbtb r6, zzbrl r7) throws RemoteException {
        Parcel r0 = zza();
        r0.writeString(r2);
        r0.writeString(r3);
        zzbaf.zzd(r0, r4);
        zzbaf.zzf(r0, r5);
        zzbaf.zzf(r0, r6);
        zzbaf.zzf(r0, r7);
        zzdc(16, r0);
    }

    @Override // com.google.android.gms.internal.ads.zzbte
    public final void zzq(String r2) throws RemoteException {
        Parcel r0 = zza();
        r0.writeString(r2);
        zzdc(19, r0);
    }

    @Override // com.google.android.gms.internal.ads.zzbte
    public final boolean zzr(IObjectWrapper r2) throws RemoteException {
        Parcel r0 = zza();
        zzbaf.zzf(r0, r2);
        Parcel r3 = zzdb(24, r0);
        boolean r1 = zzbaf.zzg(r3);
        r3.recycle();
        return r1;
    }

    @Override // com.google.android.gms.internal.ads.zzbte
    public final boolean zzs(IObjectWrapper r2) throws RemoteException {
        Parcel r0 = zza();
        zzbaf.zzf(r0, r2);
        Parcel r3 = zzdb(15, r0);
        boolean r1 = zzbaf.zzg(r3);
        r3.recycle();
        return r1;
    }

    @Override // com.google.android.gms.internal.ads.zzbte
    public final boolean zzt(IObjectWrapper r2) throws RemoteException {
        Parcel r0 = zza();
        zzbaf.zzf(r0, r2);
        Parcel r3 = zzdb(17, r0);
        boolean r1 = zzbaf.zzg(r3);
        r3.recycle();
        return r1;
    }
}
