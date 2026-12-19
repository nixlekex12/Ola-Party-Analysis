package com.google.android.gms.internal.ads;

import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;
import android.os.RemoteException;
import com.google.android.gms.dynamic.IObjectWrapper;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: loaded from: classes3.dex */
public final class zzbin extends zzbad implements zzbip {
    zzbin(IBinder r2) {
        super(r2, "com.google.android.gms.ads.internal.formats.client.INativeCustomTemplateAd");
    }

    @Override // com.google.android.gms.internal.ads.zzbip
    public final com.google.android.gms.ads.internal.client.zzdq zze() throws RemoteException {
        throw null;
    }

    @Override // com.google.android.gms.internal.ads.zzbip
    public final zzbhs zzf() throws RemoteException {
        Parcel r0 = zzdb(16, zza());
        IBinder r1 = r0.readStrongBinder();
        if (r1 != null) goto L5;
        zzbhs r2 = null;
    L9:
        r0.recycle();
        return r2;
    L5:
        IInterface r3 = r1.queryLocalInterface("com.google.android.gms.ads.internal.formats.client.IMediaContent");
        if ((r3 instanceof zzbhs) == false) goto L8;
        r2 = (zzbhs) r3;
        goto L9
    L8:
        r2 = new zzbhq(r1);
        goto L9
    }

    @Override // com.google.android.gms.internal.ads.zzbip
    public final zzbhv zzg(String r4) throws RemoteException {
        Parcel r0 = zza();
        r0.writeString(r4);
        Parcel r5 = zzdb(2, r0);
        IBinder r1 = r5.readStrongBinder();
        if (r1 != null) goto L5;
        zzbhv r2 = null;
    L9:
        r5.recycle();
        return r2;
    L5:
        IInterface r3 = r1.queryLocalInterface("com.google.android.gms.ads.internal.formats.client.INativeAdImage");
        if ((r3 instanceof zzbhv) == false) goto L8;
        r2 = (zzbhv) r3;
        goto L9
    L8:
        r2 = new zzbht(r1);
        goto L9
    }

    @Override // com.google.android.gms.internal.ads.zzbip
    public final IObjectWrapper zzh() throws RemoteException {
        Parcel r0 = zzdb(9, zza());
        IObjectWrapper r1 = IObjectWrapper.Stub.asInterface(r0.readStrongBinder());
        r0.recycle();
        return r1;
    }

    @Override // com.google.android.gms.internal.ads.zzbip
    public final String zzi() throws RemoteException {
        Parcel r0 = zzdb(4, zza());
        String r1 = r0.readString();
        r0.recycle();
        return r1;
    }

    @Override // com.google.android.gms.internal.ads.zzbip
    public final String zzj(String r2) throws RemoteException {
        Parcel r0 = zza();
        r0.writeString(r2);
        Parcel r3 = zzdb(1, r0);
        String r1 = r3.readString();
        r3.recycle();
        return r1;
    }

    @Override // com.google.android.gms.internal.ads.zzbip
    public final List zzk() throws RemoteException {
        Parcel r0 = zzdb(3, zza());
        ArrayList<String> r1 = r0.createStringArrayList();
        r0.recycle();
        return r1;
    }

    @Override // com.google.android.gms.internal.ads.zzbip
    public final void zzl() throws RemoteException {
        zzdc(8, zza());
    }

    @Override // com.google.android.gms.internal.ads.zzbip
    public final void zzm() throws RemoteException {
        zzdc(15, zza());
    }

    @Override // com.google.android.gms.internal.ads.zzbip
    public final void zzn(String r2) throws RemoteException {
        Parcel r0 = zza();
        r0.writeString(r2);
        zzdc(5, r0);
    }

    @Override // com.google.android.gms.internal.ads.zzbip
    public final void zzo() throws RemoteException {
        zzdc(6, zza());
    }

    @Override // com.google.android.gms.internal.ads.zzbip
    public final void zzp(IObjectWrapper r2) throws RemoteException {
        Parcel r0 = zza();
        zzbaf.zzf(r0, r2);
        zzdc(14, r0);
    }

    @Override // com.google.android.gms.internal.ads.zzbip
    public final boolean zzq() throws RemoteException {
        Parcel r0 = zzdb(12, zza());
        boolean r1 = zzbaf.zzg(r0);
        r0.recycle();
        return r1;
    }

    @Override // com.google.android.gms.internal.ads.zzbip
    public final boolean zzr(IObjectWrapper r2) throws RemoteException {
        Parcel r0 = zza();
        zzbaf.zzf(r0, r2);
        Parcel r3 = zzdb(17, r0);
        boolean r1 = zzbaf.zzg(r3);
        r3.recycle();
        return r1;
    }

    @Override // com.google.android.gms.internal.ads.zzbip
    public final boolean zzs(IObjectWrapper r2) throws RemoteException {
        Parcel r0 = zza();
        zzbaf.zzf(r0, r2);
        Parcel r3 = zzdb(10, r0);
        boolean r1 = zzbaf.zzg(r3);
        r3.recycle();
        return r1;
    }

    @Override // com.google.android.gms.internal.ads.zzbip
    public final boolean zzt() throws RemoteException {
        Parcel r0 = zzdb(13, zza());
        boolean r1 = zzbaf.zzg(r0);
        r0.recycle();
        return r1;
    }
}
