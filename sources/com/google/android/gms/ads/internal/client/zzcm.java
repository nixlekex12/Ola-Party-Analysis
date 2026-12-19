package com.google.android.gms.ads.internal.client;

import android.os.IBinder;
import android.os.Parcel;
import android.os.RemoteException;
import com.google.android.gms.dynamic.IObjectWrapper;
import com.google.android.gms.internal.ads.zzbad;
import com.google.android.gms.internal.ads.zzbaf;
import com.google.android.gms.internal.ads.zzbnn;
import com.google.android.gms.internal.ads.zzbnu;
import com.google.android.gms.internal.ads.zzbrf;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: loaded from: classes2.dex */
public final class zzcm extends zzbad implements zzco {
    zzcm(IBinder r2) {
        super(r2, "com.google.android.gms.ads.internal.client.IMobileAdsSettingManager");
    }

    @Override // com.google.android.gms.ads.internal.client.zzco
    public final float zze() throws RemoteException {
        Parcel r0 = zzdb(7, zza());
        float r1 = r0.readFloat();
        r0.recycle();
        return r1;
    }

    @Override // com.google.android.gms.ads.internal.client.zzco
    public final String zzf() throws RemoteException {
        Parcel r0 = zzdb(9, zza());
        String r1 = r0.readString();
        r0.recycle();
        return r1;
    }

    @Override // com.google.android.gms.ads.internal.client.zzco
    public final List zzg() throws RemoteException {
        Parcel r0 = zzdb(13, zza());
        ArrayList r1 = r0.createTypedArrayList(zzbnn.CREATOR);
        r0.recycle();
        return r1;
    }

    @Override // com.google.android.gms.ads.internal.client.zzco
    public final void zzh(String r2) throws RemoteException {
        Parcel r0 = zza();
        r0.writeString(r2);
        zzdc(10, r0);
    }

    @Override // com.google.android.gms.ads.internal.client.zzco
    public final void zzi() throws RemoteException {
        zzdc(15, zza());
    }

    @Override // com.google.android.gms.ads.internal.client.zzco
    public final void zzj(boolean r3) throws RemoteException {
        Parcel r0 = zza();
        int r1 = zzbaf.zza;
        r0.writeInt(r3 ? 1 : 0);
        zzdc(17, r0);
    }

    @Override // com.google.android.gms.ads.internal.client.zzco
    public final void zzk() throws RemoteException {
        zzdc(1, zza());
    }

    @Override // com.google.android.gms.ads.internal.client.zzco
    public final void zzl(String r2, IObjectWrapper r3) throws RemoteException {
        Parcel r4 = zza();
        r4.writeString(null);
        zzbaf.zzf(r4, r3);
        zzdc(6, r4);
    }

    @Override // com.google.android.gms.ads.internal.client.zzco
    public final void zzm(zzda r2) throws RemoteException {
        Parcel r0 = zza();
        zzbaf.zzf(r0, r2);
        zzdc(16, r0);
    }

    @Override // com.google.android.gms.ads.internal.client.zzco
    public final void zzn(IObjectWrapper r2, String r3) throws RemoteException {
        Parcel r0 = zza();
        zzbaf.zzf(r0, r2);
        r0.writeString(r3);
        zzdc(5, r0);
    }

    @Override // com.google.android.gms.ads.internal.client.zzco
    public final void zzo(zzbrf r2) throws RemoteException {
        Parcel r0 = zza();
        zzbaf.zzf(r0, r2);
        zzdc(11, r0);
    }

    @Override // com.google.android.gms.ads.internal.client.zzco
    public final void zzp(boolean r3) throws RemoteException {
        Parcel r0 = zza();
        int r1 = zzbaf.zza;
        r0.writeInt(r3 ? 1 : 0);
        zzdc(4, r0);
    }

    @Override // com.google.android.gms.ads.internal.client.zzco
    public final void zzq(float r2) throws RemoteException {
        Parcel r0 = zza();
        r0.writeFloat(r2);
        zzdc(2, r0);
    }

    @Override // com.google.android.gms.ads.internal.client.zzco
    public final void zzr(String r1) throws RemoteException {
        throw null;
    }

    @Override // com.google.android.gms.ads.internal.client.zzco
    public final void zzs(zzbnu r2) throws RemoteException {
        Parcel r0 = zza();
        zzbaf.zzf(r0, r2);
        zzdc(12, r0);
    }

    @Override // com.google.android.gms.ads.internal.client.zzco
    public final void zzt(String r2) throws RemoteException {
        Parcel r0 = zza();
        r0.writeString(r2);
        zzdc(18, r0);
    }

    @Override // com.google.android.gms.ads.internal.client.zzco
    public final void zzu(zzff r2) throws RemoteException {
        Parcel r0 = zza();
        zzbaf.zzd(r0, r2);
        zzdc(14, r0);
    }

    @Override // com.google.android.gms.ads.internal.client.zzco
    public final boolean zzv() throws RemoteException {
        Parcel r0 = zzdb(8, zza());
        boolean r1 = zzbaf.zzg(r0);
        r0.recycle();
        return r1;
    }
}
