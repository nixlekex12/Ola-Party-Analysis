package com.google.android.play.core.splitinstall.internal;

import android.os.Bundle;
import android.os.IBinder;
import android.os.Parcel;
import android.os.RemoteException;
import java.util.List;

/* JADX INFO: loaded from: classes3.dex */
public final class zzbm extends zzk implements zzbo {
    zzbm(IBinder r2) {
        super(r2, "com.google.android.play.core.splitinstall.protocol.ISplitInstallService");
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.google.android.play.core.splitinstall.internal.zzbo
    public final void zzc(String r2, int r3, Bundle r4, zzbq r5) throws RemoteException {
        Parcel r0 = zza();
        r0.writeString(r2);
        r0.writeInt(r3);
        zzm.zzc(r0, r4);
        r0.writeStrongBinder(r5);
        zzb(4, r0);
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.google.android.play.core.splitinstall.internal.zzbo
    public final void zzd(String r2, List r3, Bundle r4, zzbq r5) throws RemoteException {
        Parcel r0 = zza();
        r0.writeString(r2);
        r0.writeTypedList(r3);
        zzm.zzc(r0, r4);
        r0.writeStrongBinder(r5);
        zzb(8, r0);
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.google.android.play.core.splitinstall.internal.zzbo
    public final void zze(String r2, List r3, Bundle r4, zzbq r5) throws RemoteException {
        Parcel r0 = zza();
        r0.writeString(r2);
        r0.writeTypedList(r3);
        zzm.zzc(r0, r4);
        r0.writeStrongBinder(r5);
        zzb(13, r0);
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.google.android.play.core.splitinstall.internal.zzbo
    public final void zzf(String r2, List r3, Bundle r4, zzbq r5) throws RemoteException {
        Parcel r0 = zza();
        r0.writeString(r2);
        r0.writeTypedList(r3);
        zzm.zzc(r0, r4);
        r0.writeStrongBinder(r5);
        zzb(14, r0);
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.google.android.play.core.splitinstall.internal.zzbo
    public final void zzg(String r2, List r3, Bundle r4, zzbq r5) throws RemoteException {
        Parcel r0 = zza();
        r0.writeString(r2);
        r0.writeTypedList(r3);
        zzm.zzc(r0, r4);
        r0.writeStrongBinder(r5);
        zzb(7, r0);
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.google.android.play.core.splitinstall.internal.zzbo
    public final void zzh(String r2, int r3, zzbq r4) throws RemoteException {
        Parcel r0 = zza();
        r0.writeString(r2);
        r0.writeInt(r3);
        int r5 = zzm.zza;
        r0.writeStrongBinder(r4);
        zzb(5, r0);
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.google.android.play.core.splitinstall.internal.zzbo
    public final void zzi(String r2, zzbq r3) throws RemoteException {
        Parcel r0 = zza();
        r0.writeString(r2);
        int r4 = zzm.zza;
        r0.writeStrongBinder(r3);
        zzb(6, r0);
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.google.android.play.core.splitinstall.internal.zzbo
    public final void zzj(String r2, List r3, Bundle r4, zzbq r5) throws RemoteException {
        Parcel r0 = zza();
        r0.writeString(r2);
        r0.writeTypedList(r3);
        zzm.zzc(r0, r4);
        r0.writeStrongBinder(r5);
        zzb(2, r0);
    }
}
