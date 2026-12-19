package com.google.android.gms.internal.ads;

import android.os.Bundle;
import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;
import android.os.RemoteException;
import com.google.android.gms.dynamic.IObjectWrapper;
import java.util.List;

/* JADX INFO: loaded from: classes3.dex */
public final class zzbrg extends zzbad implements zzbri {
    zzbrg(IBinder r2) {
        super(r2, "com.google.android.gms.ads.internal.mediation.client.IMediationAdapter");
    }

    @Override // com.google.android.gms.internal.ads.zzbri
    public final void zzA(IObjectWrapper r2, com.google.android.gms.ads.internal.client.zzl r3, String r4, zzbrl r5) throws RemoteException {
        Parcel r0 = zza();
        zzbaf.zzf(r0, r2);
        zzbaf.zzd(r0, r3);
        r0.writeString(r4);
        zzbaf.zzf(r0, r5);
        zzdc(28, r0);
    }

    @Override // com.google.android.gms.internal.ads.zzbri
    public final void zzB(com.google.android.gms.ads.internal.client.zzl r1, String r2, String r3) throws RemoteException {
        throw null;
    }

    @Override // com.google.android.gms.internal.ads.zzbri
    public final void zzC(IObjectWrapper r2, com.google.android.gms.ads.internal.client.zzl r3, String r4, zzbrl r5) throws RemoteException {
        Parcel r0 = zza();
        zzbaf.zzf(r0, r2);
        zzbaf.zzd(r0, r3);
        r0.writeString(r4);
        zzbaf.zzf(r0, r5);
        zzdc(32, r0);
    }

    @Override // com.google.android.gms.internal.ads.zzbri
    public final void zzD(IObjectWrapper r2) throws RemoteException {
        Parcel r0 = zza();
        zzbaf.zzf(r0, r2);
        zzdc(21, r0);
    }

    @Override // com.google.android.gms.internal.ads.zzbri
    public final void zzE() throws RemoteException {
        zzdc(8, zza());
    }

    @Override // com.google.android.gms.internal.ads.zzbri
    public final void zzF() throws RemoteException {
        zzdc(9, zza());
    }

    @Override // com.google.android.gms.internal.ads.zzbri
    public final void zzG(boolean r3) throws RemoteException {
        Parcel r0 = zza();
        int r1 = zzbaf.zza;
        r0.writeInt(r3 ? 1 : 0);
        zzdc(25, r0);
    }

    @Override // com.google.android.gms.internal.ads.zzbri
    public final void zzH(IObjectWrapper r2) throws RemoteException {
        Parcel r0 = zza();
        zzbaf.zzf(r0, r2);
        zzdc(39, r0);
    }

    @Override // com.google.android.gms.internal.ads.zzbri
    public final void zzI() throws RemoteException {
        zzdc(4, zza());
    }

    @Override // com.google.android.gms.internal.ads.zzbri
    public final void zzJ(IObjectWrapper r2) throws RemoteException {
        Parcel r0 = zza();
        zzbaf.zzf(r0, r2);
        zzdc(37, r0);
    }

    @Override // com.google.android.gms.internal.ads.zzbri
    public final void zzK(IObjectWrapper r2) throws RemoteException {
        Parcel r0 = zza();
        zzbaf.zzf(r0, r2);
        zzdc(30, r0);
    }

    @Override // com.google.android.gms.internal.ads.zzbri
    public final void zzL() throws RemoteException {
        zzdc(12, zza());
    }

    @Override // com.google.android.gms.internal.ads.zzbri
    public final boolean zzM() throws RemoteException {
        Parcel r0 = zzdb(22, zza());
        boolean r1 = zzbaf.zzg(r0);
        r0.recycle();
        return r1;
    }

    @Override // com.google.android.gms.internal.ads.zzbri
    public final boolean zzN() throws RemoteException {
        Parcel r0 = zzdb(13, zza());
        boolean r1 = zzbaf.zzg(r0);
        r0.recycle();
        return r1;
    }

    @Override // com.google.android.gms.internal.ads.zzbri
    public final zzbrq zzO() throws RemoteException {
        Parcel r0 = zzdb(15, zza());
        IBinder r1 = r0.readStrongBinder();
        if (r1 != null) goto L5;
        zzbrq r2 = null;
    L9:
        r0.recycle();
        return r2;
    L5:
        IInterface r3 = r1.queryLocalInterface("com.google.android.gms.ads.internal.mediation.client.INativeAppInstallAdMapper");
        if ((r3 instanceof zzbrq) == false) goto L8;
        r2 = (zzbrq) r3;
        goto L9
    L8:
        r2 = new zzbrq(r1);
        goto L9
    }

