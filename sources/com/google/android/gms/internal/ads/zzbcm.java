package com.google.android.gms.internal.ads;

import android.os.Parcel;
import android.os.RemoteException;

/* JADX INFO: loaded from: classes3.dex */
public abstract class zzbcm extends zzbae implements zzbcn {
    public zzbcm() {
        super("com.google.android.gms.ads.internal.appopen.client.IAppOpenFullScreenContentCallback");
    }

    @Override // com.google.android.gms.internal.ads.zzbae
    protected final boolean zzdF(int r2, Parcel r3, Parcel r4, int r5) throws RemoteException {
        if (r2 != 1) goto L5;
        zzf();
    L19:
        r4.writeNoException();
        return true;
    L5:
        if (r2 != 2) goto L7;
        zzc();
        goto L19
    L7:
        if (r2 != 3) goto L9;
        com.google.android.gms.ads.internal.client.zze r6 = (com.google.android.gms.ads.internal.client.zze) zzbaf.zza(r3, com.google.android.gms.ads.internal.client.zze.CREATOR);
        zzbaf.zzc(r3);
        zzd(r6);
        goto L19
    L9:
        if (r2 != 4) goto L11;
        zze();
        goto L19
    L11:
        if (r2 == 5) goto L14;
        return false;
    L14:
        zzb();
        goto L19
    }
}
