package com.google.android.gms.internal.ads;

import android.os.Bundle;
import android.os.IBinder;
import android.os.Parcel;
import android.os.RemoteException;
import com.google.android.gms.dynamic.IObjectWrapper;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: loaded from: classes3.dex */
public final class zzbrr extends zzbad {
    zzbrr(IBinder r2) {
        super(r2, "com.google.android.gms.ads.internal.mediation.client.INativeContentAdMapper");
    }

    public final Bundle zze() throws RemoteException {
        Parcel r0 = zzdb(13, zza());
        Bundle r1 = (Bundle) zzbaf.zza(r0, Bundle.CREATOR);
        r0.recycle();
        return r1;
    }

    public final com.google.android.gms.ads.internal.client.zzdq zzf() throws RemoteException {
        Parcel r0 = zzdb(16, zza());
        com.google.android.gms.ads.internal.client.zzdq r1 = com.google.android.gms.ads.internal.client.zzdp.zzb(r0.readStrongBinder());
        r0.recycle();
        return r1;
    }

    public final zzbho zzg() throws RemoteException {
        Parcel r0 = zzdb(19, zza());
        zzbho r1 = zzbhn.zzj(r0.readStrongBinder());
        r0.recycle();
        return r1;
    }

    public final zzbhv zzh() throws RemoteException {
        Parcel r0 = zzdb(5, zza());
        zzbhv r1 = zzbhu.zzg(r0.readStrongBinder());
        r0.recycle();
        return r1;
    }

    public final IObjectWrapper zzi() throws RemoteException {
        Parcel r0 = zzdb(15, zza());
        IObjectWrapper r1 = IObjectWrapper.Stub.asInterface(r0.readStrongBinder());
        r0.recycle();
        return r1;
    }

    public final IObjectWrapper zzj() throws RemoteException {
        Parcel r0 = zzdb(20, zza());
        IObjectWrapper r1 = IObjectWrapper.Stub.asInterface(r0.readStrongBinder());
        r0.recycle();
        return r1;
    }

    public final IObjectWrapper zzk() throws RemoteException {
        Parcel r0 = zzdb(21, zza());
        IObjectWrapper r1 = IObjectWrapper.Stub.asInterface(r0.readStrongBinder());
        r0.recycle();
        return r1;
    }

    public final String zzl() throws RemoteException {
        Parcel r0 = zzdb(7, zza());
        String r1 = r0.readString();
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

    public final List zzp() throws RemoteException {
        Parcel r0 = zzdb(3, zza());
        ArrayList r1 = zzbaf.zzb(r0);
        r0.recycle();
        return r1;
    }

    public final void zzq(IObjectWrapper r2) throws RemoteException {
        Parcel r0 = zza();
        zzbaf.zzf(r0, r2);
        zzdc(9, r0);
    }

    public final void zzr() throws RemoteException {
        zzdc(8, zza());
    }

    public final void zzs(IObjectWrapper r2) throws RemoteException {
        Parcel r0 = zza();
        zzbaf.zzf(r0, r2);
        zzdc(10, r0);
    }

    public final void zzt(IObjectWrapper r2, IObjectWrapper r3, IObjectWrapper r4) throws RemoteException {
        Parcel r0 = zza();
        zzbaf.zzf(r0, r2);
        zzbaf.zzf(r0, r3);
        zzbaf.zzf(r0, r4);
        zzdc(22, r0);
    }

    public final void zzu(IObjectWrapper r2) throws RemoteException {
        Parcel r0 = zza();
        zzbaf.zzf(r0, r2);
        zzdc(14, r0);
    }

    public final boolean zzv() throws RemoteException {
        Parcel r0 = zzdb(12, zza());
        boolean r1 = zzbaf.zzg(r0);
        r0.recycle();
        return r1;
    }

    public final boolean zzw() throws RemoteException {
        Parcel r0 = zzdb(11, zza());
        boolean r1 = zzbaf.zzg(r0);
        r0.recycle();
        return r1;
    }
}
