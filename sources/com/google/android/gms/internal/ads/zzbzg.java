package com.google.android.gms.internal.ads;

import android.os.Parcel;
import android.os.RemoteException;

/* JADX INFO: loaded from: classes3.dex */
public abstract class zzbzg extends zzbae implements zzbzh {
    public zzbzg() {
        super("com.google.android.gms.ads.internal.rewarded.client.IRewardedAdLoadCallback");
    }

    @Override // com.google.android.gms.internal.ads.zzbae
    protected final boolean zzdF(int r2, Parcel r3, Parcel r4, int r5) throws RemoteException {
        if (r2 != 1) goto L5;
        zzg();
    L13:
        r4.writeNoException();
        return true;
    L5:
        if (r2 != 2) goto L7;
        int r6 = r3.readInt();
        zzbaf.zzc(r3);
        zze(r6);
        goto L13
    L7:
        if (r2 == 3) goto L10;
        return false;
    L10:
        com.google.android.gms.ads.internal.client.zze r7 = (com.google.android.gms.ads.internal.client.zze) zzbaf.zza(r3, com.google.android.gms.ads.internal.client.zze.CREATOR);
        zzbaf.zzc(r3);
        zzf(r7);
        goto L13
    }
}
