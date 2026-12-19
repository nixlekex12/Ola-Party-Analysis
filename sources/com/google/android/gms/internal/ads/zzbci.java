package com.google.android.gms.internal.ads;

import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;
import android.os.RemoteException;

/* JADX INFO: loaded from: classes3.dex */
public abstract class zzbci extends zzbae implements zzbcj {
    public zzbci() {
        super("com.google.android.gms.ads.internal.appopen.client.IAppOpenAdLoadCallback");
    }

    public static zzbcj zze(IBinder r2) {
        if (r2 != null) goto L5;
        return null;
    L5:
        IInterface r0 = r2.queryLocalInterface("com.google.android.gms.ads.internal.appopen.client.IAppOpenAdLoadCallback");
        if ((r0 instanceof zzbcj) == false) goto L10;
        return (zzbcj) r0;
    L10:
        return new zzbch(r2);
    }

    @Override // com.google.android.gms.internal.ads.zzbae
    protected final boolean zzdF(int r3, Parcel r4, Parcel r5, int r6) throws RemoteException {
        if (r3 != 1) goto L5;
        IBinder r7 = r4.readStrongBinder();
        if (r7 != null) goto L15;
        zzbcg r8 = null;
    L19:
        zzbaf.zzc(r4);
        zzd(r8);
    L20:
        r5.writeNoException();
        return true;
    L15:
        IInterface r0 = r7.queryLocalInterface("com.google.android.gms.ads.internal.appopen.client.IAppOpenAd");
        if ((r0 instanceof zzbcg) == false) goto L18;
        r8 = (zzbcg) r0;
        goto L19
    L18:
        r8 = new zzbce(r7);
        goto L19
    L5:
        if (r3 != 2) goto L7;
        r4.readInt();
        zzbaf.zzc(r4);
        goto L20
    L7:
        if (r3 == 3) goto L10;
        return false;
    L10:
        com.google.android.gms.ads.internal.client.zze r9 = (com.google.android.gms.ads.internal.client.zze) zzbaf.zza(r4, com.google.android.gms.ads.internal.client.zze.CREATOR);
        zzbaf.zzc(r4);
        zzc(r9);
        goto L20
    }
}
