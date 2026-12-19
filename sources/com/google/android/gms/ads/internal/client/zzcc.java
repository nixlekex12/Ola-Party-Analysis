package com.google.android.gms.ads.internal.client;

import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;
import android.os.RemoteException;
import com.google.android.gms.dynamic.IObjectWrapper;
import com.google.android.gms.internal.ads.zzbad;
import com.google.android.gms.internal.ads.zzbaf;
import com.google.android.gms.internal.ads.zzbhy;
import com.google.android.gms.internal.ads.zzbhz;
import com.google.android.gms.internal.ads.zzbie;
import com.google.android.gms.internal.ads.zzbif;
import com.google.android.gms.internal.ads.zzbmo;
import com.google.android.gms.internal.ads.zzbmq;
import com.google.android.gms.internal.ads.zzbmr;
import com.google.android.gms.internal.ads.zzbrf;
import com.google.android.gms.internal.ads.zzbuy;
import com.google.android.gms.internal.ads.zzbuz;
import com.google.android.gms.internal.ads.zzbvf;
import com.google.android.gms.internal.ads.zzbvg;
import com.google.android.gms.internal.ads.zzbyk;
import com.google.android.gms.internal.ads.zzbyz;
import com.google.android.gms.internal.ads.zzbza;
import com.google.android.gms.internal.ads.zzcbf;
import com.google.android.gms.internal.ads.zzcbg;

/* JADX INFO: loaded from: classes2.dex */
public final class zzcc extends zzbad implements zzce {
    zzcc(IBinder r2) {
        super(r2, "com.google.android.gms.ads.internal.client.IClientApi");
    }

    @Override // com.google.android.gms.ads.internal.client.zzce
    public final zzbq zzb(IObjectWrapper r1, String r2, zzbrf r3, int r4) throws RemoteException {
        Parcel r5 = zza();
        zzbaf.zzf(r5, r1);
        r5.writeString(r2);
        zzbaf.zzf(r5, r3);
        r5.writeInt(241806000);
        Parcel r6 = zzdb(3, r5);
        IBinder r7 = r6.readStrongBinder();
        if (r7 != null) goto L5;
        zzbq r8 = null;
    L9:
        r6.recycle();
        return r8;
    L5:
        IInterface r9 = r7.queryLocalInterface("com.google.android.gms.ads.internal.client.IAdLoaderBuilder");
        if ((r9 instanceof zzbq) == false) goto L8;
        r8 = (zzbq) r9;
        goto L9
    L8:
        r8 = new zzbo(r7);
        goto L9
    }

    @Override // com.google.android.gms.ads.internal.client.zzce
    public final zzbu zzc(IObjectWrapper r1, zzq r2, String r3, zzbrf r4, int r5) throws RemoteException {
        Parcel r6 = zza();
        zzbaf.zzf(r6, r1);
        zzbaf.zzd(r6, r2);
        r6.writeString(r3);
        zzbaf.zzf(r6, r4);
        r6.writeInt(241806000);
        Parcel r7 = zzdb(13, r6);
        IBinder r8 = r7.readStrongBinder();
        if (r8 != null) goto L5;
        zzbu r9 = null;
    L9:
        r7.recycle();
        return r9;
    L5:
        IInterface r10 = r8.queryLocalInterface("com.google.android.gms.ads.internal.client.IAdManager");
        if ((r10 instanceof zzbu) == false) goto L8;
        r9 = (zzbu) r10;
        goto L9
    L8:
        r9 = new zzbs(r8);
        goto L9
    }

