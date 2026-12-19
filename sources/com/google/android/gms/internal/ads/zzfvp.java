package com.google.android.gms.internal.ads;

import android.os.Bundle;
import android.os.Parcel;
import android.os.RemoteException;

/* JADX INFO: loaded from: classes3.dex */
public abstract class zzfvp extends zzbae implements zzfvq {
    public zzfvp() {
        super("com.google.android.play.core.lmd.protocol.ILmdOverlayServiceListener");
    }

    @Override // com.google.android.gms.internal.ads.zzbae
    protected final boolean zzdF(int r1, Parcel r2, Parcel r3, int r4) throws RemoteException {
        if (r1 != 1) goto L6;
        Bundle r5 = (Bundle) zzbaf.zza(r2, Bundle.CREATOR);
        zzbaf.zzc(r2);
        zzb(r5);
        return true;
    L6:
        return false;
    }
}
