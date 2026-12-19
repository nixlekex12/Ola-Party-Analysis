package com.google.android.gms.internal.ads;

import android.os.Bundle;
import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;
import android.os.RemoteException;
import com.google.android.gms.dynamic.IObjectWrapper;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: loaded from: classes3.dex */
public final class zzbjq extends zzbad implements zzbjs {
    zzbjq(IBinder r2) {
        super(r2, "com.google.android.gms.ads.internal.formats.client.IUnifiedNativeAd");
    }

    @Override // com.google.android.gms.internal.ads.zzbjs
    public final void zzA() throws RemoteException {
        zzdc(28, zza());
    }

    @Override // com.google.android.gms.internal.ads.zzbjs
    public final void zzB(Bundle r2) throws RemoteException {
        Parcel r0 = zza();
        zzbaf.zzd(r0, r2);
        zzdc(17, r0);
    }

    @Override // com.google.android.gms.internal.ads.zzbjs
    public final void zzC() throws RemoteException {
        zzdc(27, zza());
    }

    @Override // com.google.android.gms.internal.ads.zzbjs
    public final void zzD(com.google.android.gms.ads.internal.client.zzcs r2) throws RemoteException {
        Parcel r0 = zza();
        zzbaf.zzf(r0, r2);
        zzdc(26, r0);
    }

    @Override // com.google.android.gms.internal.ads.zzbjs
    public final void zzE(com.google.android.gms.ads.internal.client.zzdg r2) throws RemoteException {
        Parcel r0 = zza();
        zzbaf.zzf(r0, r2);
        zzdc(32, r0);
    }

    @Override // com.google.android.gms.internal.ads.zzbjs
    public final void zzF(zzbjp r2) throws RemoteException {
        Parcel r0 = zza();
        zzbaf.zzf(r0, r2);
        zzdc(21, r0);
    }

    @Override // com.google.android.gms.internal.ads.zzbjs
    public final boolean zzG() throws RemoteException {
        Parcel r0 = zzdb(30, zza());
        boolean r1 = zzbaf.zzg(r0);
        r0.recycle();
        return r1;
    }

    @Override // com.google.android.gms.internal.ads.zzbjs
    public final boolean zzH() throws RemoteException {
        Parcel r0 = zzdb(24, zza());
        boolean r1 = zzbaf.zzg(r0);
        r0.recycle();
        return r1;
    }

    @Override // com.google.android.gms.internal.ads.zzbjs
    public final boolean zzI(Bundle r2) throws RemoteException {
        Parcel r0 = zza();
        zzbaf.zzd(r0, r2);
        Parcel r3 = zzdb(16, r0);
        boolean r1 = zzbaf.zzg(r3);
        r3.recycle();
        return r1;
    }

    @Override // com.google.android.gms.internal.ads.zzbjs
    public final double zze() throws RemoteException {
        Parcel r0 = zzdb(8, zza());
        double r1 = r0.readDouble();
        r0.recycle();
        return r1;
    }

    @Override // com.google.android.gms.internal.ads.zzbjs
    public final Bundle zzf() throws RemoteException {
        Parcel r0 = zzdb(20, zza());
        Bundle r1 = (Bundle) zzbaf.zza(r0, Bundle.CREATOR);
        r0.recycle();
        return r1;
    }

    @Override // com.google.android.gms.internal.ads.zzbjs
    public final com.google.android.gms.ads.internal.client.zzdn zzg() throws RemoteException {
        Parcel r0 = zzdb(31, zza());
        com.google.android.gms.ads.internal.client.zzdn r1 = com.google.android.gms.ads.internal.client.zzdm.zzb(r0.readStrongBinder());
        r0.recycle();
        return r1;
    }

    @Override // com.google.android.gms.internal.ads.zzbjs
    public final com.google.android.gms.ads.internal.client.zzdq zzh() throws RemoteException {
        Parcel r0 = zzdb(11, zza());
        com.google.android.gms.ads.internal.client.zzdq r1 = com.google.android.gms.ads.internal.client.zzdp.zzb(r0.readStrongBinder());
        r0.recycle();
        return r1;
    }

    @Override // com.google.android.gms.internal.ads.zzbjs
    public final zzbho zzi() throws RemoteException {
        Parcel r0 = zzdb(14, zza());
        IBinder r1 = r0.readStrongBinder();
        if (r1 != null) goto L5;
        zzbho r2 = null;
    L9:
        r0.recycle();
        return r2;
    L5:
        IInterface r3 = r1.queryLocalInterface("com.google.android.gms.ads.internal.formats.client.IAttributionInfo");
        if ((r3 instanceof zzbho) == false) goto L8;
        r2 = (zzbho) r3;
        goto L9
    L8:
        r2 = new zzbhm(r1);
        goto L9
    }