    @Override // com.google.android.gms.ads.internal.client.zzce
    public final zzbu zzd(IObjectWrapper r1, zzq r2, String r3, zzbrf r4, int r5) throws RemoteException {
        Parcel r6 = zza();
        zzbaf.zzf(r6, r1);
        zzbaf.zzd(r6, r2);
        r6.writeString(r3);
        zzbaf.zzf(r6, r4);
        r6.writeInt(241806000);
        Parcel r7 = zzdb(1, r6);
        IBinder r8 = r7.readStrongBinder();
        if (r8 != null) goto L5;
        zzbu r9 = null;
    L9:
        r7.recycle();
        return r9;
    L5:
        IInterface r10 = r8.queryLocalInterface("com.google.android.gms.ads.internal.client.IAdManager");
        if ((r10 instanceof zzbu) == false) goto L8;
        r9 = (zzbu) r10;
        goto L9
    L8:
        r9 = new zzbs(r8);
        goto L9
    }

    @Override // com.google.android.gms.ads.internal.client.zzce
    public final zzbu zze(IObjectWrapper r1, zzq r2, String r3, zzbrf r4, int r5) throws RemoteException {
        Parcel r6 = zza();
        zzbaf.zzf(r6, r1);
        zzbaf.zzd(r6, r2);
        r6.writeString(r3);
        zzbaf.zzf(r6, r4);
        r6.writeInt(241806000);
        Parcel r7 = zzdb(2, r6);
        IBinder r8 = r7.readStrongBinder();
        if (r8 != null) goto L5;
        zzbu r9 = null;
    L9:
        r7.recycle();
        return r9;
    L5:
        IInterface r10 = r8.queryLocalInterface("com.google.android.gms.ads.internal.client.IAdManager");
        if ((r10 instanceof zzbu) == false) goto L8;
        r9 = (zzbu) r10;
        goto L9
    L8:
        r9 = new zzbs(r8);
        goto L9
    }

    @Override // com.google.android.gms.ads.internal.client.zzce
    public final zzbu zzf(IObjectWrapper r1, zzq r2, String r3, int r4) throws RemoteException {
        Parcel r5 = zza();
        zzbaf.zzf(r5, r1);
        zzbaf.zzd(r5, r2);
        r5.writeString(r3);
        r5.writeInt(241806000);
        Parcel r6 = zzdb(10, r5);
        IBinder r7 = r6.readStrongBinder();
        if (r7 != null) goto L5;
        zzbu r8 = null;
    L9:
        r6.recycle();
        return r8;
    L5:
        IInterface r9 = r7.queryLocalInterface("com.google.android.gms.ads.internal.client.IAdManager");
        if ((r9 instanceof zzbu) == false) goto L8;
        r8 = (zzbu) r9;
        goto L9
    L8:
        r8 = new zzbs(r7);
        goto L9
    }

    @Override // com.google.android.gms.ads.internal.client.zzce
    public final zzco zzg(IObjectWrapper r3, int r4) throws RemoteException {
        Parcel r5 = zza();
        zzbaf.zzf(r5, r3);
        r5.writeInt(241806000);
        Parcel r6 = zzdb(9, r5);
        IBinder r7 = r6.readStrongBinder();
        if (r7 != null) goto L5;
        zzco r8 = null;
    L9:
        r6.recycle();
        return r8;
    L5:
        IInterface r0 = r7.queryLocalInterface("com.google.android.gms.ads.internal.client.IMobileAdsSettingManager");
        if ((r0 instanceof zzco) == false) goto L8;
        r8 = (zzco) r0;
        goto L9
    L8:
        r8 = new zzcm(r7);
        goto L9
    }

    @Override // com.google.android.gms.ads.internal.client.zzce
    public final zzdj zzh(IObjectWrapper r2, zzbrf r3, int r4) throws RemoteException {
        Parcel r5 = zza();
        zzbaf.zzf(r5, r2);
        zzbaf.zzf(r5, r3);
        r5.writeInt(241806000);
        Parcel r6 = zzdb(17, r5);
        IBinder r7 = r6.readStrongBinder();
        if (r7 != null) goto L5;
        zzdj r8 = null;
    L9:
        r6.recycle();
        return r8;
    L5:
        IInterface r9 = r7.queryLocalInterface("com.google.android.gms.ads.internal.client.IOutOfContextTester");
        if ((r9 instanceof zzdj) == false) goto L8;
        r8 = (zzdj) r9;
        goto L9
    L8:
        r8 = new zzdh(r7);
        goto L9
    }

