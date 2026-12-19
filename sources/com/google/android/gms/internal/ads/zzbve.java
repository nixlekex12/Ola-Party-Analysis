package com.google.android.gms.internal.ads;

import android.content.Intent;
import android.os.Bundle;
import android.os.IBinder;
import android.os.Parcel;
import android.os.RemoteException;
import com.google.android.gms.dynamic.IObjectWrapper;

/* JADX INFO: loaded from: classes3.dex */
public final class zzbve extends zzbad implements zzbvg {
    zzbve(IBinder r2) {
        super(r2, "com.google.android.gms.ads.internal.overlay.client.IAdOverlay");
    }

    @Override // com.google.android.gms.internal.ads.zzbvg
    public final boolean zzH() throws RemoteException {
        Parcel r0 = zzdb(11, zza());
        boolean r1 = zzbaf.zzg(r0);
        r0.recycle();
        return r1;
    }

    @Override // com.google.android.gms.internal.ads.zzbvg
    public final void zzh(int r2, int r3, Intent r4) throws RemoteException {
        Parcel r0 = zza();
        r0.writeInt(r2);
        r0.writeInt(r3);
        zzbaf.zzd(r0, r4);
        zzdc(12, r0);
    }

    @Override // com.google.android.gms.internal.ads.zzbvg
    public final void zzi() throws RemoteException {
        zzdc(10, zza());
    }

    @Override // com.google.android.gms.internal.ads.zzbvg
    public final void zzk(IObjectWrapper r2) throws RemoteException {
        Parcel r0 = zza();
        zzbaf.zzf(r0, r2);
        zzdc(13, r0);
    }

    @Override // com.google.android.gms.internal.ads.zzbvg
    public final void zzl(Bundle r2) throws RemoteException {
        Parcel r0 = zza();
        zzbaf.zzd(r0, r2);
        zzdc(1, r0);
    }

    @Override // com.google.android.gms.internal.ads.zzbvg
    public final void zzm() throws RemoteException {
        zzdc(8, zza());
    }

    @Override // com.google.android.gms.internal.ads.zzbvg
    public final void zzo() throws RemoteException {
        zzdc(5, zza());
    }

    @Override // com.google.android.gms.internal.ads.zzbvg
    public final void zzp(int r2, String[] r3, int[] r4) throws RemoteException {
        Parcel r0 = zza();
        r0.writeInt(r2);
        r0.writeStringArray(r3);
        r0.writeIntArray(r4);
        zzdc(15, r0);
    }

    @Override // com.google.android.gms.internal.ads.zzbvg
    public final void zzq() throws RemoteException {
        zzdc(2, zza());
    }

    @Override // com.google.android.gms.internal.ads.zzbvg
    public final void zzr() throws RemoteException {
        zzdc(4, zza());
    }

    @Override // com.google.android.gms.internal.ads.zzbvg
    public final void zzs(Bundle r3) throws RemoteException {
        Parcel r0 = zza();
        zzbaf.zzd(r0, r3);
        Parcel r1 = zzdb(6, r0);
        if (r1.readInt() == 0) goto L5;
        r3.readFromParcel(r1);
    L5:
        r1.recycle();
    }

    @Override // com.google.android.gms.internal.ads.zzbvg
    public final void zzt() throws RemoteException {
        zzdc(3, zza());
    }

    @Override // com.google.android.gms.internal.ads.zzbvg
    public final void zzu() throws RemoteException {
        zzdc(7, zza());
    }

    @Override // com.google.android.gms.internal.ads.zzbvg
    public final void zzv() throws RemoteException {
        zzdc(14, zza());
    }

    @Override // com.google.android.gms.internal.ads.zzbvg
    public final void zzx() throws RemoteException {
        zzdc(9, zza());
    }
}