    @Override // com.google.android.gms.internal.ads.zzbri
    public final zzbrr zzP() throws RemoteException {
        Parcel r0 = zzdb(16, zza());
        IBinder r1 = r0.readStrongBinder();
        if (r1 != null) goto L5;
        zzbrr r2 = null;
    L9:
        r0.recycle();
        return r2;
    L5:
        IInterface r3 = r1.queryLocalInterface("com.google.android.gms.ads.internal.mediation.client.INativeContentAdMapper");
        if ((r3 instanceof zzbrr) == false) goto L8;
        r2 = (zzbrr) r3;
        goto L9
    L8:
        r2 = new zzbrr(r1);
        goto L9
    }

    @Override // com.google.android.gms.internal.ads.zzbri
    public final Bundle zze() throws RemoteException {
        throw null;
    }

    @Override // com.google.android.gms.internal.ads.zzbri
    public final Bundle zzf() throws RemoteException {
        throw null;
    }

    @Override // com.google.android.gms.internal.ads.zzbri
    public final Bundle zzg() throws RemoteException {
        throw null;
    }

    @Override // com.google.android.gms.internal.ads.zzbri
    public final com.google.android.gms.ads.internal.client.zzdq zzh() throws RemoteException {
        Parcel r0 = zzdb(26, zza());
        com.google.android.gms.ads.internal.client.zzdq r1 = com.google.android.gms.ads.internal.client.zzdp.zzb(r0.readStrongBinder());
        r0.recycle();
        return r1;
    }

    @Override // com.google.android.gms.internal.ads.zzbri
    public final zzbip zzi() throws RemoteException {
        throw null;
    }

    @Override // com.google.android.gms.internal.ads.zzbri
    public final zzbro zzj() throws RemoteException {
        Parcel r0 = zzdb(36, zza());
        IBinder r1 = r0.readStrongBinder();
        if (r1 != null) goto L5;
        zzbro r2 = null;
    L9:
        r0.recycle();
        return r2;
    L5:
        IInterface r3 = r1.queryLocalInterface("com.google.android.gms.ads.internal.mediation.client.IMediationInterscrollerAd");
        if ((r3 instanceof zzbro) == false) goto L8;
        r2 = (zzbro) r3;
        goto L9
    L8:
        r2 = new zzbrm(r1);
        goto L9
    }

    @Override // com.google.android.gms.internal.ads.zzbri
    public final zzbru zzk() throws RemoteException {
        Parcel r0 = zzdb(27, zza());
        IBinder r1 = r0.readStrongBinder();
        if (r1 != null) goto L5;
        zzbru r2 = null;
    L9:
        r0.recycle();
        return r2;
    L5:
        IInterface r3 = r1.queryLocalInterface("com.google.android.gms.ads.internal.mediation.client.IUnifiedNativeAdMapper");
        if ((r3 instanceof zzbru) == false) goto L8;
        r2 = (zzbru) r3;
        goto L9
    L8:
        r2 = new zzbrs(r1);
        goto L9
    }

    @Override // com.google.android.gms.internal.ads.zzbri
    public final zzbtt zzl() throws RemoteException {
        Parcel r0 = zzdb(33, zza());
        zzbtt r1 = (zzbtt) zzbaf.zza(r0, zzbtt.CREATOR);
        r0.recycle();
        return r1;
    }

    @Override // com.google.android.gms.internal.ads.zzbri
    public final zzbtt zzm() throws RemoteException {
        Parcel r0 = zzdb(34, zza());
        zzbtt r1 = (zzbtt) zzbaf.zza(r0, zzbtt.CREATOR);
        r0.recycle();
        return r1;
    }

    @Override // com.google.android.gms.internal.ads.zzbri
    public final IObjectWrapper zzn() throws RemoteException {
        Parcel r0 = zzdb(2, zza());
        IObjectWrapper r1 = IObjectWrapper.Stub.asInterface(r0.readStrongBinder());
        r0.recycle();
        return r1;
    }

    @Override // com.google.android.gms.internal.ads.zzbri
    public final void zzo() throws RemoteException {
        zzdc(5, zza());
    }

    @Override // com.google.android.gms.internal.ads.zzbri
    public final void zzp(IObjectWrapper r1, com.google.android.gms.ads.internal.client.zzl r2, String r3, zzbys r4, String r5) throws RemoteException {
        Parcel r6 = zza();
        zzbaf.zzf(r6, r1);
        zzbaf.zzd(r6, r2);
        r6.writeString(null);
        zzbaf.zzf(r6, r4);
        r6.writeString(r5);
        zzdc(10, r6);
    }