    @Override // com.google.android.gms.ads.internal.client.zzce
    public final zzbhz zzi(IObjectWrapper r2, IObjectWrapper r3) throws RemoteException {
        Parcel r0 = zza();
        zzbaf.zzf(r0, r2);
        zzbaf.zzf(r0, r3);
        Parcel r4 = zzdb(5, r0);
        zzbhz r5 = zzbhy.zzdA(r4.readStrongBinder());
        r4.recycle();
        return r5;
    }

    @Override // com.google.android.gms.ads.internal.client.zzce
    public final zzbif zzj(IObjectWrapper r2, IObjectWrapper r3, IObjectWrapper r4) throws RemoteException {
        Parcel r0 = zza();
        zzbaf.zzf(r0, r2);
        zzbaf.zzf(r0, r3);
        zzbaf.zzf(r0, r4);
        Parcel r5 = zzdb(11, r0);
        zzbif r6 = zzbie.zze(r5.readStrongBinder());
        r5.recycle();
        return r6;
    }

    @Override // com.google.android.gms.ads.internal.client.zzce
    public final zzbmr zzk(IObjectWrapper r1, zzbrf r2, int r3, zzbmo r4) throws RemoteException {
        Parcel r5 = zza();
        zzbaf.zzf(r5, r1);
        zzbaf.zzf(r5, r2);
        r5.writeInt(241806000);
        zzbaf.zzf(r5, r4);
        Parcel r6 = zzdb(16, r5);
        zzbmr r7 = zzbmq.zzb(r6.readStrongBinder());
        r6.recycle();
        return r7;
    }

    @Override // com.google.android.gms.ads.internal.client.zzce
    public final zzbuz zzl(IObjectWrapper r1, zzbrf r2, int r3) throws RemoteException {
        Parcel r4 = zza();
        zzbaf.zzf(r4, r1);
        zzbaf.zzf(r4, r2);
        r4.writeInt(241806000);
        Parcel r5 = zzdb(15, r4);
        zzbuz r6 = zzbuy.zzb(r5.readStrongBinder());
        r5.recycle();
        return r6;
    }

    @Override // com.google.android.gms.ads.internal.client.zzce
    public final zzbvg zzm(IObjectWrapper r2) throws RemoteException {
        Parcel r0 = zza();
        zzbaf.zzf(r0, r2);
        Parcel r3 = zzdb(8, r0);
        zzbvg r1 = zzbvf.zzI(r3.readStrongBinder());
        r3.recycle();
        return r1;
    }

    @Override // com.google.android.gms.ads.internal.client.zzce
    public final zzbyk zzn(IObjectWrapper r1, zzbrf r2, int r3) throws RemoteException {
        throw null;
    }

    @Override // com.google.android.gms.ads.internal.client.zzce
    public final zzbza zzo(IObjectWrapper r1, String r2, zzbrf r3, int r4) throws RemoteException {
        Parcel r5 = zza();
        zzbaf.zzf(r5, r1);
        r5.writeString(r2);
        zzbaf.zzf(r5, r3);
        r5.writeInt(241806000);
        Parcel r6 = zzdb(12, r5);
        zzbza r7 = zzbyz.zzq(r6.readStrongBinder());
        r6.recycle();
        return r7;
    }

    @Override // com.google.android.gms.ads.internal.client.zzce
    public final zzcbg zzp(IObjectWrapper r1, zzbrf r2, int r3) throws RemoteException {
        Parcel r4 = zza();
        zzbaf.zzf(r4, r1);
        zzbaf.zzf(r4, r2);
        r4.writeInt(241806000);
        Parcel r5 = zzdb(14, r4);
        zzcbg r6 = zzcbf.zzb(r5.readStrongBinder());
        r5.recycle();
        return r6;
    }
}
