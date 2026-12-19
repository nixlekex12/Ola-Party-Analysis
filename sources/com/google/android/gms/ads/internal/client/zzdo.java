package com.google.android.gms.ads.internal.client;

import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;
import android.os.RemoteException;
import com.google.android.gms.internal.ads.zzbad;
import com.google.android.gms.internal.ads.zzbaf;

/* JADX INFO: loaded from: classes2.dex */
public final class zzdo extends zzbad implements zzdq {
    zzdo(IBinder r2) {
        super(r2, "com.google.android.gms.ads.internal.client.IVideoController");
    }

    @Override // com.google.android.gms.ads.internal.client.zzdq
    public final float zze() throws RemoteException {
        throw null;
    }

    @Override // com.google.android.gms.ads.internal.client.zzdq
    public final float zzf() throws RemoteException {
        throw null;
    }

    @Override // com.google.android.gms.ads.internal.client.zzdq
    public final float zzg() throws RemoteException {
        throw null;
    }

    @Override // com.google.android.gms.ads.internal.client.zzdq
    public final int zzh() throws RemoteException {
        Parcel r0 = zzdb(5, zza());
        int r1 = r0.readInt();
        r0.recycle();
        return r1;
    }

    @Override // com.google.android.gms.ads.internal.client.zzdq
    public final zzdt zzi() throws RemoteException {
        Parcel r0 = zzdb(11, zza());
        IBinder r1 = r0.readStrongBinder();
        if (r1 != null) goto L5;
        zzdt r2 = null;
    L9:
        r0.recycle();
        return r2;
    L5:
        IInterface r3 = r1.queryLocalInterface("com.google.android.gms.ads.internal.client.IVideoLifecycleCallbacks");
        if ((r3 instanceof zzdt) == false) goto L8;
        r2 = (zzdt) r3;
        goto L9
    L8:
        r2 = new zzdr(r1);
        goto L9
    }

    @Override // com.google.android.gms.ads.internal.client.zzdq
    public final void zzj(boolean r3) throws RemoteException {
        Parcel r0 = zza();
        int r1 = zzbaf.zza;
        r0.writeInt(r3 ? 1 : 0);
        zzdc(3, r0);
    }

    @Override // com.google.android.gms.ads.internal.client.zzdq
    public final void zzk() throws RemoteException {
        zzdc(2, zza());
    }

    @Override // com.google.android.gms.ads.internal.client.zzdq
    public final void zzl() throws RemoteException {
        zzdc(1, zza());
    }

    @Override // com.google.android.gms.ads.internal.client.zzdq
    public final void zzm(zzdt r2) throws RemoteException {
        Parcel r0 = zza();
        zzbaf.zzf(r0, r2);
        zzdc(8, r0);
    }

    @Override // com.google.android.gms.ads.internal.client.zzdq
    public final void zzn() throws RemoteException {
        zzdc(13, zza());
    }

    @Override // com.google.android.gms.ads.internal.client.zzdq
    public final boolean zzo() throws RemoteException {
        Parcel r0 = zzdb(12, zza());
        boolean r1 = zzbaf.zzg(r0);
        r0.recycle();
        return r1;
    }

    @Override // com.google.android.gms.ads.internal.client.zzdq
    public final boolean zzp() throws RemoteException {
        Parcel r0 = zzdb(10, zza());
        boolean r1 = zzbaf.zzg(r0);
        r0.recycle();
        return r1;
    }

    @Override // com.google.android.gms.ads.internal.client.zzdq
    public final boolean zzq() throws RemoteException {
        Parcel r0 = zzdb(4, zza());
        boolean r1 = zzbaf.zzg(r0);
        r0.recycle();
        return r1;
    }
}
