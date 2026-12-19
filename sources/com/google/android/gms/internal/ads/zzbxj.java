package com.google.android.gms.internal.ads;

import android.os.Parcel;
import android.os.ParcelFileDescriptor;
import android.os.RemoteException;

/* JADX INFO: loaded from: classes3.dex */
public abstract class zzbxj extends zzbae implements zzbxk {
    public zzbxj() {
        super("com.google.android.gms.ads.internal.request.IAdsServiceResponseListener");
    }

    @Override // com.google.android.gms.internal.ads.zzbae
    protected final boolean zzdF(int r2, Parcel r3, Parcel r4, int r5) throws RemoteException {
        if (r2 != 1) goto L5;
        ParcelFileDescriptor r6 = (ParcelFileDescriptor) zzbaf.zza(r3, ParcelFileDescriptor.CREATOR);
        zzbaf.zzc(r3);
        zzf(r6);
    L10:
        r4.writeNoException();
        return true;
    L5:
        if (r2 == 2) goto L8;
        return false;
    L8:
        com.google.android.gms.ads.internal.util.zzbb r7 = (com.google.android.gms.ads.internal.util.zzbb) zzbaf.zza(r3, com.google.android.gms.ads.internal.util.zzbb.CREATOR);
        zzbaf.zzc(r3);
        zze(r7);
        goto L10
    }
}
