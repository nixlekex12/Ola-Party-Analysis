package com.google.android.gms.internal.ads;

import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;
import android.os.RemoteException;

/* JADX INFO: loaded from: classes3.dex */
public abstract class zzbzc extends zzbae implements zzbzd {
    public zzbzc() {
        super("com.google.android.gms.ads.internal.rewarded.client.IRewardedAdCallback");
    }

    @Override // com.google.android.gms.internal.ads.zzbae
    protected final boolean zzdF(int r2, Parcel r3, Parcel r4, int r5) throws RemoteException {
        switch(r2) {
            case 1: goto L18;
            case 2: goto L17;
            case 3: goto L9;
            case 4: goto L8;
            case 5: goto L7;
            case 6: goto L6;
            case 7: goto L5;
            default: goto L3;
        };
    L3:
        return false;
    L5:
        zze();
    L19:
        r4.writeNoException();
        return true;
    L6:
        zzf();
        goto L19
    L7:
        com.google.android.gms.ads.internal.client.zze r6 = (com.google.android.gms.ads.internal.client.zze) zzbaf.zza(r3, com.google.android.gms.ads.internal.client.zze.CREATOR);
        zzbaf.zzc(r3);
        zzi(r6);
        goto L19
    L8:
        int r7 = r3.readInt();
        zzbaf.zzc(r3);
        zzh(r7);
        goto L19
    L9:
        IBinder r8 = r3.readStrongBinder();
        if (r8 != null) goto L12;
        zzbyx r9 = null;
    L16:
        zzbaf.zzc(r3);
        zzk(r9);
        goto L19
    L12:
        IInterface r10 = r8.queryLocalInterface("com.google.android.gms.ads.internal.rewarded.client.IRewardItem");
        if ((r10 instanceof zzbyx) == false) goto L15;
        r9 = (zzbyx) r10;
        goto L16
    L15:
        r9 = new zzbyv(r8);
        goto L16
    L17:
        zzg();
        goto L19
    L18:
        zzj();
        goto L19
    }
}
