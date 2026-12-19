package com.google.android.gms.internal.ads;

import android.os.IBinder;
import android.os.Parcel;
import android.os.RemoteException;
import com.google.android.gms.dynamic.IObjectWrapper;
import java.util.List;

/* JADX INFO: loaded from: classes3.dex */
public final class zzcbe extends zzbad implements zzcbg {
    zzcbe(IBinder r2) {
        super(r2, "com.google.android.gms.ads.internal.signals.ISignalGenerator");
    }

    @Override // com.google.android.gms.internal.ads.zzcbg
    public final IObjectWrapper zze(IObjectWrapper r2, IObjectWrapper r3, String r4, IObjectWrapper r5) throws RemoteException {
        Parcel r0 = zza();
        zzbaf.zzf(r0, r2);
        zzbaf.zzf(r0, r3);
        r0.writeString(r4);
        zzbaf.zzf(r0, r5);
        Parcel r6 = zzdb(11, r0);
        IObjectWrapper r7 = IObjectWrapper.Stub.asInterface(r6.readStrongBinder());
        r6.recycle();
        return r7;
    }

    @Override // com.google.android.gms.internal.ads.zzcbg
    public final void zzf(IObjectWrapper r2, zzcbk r3, zzcbd r4) throws RemoteException {
        Parcel r0 = zza();
        zzbaf.zzf(r0, r2);
        zzbaf.zzd(r0, r3);
        zzbaf.zzf(r0, r4);
        zzdc(1, r0);
    }

    @Override // com.google.android.gms.internal.ads.zzcbg
    public final void zzg(zzbwe r2) throws RemoteException {
        Parcel r0 = zza();
        zzbaf.zzd(r0, r2);
        zzdc(7, r0);
    }

    @Override // com.google.android.gms.internal.ads.zzcbg
    public final void zzh(List r2, IObjectWrapper r3, zzbvv r4) throws RemoteException {
        Parcel r0 = zza();
        r0.writeTypedList(r2);
        zzbaf.zzf(r0, r3);
        zzbaf.zzf(r0, r4);
        zzdc(10, r0);
    }

    @Override // com.google.android.gms.internal.ads.zzcbg
    public final void zzi(List r2, IObjectWrapper r3, zzbvv r4) throws RemoteException {
        Parcel r0 = zza();
        r0.writeTypedList(r2);
        zzbaf.zzf(r0, r3);
        zzbaf.zzf(r0, r4);
        zzdc(9, r0);
    }

    @Override // com.google.android.gms.internal.ads.zzcbg
    public final void zzj(IObjectWrapper r2) throws RemoteException {
        Parcel r0 = zza();
        zzbaf.zzf(r0, r2);
        zzdc(8, r0);
    }

    @Override // com.google.android.gms.internal.ads.zzcbg
    public final void zzk(IObjectWrapper r2) throws RemoteException {
        Parcel r0 = zza();
        zzbaf.zzf(r0, r2);
        zzdc(2, r0);
    }

    @Override // com.google.android.gms.internal.ads.zzcbg
    public final void zzl(List r2, IObjectWrapper r3, zzbvv r4) throws RemoteException {
        Parcel r0 = zza();
        r0.writeTypedList(r2);
        zzbaf.zzf(r0, r3);
        zzbaf.zzf(r0, r4);
        zzdc(6, r0);
    }

    @Override // com.google.android.gms.internal.ads.zzcbg
    public final void zzm(List r2, IObjectWrapper r3, zzbvv r4) throws RemoteException {
        Parcel r0 = zza();
        r0.writeTypedList(r2);
        zzbaf.zzf(r0, r3);
        zzbaf.zzf(r0, r4);
        zzdc(5, r0);
    }
}