    @Override // com.google.android.gms.internal.ads.zzbjs
    public final zzbhs zzj() throws RemoteException {
        Parcel r0 = zzdb(29, zza());
        IBinder r1 = r0.readStrongBinder();
        if (r1 != null) goto L5;
        zzbhs r2 = null;
    L9:
        r0.recycle();
        return r2;
    L5:
        IInterface r3 = r1.queryLocalInterface("com.google.android.gms.ads.internal.formats.client.IMediaContent");
        if ((r3 instanceof zzbhs) == false) goto L8;
        r2 = (zzbhs) r3;
        goto L9
    L8:
        r2 = new zzbhq(r1);
        goto L9
    }

    @Override // com.google.android.gms.internal.ads.zzbjs
    public final zzbhv zzk() throws RemoteException {
        Parcel r0 = zzdb(5, zza());
        IBinder r1 = r0.readStrongBinder();
        if (r1 != null) goto L5;
        zzbhv r2 = null;
    L9:
        r0.recycle();
        return r2;
    L5:
        IInterface r3 = r1.queryLocalInterface("com.google.android.gms.ads.internal.formats.client.INativeAdImage");
        if ((r3 instanceof zzbhv) == false) goto L8;
        r2 = (zzbhv) r3;
        goto L9
    L8:
        r2 = new zzbht(r1);
        goto L9
    }

    @Override // com.google.android.gms.internal.ads.zzbjs
    public final IObjectWrapper zzl() throws RemoteException {
        Parcel r0 = zzdb(19, zza());
        IObjectWrapper r1 = IObjectWrapper.Stub.asInterface(r0.readStrongBinder());
        r0.recycle();
        return r1;
    }

    @Override // com.google.android.gms.internal.ads.zzbjs
    public final IObjectWrapper zzm() throws RemoteException {
        Parcel r0 = zzdb(18, zza());
        IObjectWrapper r1 = IObjectWrapper.Stub.asInterface(r0.readStrongBinder());
        r0.recycle();
        return r1;
    }

    @Override // com.google.android.gms.internal.ads.zzbjs
    public final String zzn() throws RemoteException {
        Parcel r0 = zzdb(7, zza());
        String r1 = r0.readString();
        r0.recycle();
        return r1;
    }

    @Override // com.google.android.gms.internal.ads.zzbjs
    public final String zzo() throws RemoteException {
        Parcel r0 = zzdb(4, zza());
        String r1 = r0.readString();
        r0.recycle();
        return r1;
    }

    @Override // com.google.android.gms.internal.ads.zzbjs
    public final String zzp() throws RemoteException {
        Parcel r0 = zzdb(6, zza());
        String r1 = r0.readString();
        r0.recycle();
        return r1;
    }

    @Override // com.google.android.gms.internal.ads.zzbjs
    public final String zzq() throws RemoteException {
        Parcel r0 = zzdb(2, zza());
        String r1 = r0.readString();
        r0.recycle();
        return r1;
    }

    @Override // com.google.android.gms.internal.ads.zzbjs
    public final String zzr() throws RemoteException {
        throw null;
    }

    @Override // com.google.android.gms.internal.ads.zzbjs
    public final String zzs() throws RemoteException {
        Parcel r0 = zzdb(10, zza());
        String r1 = r0.readString();
        r0.recycle();
        return r1;
    }

    @Override // com.google.android.gms.internal.ads.zzbjs
    public final String zzt() throws RemoteException {
        Parcel r0 = zzdb(9, zza());
        String r1 = r0.readString();
        r0.recycle();
        return r1;
    }

    @Override // com.google.android.gms.internal.ads.zzbjs
    public final List zzu() throws RemoteException {
        Parcel r0 = zzdb(3, zza());
        ArrayList r1 = zzbaf.zzb(r0);
        r0.recycle();
        return r1;
    }

    @Override // com.google.android.gms.internal.ads.zzbjs
    public final List zzv() throws RemoteException {
        Parcel r0 = zzdb(23, zza());
        ArrayList r1 = zzbaf.zzb(r0);
        r0.recycle();
        return r1;
    }

    @Override // com.google.android.gms.internal.ads.zzbjs
    public final void zzw() throws RemoteException {
        zzdc(22, zza());
    }

    @Override // com.google.android.gms.internal.ads.zzbjs
    public final void zzx() throws RemoteException {
        zzdc(13, zza());
    }

    @Override // com.google.android.gms.internal.ads.zzbjs
    public final void zzy(com.google.android.gms.ads.internal.client.zzcw r2) throws RemoteException {
        Parcel r0 = zza();
        zzbaf.zzf(r0, r2);
        zzdc(25, r0);
    }

    @Override // com.google.android.gms.internal.ads.zzbjs
    public final void zzz(Bundle r2) throws RemoteException {
        Parcel r0 = zza();
        zzbaf.zzd(r0, r2);
        zzdc(15, r0);
    }
}
