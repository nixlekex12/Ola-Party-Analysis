package com.google.android.gms.internal.ads;

import android.os.Parcel;
import android.os.RemoteException;

/* JADX INFO: loaded from: classes3.dex */
public abstract class zzbsu extends zzbae implements zzbsv {
    public zzbsu() {
        super("com.google.android.gms.ads.internal.mediation.client.rtb.IInterstitialCallback");
    }

    @Override // com.google.android.gms.internal.ads.zzbae
    protected final boolean zzdF(int r1, Parcel r2, Parcel r3, int r4) throws RemoteException {
        if (r1 != 2) goto L5;
        zzg();
    L13:
        r3.writeNoException();
        return true;
    L5:
        if (r1 != 3) goto L7;
        String r5 = r2.readString();
        zzbaf.zzc(r2);
        zze(r5);
        goto L13
    L7:
        if (r1 == 4) goto L10;
        return false;
    L10:
        com.google.android.gms.ads.internal.client.zze r6 = (com.google.android.gms.ads.internal.client.zze) zzbaf.zza(r2, com.google.android.gms.ads.internal.client.zze.CREATOR);
        zzbaf.zzc(r2);
        zzf(r6);
        goto L13
    }
}