    @Override // com.google.android.gms.internal.ads.zzbri
    public final void zzq(IObjectWrapper r2, zzbnr r3, List r4) throws RemoteException {
        Parcel r0 = zza();
        zzbaf.zzf(r0, r2);
        zzbaf.zzf(r0, r3);
        r0.writeTypedList(r4);
        zzdc(31, r0);
    }

    @Override // com.google.android.gms.internal.ads.zzbri
    public final void zzr(IObjectWrapper r2, zzbys r3, List r4) throws RemoteException {
        Parcel r0 = zza();
        zzbaf.zzf(r0, r2);
        zzbaf.zzf(r0, r3);
        r0.writeStringList(r4);
        zzdc(23, r0);
    }

    @Override // com.google.android.gms.internal.ads.zzbri
    public final void zzs(com.google.android.gms.ads.internal.client.zzl r2, String r3) throws RemoteException {
        Parcel r0 = zza();
        zzbaf.zzd(r0, r2);
        r0.writeString(r3);
        zzdc(11, r0);
    }

    @Override // com.google.android.gms.internal.ads.zzbri
    public final void zzt(IObjectWrapper r2, com.google.android.gms.ads.internal.client.zzl r3, String r4, zzbrl r5) throws RemoteException {
        Parcel r0 = zza();
        zzbaf.zzf(r0, r2);
        zzbaf.zzd(r0, r3);
        r0.writeString(r4);
        zzbaf.zzf(r0, r5);
        zzdc(38, r0);
    }

    @Override // com.google.android.gms.internal.ads.zzbri
    public final void zzu(IObjectWrapper r1, com.google.android.gms.ads.internal.client.zzq r2, com.google.android.gms.ads.internal.client.zzl r3, String r4, zzbrl r5) throws RemoteException {
        throw null;
    }

    @Override // com.google.android.gms.internal.ads.zzbri
    public final void zzv(IObjectWrapper r2, com.google.android.gms.ads.internal.client.zzq r3, com.google.android.gms.ads.internal.client.zzl r4, String r5, String r6, zzbrl r7) throws RemoteException {
        Parcel r0 = zza();
        zzbaf.zzf(r0, r2);
        zzbaf.zzd(r0, r3);
        zzbaf.zzd(r0, r4);
        r0.writeString(r5);
        r0.writeString(r6);
        zzbaf.zzf(r0, r7);
        zzdc(6, r0);
    }

    @Override // com.google.android.gms.internal.ads.zzbri
    public final void zzw(IObjectWrapper r2, com.google.android.gms.ads.internal.client.zzq r3, com.google.android.gms.ads.internal.client.zzl r4, String r5, String r6, zzbrl r7) throws RemoteException {
        Parcel r0 = zza();
        zzbaf.zzf(r0, r2);
        zzbaf.zzd(r0, r3);
        zzbaf.zzd(r0, r4);
        r0.writeString(r5);
        r0.writeString(r6);
        zzbaf.zzf(r0, r7);
        zzdc(35, r0);
    }

    @Override // com.google.android.gms.internal.ads.zzbri
    public final void zzx(IObjectWrapper r1, com.google.android.gms.ads.internal.client.zzl r2, String r3, zzbrl r4) throws RemoteException {
        throw null;
    }

    @Override // com.google.android.gms.internal.ads.zzbri
    public final void zzy(IObjectWrapper r2, com.google.android.gms.ads.internal.client.zzl r3, String r4, String r5, zzbrl r6) throws RemoteException {
        Parcel r0 = zza();
        zzbaf.zzf(r0, r2);
        zzbaf.zzd(r0, r3);
        r0.writeString(r4);
        r0.writeString(r5);
        zzbaf.zzf(r0, r6);
        zzdc(7, r0);
    }

    @Override // com.google.android.gms.internal.ads.zzbri
    public final void zzz(IObjectWrapper r2, com.google.android.gms.ads.internal.client.zzl r3, String r4, String r5, zzbrl r6, zzbhk r7, List r8) throws RemoteException {
        Parcel r0 = zza();
        zzbaf.zzf(r0, r2);
        zzbaf.zzd(r0, r3);
        r0.writeString(r4);
        r0.writeString(r5);
        zzbaf.zzf(r0, r6);
        zzbaf.zzd(r0, r7);
        r0.writeStringList(r8);
        zzdc(14, r0);
    }
}
