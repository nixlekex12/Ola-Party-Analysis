package com.google.android.gms.internal.ads;

import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;
import android.os.RemoteException;

/* JADX INFO: loaded from: classes3.dex */
public final class zzbrd extends zzbad implements zzbrf {
    zzbrd(IBinder r2) {
        super(r2, "com.google.android.gms.ads.internal.mediation.client.IAdapterCreator");
    }

    @Override // com.google.android.gms.internal.ads.zzbrf
    public final zzbri zzb(String r4) throws RemoteException {
        Parcel r0 = zza();
        r0.writeString(r4);
        Parcel r5 = zzdb(1, r0);
        IBinder r1 = r5.readStrongBinder();
        if (r1 != null) goto L5;
        zzbri r2 = null;
    L9:
        r5.recycle();
        return r2;
    L5:
        IInterface r3 = r1.queryLocalInterface("com.google.android.gms.ads.internal.mediation.client.IMediationAdapter");
        if ((r3 instanceof zzbri) == false) goto L8;
        r2 = (zzbri) r3;
        goto L9
    L8:
        r2 = new zzbrg(r1);
        goto L9
    }

    @Override // com.google.android.gms.internal.ads.zzbrf
    public final zzbte zzc(String r2) throws RemoteException {
        Parcel r0 = zza();
        r0.writeString(r2);
        Parcel r3 = zzdb(3, r0);
        zzbte r1 = zzbtd.zzb(r3.readStrongBinder());
        r3.recycle();
        return r1;
    }

    @Override // com.google.android.gms.internal.ads.zzbrf
    public final boolean zzd(String r2) throws RemoteException {
        Parcel r0 = zza();
        r0.writeString(r2);
        Parcel r3 = zzdb(4, r0);
        boolean r1 = zzbaf.zzg(r3);
        r3.recycle();
        return r1;
    }

    @Override // com.google.android.gms.internal.ads.zzbrf
    public final boolean zze(String r2) throws RemoteException {
        Parcel r0 = zza();
        r0.writeString(r2);
        Parcel r3 = zzdb(2, r0);
        boolean r1 = zzbaf.zzg(r3);
        r3.recycle();
        return r1;
    }
}
