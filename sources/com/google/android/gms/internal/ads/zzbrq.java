package com.google.android.gms.internal.ads;

import android.os.Bundle;
import android.os.IBinder;
import android.os.Parcel;
import android.os.RemoteException;
import com.google.android.gms.dynamic.IObjectWrapper;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: loaded from: classes3.dex */
public final class zzbrq extends zzbad {
    zzbrq(IBinder r2) {
        super(r2, "com.google.android.gms.ads.internal.mediation.client.INativeAppInstallAdMapper");
    }

    public final double zze() throws RemoteException {
        Parcel r0 = zzdb(7, zza());
        double r1 = r0.readDouble();
        r0.recycle();
        return r1;
    }

    public final Bundle zzf() throws RemoteException {
        Parcel r0 = zzdb(15, zza());
        Bundle r1 = (Bundle) zzbaf.zza(r0, Bundle.CREATOR);
        r0.recycle();
        return r1;
    }

    public final com.google.android.gms.ads.internal.client.zzdq zzg() throws RemoteException {
        Parcel r0 = zzdb(17, zza());
        com.google.android.gms.ads.internal.client.zzdq r1 = com.google.android.gms.ads.internal.client.zzdp.zzb(r0.readStrongBinder());
        r0.recycle();
        return r1;
    }

    public final zzbho zzh() throws RemoteException {
        Parcel r0 = zzdb(19, zza());
        zzbho r1 = zzbhn.zzj(r0.readStrongBinder());
        r0.recycle();
        return r1;
    }

    public final zzbhv zzi() throws RemoteException {
        Parcel r0 = zzdb(5, zza());
        zzbhv r1 = zzbhu.zzg(r0.readStrongBinder());
        r0.recycle();
        return r1;
    }

    public final IObjectWrapper zzj() throws RemoteException {
        Parcel r0 = zzdb(18, zza());
        IObjectWrapper r1 = IObjectWrapper.Stub.asInterface(r0.readStrongBinder());
        r0.recycle();
        return r1;
    }

    public final IObjectWrapper zzk() throws RemoteException {
        Parcel r0 = zzdb(20, zza());
        IObjectWrapper r1 = IObjectWrapper.Stub.asInterface(r0.readStrongBinder());
        r0.recycle();
        return r1;
    }

    public final IObjectWrapper zzl() throws RemoteException {
        Parcel r0 = zzdb(21, zza());
        IObjectWrapper r1 = IObjectWrapper.Stub.asInterface(r0.readStrongBinder());
        r0.recycle();
        return r1;
    }

    public final String zzm() throws RemoteException {
        Parcel r0 = zzdb(4, zza());
        String r1 = r0.readString();
        r0.recycle();
        return r1;
    }

    public final String zzn() throws RemoteException {
        Parcel r0 = zzdb(6, zza());
        String r1 = r0.readString();
        r0.recycle();
        return r1;
    }

    public final String zzo() throws RemoteException {
        Parcel r0 = zzdb(2, zza());
        String r1 = r0.readString();
        r0.recycle();
        return r1;
    }

    public final String zzp() throws RemoteException {
        Parcel r0 = zzdb(9, zza());
        String r1 = r0.readString();
        r0.recycle();
        return r1;
    }

    public final String zzq() throws RemoteException {
        Parcel r0 = zzdb(8, zza());
        String r1 = r0.readString();
        r0.recycle();
        return r1;
    }

    public final List zzr() throws RemoteException {
        Parcel r0 = zzdb(3, zza());
        ArrayList r1 = zzbaf.zzb(r0);
        r0.recycle();
        return r1;
    }

    public final void zzs(IObjectWrapper r2) throws RemoteException {
        Parcel r0 = zza();
        zzbaf.zzf(r0, r2);
        zzdc(11, r0);
    }

    public final void zzt() throws RemoteException {
        zzdc(10, zza());
    }

    public final void zzu(IObjectWrapper r2) throws RemoteException {
        Parcel r0 = zza();
        zzbaf.zzf(r0, r2);
        zzdc(12, r0);
    }

    public final void zzv(IObjectWrapper r2, IObjectWrapper r3, IObjectWrapper r4) throws RemoteException {
        Parcel r0 = zza();
        zzbaf.zzf(r0, r2);
        zzbaf.zzf(r0, r3);
        zzbaf.zzf(r0, r4);
        zzdc(22, r0);
    }

    public final void zzw(IObjectWrapper r2) throws RemoteException {
        Parcel r0 = zza();
        zzbaf.zzf(r0, r2);
        zzdc(16, r0);
    }

    public final boolean zzx() throws RemoteException {
        Parcel r0 = zzdb(14, zza());
        boolean r1 = zzbaf.zzg(r0);
        r0.recycle();
        return r1;
    }

    public final boolean zzy() throws RemoteException {
        Parcel r0 = zzdb(13, zza());
        boolean r1 = zzbaf.zzg(r0);
        r0.recycle();
        return r1;
    }
}
