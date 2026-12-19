package com.google.android.gms.measurement.internal;

import android.os.Bundle;
import android.os.IBinder;
import android.os.Parcel;
import android.os.RemoteException;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: loaded from: classes3.dex */
public final class zzem extends com.google.android.gms.internal.measurement.zzbm implements zzeo {
    zzem(IBinder r2) {
        super(r2, "com.google.android.gms.measurement.internal.IMeasurementService");
    }

    @Override // com.google.android.gms.measurement.internal.zzeo
    public final String zzd(zzp r2) throws RemoteException {
        Parcel r0 = zza();
        com.google.android.gms.internal.measurement.zzbo.zze(r0, r2);
        Parcel r3 = zzb(11, r0);
        String r1 = r3.readString();
        r3.recycle();
        return r1;
    }

    @Override // com.google.android.gms.measurement.internal.zzeo
    public final List zze(zzp r2, boolean r3) throws RemoteException {
        Parcel r0 = zza();
        com.google.android.gms.internal.measurement.zzbo.zze(r0, r2);
        com.google.android.gms.internal.measurement.zzbo.zzd(r0, r3);
        Parcel r4 = zzb(7, r0);
        ArrayList r5 = r4.createTypedArrayList(zzll.CREATOR);
        r4.recycle();
        return r5;
    }

    @Override // com.google.android.gms.measurement.internal.zzeo
    public final List zzf(String r2, String r3, zzp r4) throws RemoteException {
        Parcel r0 = zza();
        r0.writeString(r2);
        r0.writeString(r3);
        com.google.android.gms.internal.measurement.zzbo.zze(r0, r4);
        Parcel r5 = zzb(16, r0);
        ArrayList r6 = r5.createTypedArrayList(zzab.CREATOR);
        r5.recycle();
        return r6;
    }

    @Override // com.google.android.gms.measurement.internal.zzeo
    public final List zzg(String r2, String r3, String r4) throws RemoteException {
        Parcel r5 = zza();
        r5.writeString(null);
        r5.writeString(r3);
        r5.writeString(r4);
        Parcel r6 = zzb(17, r5);
        ArrayList r7 = r6.createTypedArrayList(zzab.CREATOR);
        r6.recycle();
        return r7;
    }

    @Override // com.google.android.gms.measurement.internal.zzeo
    public final List zzh(String r2, String r3, boolean r4, zzp r5) throws RemoteException {
        Parcel r0 = zza();
        r0.writeString(r2);
        r0.writeString(r3);
        com.google.android.gms.internal.measurement.zzbo.zzd(r0, r4);
        com.google.android.gms.internal.measurement.zzbo.zze(r0, r5);
        Parcel r6 = zzb(14, r0);
        ArrayList r7 = r6.createTypedArrayList(zzll.CREATOR);
        r6.recycle();
        return r7;
    }

    @Override // com.google.android.gms.measurement.internal.zzeo
    public final List zzi(String r2, String r3, String r4, boolean r5) throws RemoteException {
        Parcel r6 = zza();
        r6.writeString(null);
        r6.writeString(r3);
        r6.writeString(r4);
        com.google.android.gms.internal.measurement.zzbo.zzd(r6, r5);
        Parcel r7 = zzb(15, r6);
        ArrayList r8 = r7.createTypedArrayList(zzll.CREATOR);
        r7.recycle();
        return r8;
    }

    @Override // com.google.android.gms.measurement.internal.zzeo
    public final void zzj(zzp r2) throws RemoteException {
        Parcel r0 = zza();
        com.google.android.gms.internal.measurement.zzbo.zze(r0, r2);
        zzc(4, r0);
    }

    @Override // com.google.android.gms.measurement.internal.zzeo
    public final void zzk(zzav r2, zzp r3) throws RemoteException {
        Parcel r0 = zza();
        com.google.android.gms.internal.measurement.zzbo.zze(r0, r2);
        com.google.android.gms.internal.measurement.zzbo.zze(r0, r3);
        zzc(1, r0);
    }

    @Override // com.google.android.gms.measurement.internal.zzeo
    public final void zzl(zzav r1, String r2, String r3) throws RemoteException {
        throw null;
    }

    @Override // com.google.android.gms.measurement.internal.zzeo
    public final void zzm(zzp r2) throws RemoteException {
        Parcel r0 = zza();
        com.google.android.gms.internal.measurement.zzbo.zze(r0, r2);
        zzc(18, r0);
    }

    @Override // com.google.android.gms.measurement.internal.zzeo
    public final void zzn(zzab r2, zzp r3) throws RemoteException {
        Parcel r0 = zza();
        com.google.android.gms.internal.measurement.zzbo.zze(r0, r2);
        com.google.android.gms.internal.measurement.zzbo.zze(r0, r3);
        zzc(12, r0);
    }

    @Override // com.google.android.gms.measurement.internal.zzeo
    public final void zzo(zzab r1) throws RemoteException {
        throw null;
    }

    @Override // com.google.android.gms.measurement.internal.zzeo
    public final void zzp(zzp r2) throws RemoteException {
        Parcel r0 = zza();
        com.google.android.gms.internal.measurement.zzbo.zze(r0, r2);
        zzc(20, r0);
    }

    @Override // com.google.android.gms.measurement.internal.zzeo
    public final void zzq(long r2, String r4, String r5, String r6) throws RemoteException {
        Parcel r0 = zza();
        r0.writeLong(r2);
        r0.writeString(r4);
        r0.writeString(r5);
        r0.writeString(r6);
        zzc(10, r0);
    }

    @Override // com.google.android.gms.measurement.internal.zzeo
    public final void zzr(Bundle r2, zzp r3) throws RemoteException {
        Parcel r0 = zza();
        com.google.android.gms.internal.measurement.zzbo.zze(r0, r2);
        com.google.android.gms.internal.measurement.zzbo.zze(r0, r3);
        zzc(19, r0);
    }

    @Override // com.google.android.gms.measurement.internal.zzeo
    public final void zzs(zzp r2) throws RemoteException {
        Parcel r0 = zza();
        com.google.android.gms.internal.measurement.zzbo.zze(r0, r2);
        zzc(6, r0);
    }

    @Override // com.google.android.gms.measurement.internal.zzeo
    public final void zzt(zzll r2, zzp r3) throws RemoteException {
        Parcel r0 = zza();
        com.google.android.gms.internal.measurement.zzbo.zze(r0, r2);
        com.google.android.gms.internal.measurement.zzbo.zze(r0, r3);
        zzc(2, r0);
    }

    @Override // com.google.android.gms.measurement.internal.zzeo
    public final byte[] zzu(zzav r2, String r3) throws RemoteException {
        Parcel r0 = zza();
        com.google.android.gms.internal.measurement.zzbo.zze(r0, r2);
        r0.writeString(r3);
        Parcel r4 = zzb(9, r0);
        byte[] r5 = r4.createByteArray();
        r4.recycle();
        return r5;
    }
}
