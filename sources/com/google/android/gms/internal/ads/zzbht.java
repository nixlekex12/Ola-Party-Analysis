package com.google.android.gms.internal.ads;

import android.net.Uri;
import android.os.IBinder;
import android.os.Parcel;
import android.os.RemoteException;
import com.google.android.gms.dynamic.IObjectWrapper;

/* JADX INFO: loaded from: classes3.dex */
public final class zzbht extends zzbad implements zzbhv {
    zzbht(IBinder r2) {
        super(r2, "com.google.android.gms.ads.internal.formats.client.INativeAdImage");
    }

    @Override // com.google.android.gms.internal.ads.zzbhv
    public final double zzb() throws RemoteException {
        Parcel r0 = zzdb(3, zza());
        double r1 = r0.readDouble();
        r0.recycle();
        return r1;
    }

    @Override // com.google.android.gms.internal.ads.zzbhv
    public final int zzc() throws RemoteException {
        Parcel r0 = zzdb(5, zza());
        int r1 = r0.readInt();
        r0.recycle();
        return r1;
    }

    @Override // com.google.android.gms.internal.ads.zzbhv
    public final int zzd() throws RemoteException {
        Parcel r0 = zzdb(4, zza());
        int r1 = r0.readInt();
        r0.recycle();
        return r1;
    }

    @Override // com.google.android.gms.internal.ads.zzbhv
    public final Uri zze() throws RemoteException {
        Parcel r0 = zzdb(2, zza());
        Uri r1 = (Uri) zzbaf.zza(r0, Uri.CREATOR);
        r0.recycle();
        return r1;
    }

    @Override // com.google.android.gms.internal.ads.zzbhv
    public final IObjectWrapper zzf() throws RemoteException {
        Parcel r0 = zzdb(1, zza());
        IObjectWrapper r1 = IObjectWrapper.Stub.asInterface(r0.readStrongBinder());
        r0.recycle();
        return r1;
    }
}
