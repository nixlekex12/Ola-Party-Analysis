package com.google.android.gms.internal.ads;

import android.os.IBinder;
import android.os.Parcel;
import android.os.RemoteException;
import com.google.android.gms.dynamic.IObjectWrapper;

/* JADX INFO: loaded from: classes3.dex */
public final class zzbhx extends zzbad implements zzbhz {
    zzbhx(IBinder r2) {
        super(r2, "com.google.android.gms.ads.internal.formats.client.INativeAdViewDelegate");
    }

    @Override // com.google.android.gms.internal.ads.zzbhz
    public final IObjectWrapper zzb(String r2) throws RemoteException {
        Parcel r0 = zza();
        r0.writeString(r2);
        Parcel r3 = zzdb(2, r0);
        IObjectWrapper r1 = IObjectWrapper.Stub.asInterface(r3.readStrongBinder());
        r3.recycle();
        return r1;
    }

    @Override // com.google.android.gms.internal.ads.zzbhz
    public final void zzc() throws RemoteException {
        zzdc(4, zza());
    }

    @Override // com.google.android.gms.internal.ads.zzbhz
    public final void zzd(IObjectWrapper r2) throws RemoteException {
        Parcel r0 = zza();
        zzbaf.zzf(r0, r2);
        zzdc(7, r0);
    }

    @Override // com.google.android.gms.internal.ads.zzbhz
    public final void zzdv(String r2, IObjectWrapper r3) throws RemoteException {
        Parcel r0 = zza();
        r0.writeString(r2);
        zzbaf.zzf(r0, r3);
        zzdc(1, r0);
    }

    @Override // com.google.android.gms.internal.ads.zzbhz
    public final void zzdw(IObjectWrapper r2) throws RemoteException {
        Parcel r0 = zza();
        zzbaf.zzf(r0, r2);
        zzdc(6, r0);
    }

    @Override // com.google.android.gms.internal.ads.zzbhz
    public final void zzdx(zzbhs r2) throws RemoteException {
        Parcel r0 = zza();
        zzbaf.zzf(r0, r2);
        zzdc(8, r0);
    }

    @Override // com.google.android.gms.internal.ads.zzbhz
    public final void zzdy(IObjectWrapper r2) throws RemoteException {
        Parcel r0 = zza();
        zzbaf.zzf(r0, r2);
        zzdc(9, r0);
    }

    @Override // com.google.android.gms.internal.ads.zzbhz
    public final void zzdz(IObjectWrapper r2) throws RemoteException {
        Parcel r0 = zza();
        zzbaf.zzf(r0, r2);
        zzdc(3, r0);
    }

    @Override // com.google.android.gms.internal.ads.zzbhz
    public final void zze(IObjectWrapper r2, int r3) throws RemoteException {
        Parcel r0 = zza();
        zzbaf.zzf(r0, r2);
        r0.writeInt(r3);
        zzdc(5, r0);
    }
}
