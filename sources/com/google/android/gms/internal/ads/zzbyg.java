package com.google.android.gms.internal.ads;

import android.os.Parcel;
import android.os.RemoteException;

/* JADX INFO: loaded from: classes3.dex */
public abstract class zzbyg extends zzbae implements zzbyh {
    public zzbyg() {
        super("com.google.android.gms.ads.internal.reward.client.IRewardItem");
    }

    @Override // com.google.android.gms.internal.ads.zzbae
    protected final boolean zzdF(int r1, Parcel r2, Parcel r3, int r4) throws RemoteException {
        if (r1 != 1) goto L5;
        String r5 = zzc();
        r3.writeNoException();
        r3.writeString(r5);
    L10:
        return true;
    L5:
        if (r1 == 2) goto L8;
        return false;
    L8:
        int r6 = zzb();
        r3.writeNoException();
        r3.writeInt(r6);
        goto L10
    }
}
