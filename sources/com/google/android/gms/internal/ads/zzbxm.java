package com.google.android.gms.internal.ads;

import android.os.Parcel;
import android.os.ParcelFileDescriptor;
import android.os.RemoteException;

/* JADX INFO: loaded from: classes3.dex */
public abstract class zzbxm extends zzbae implements zzbxn {
    public zzbxm() {
        super("com.google.android.gms.ads.internal.request.INonagonStreamingResponseListener");
    }

    @Override // com.google.android.gms.internal.ads.zzbae
    protected final boolean zzdF(int r2, Parcel r3, Parcel r4, int r5) throws RemoteException {
        if (r2 != 1) goto L5;
        ParcelFileDescriptor r6 = (ParcelFileDescriptor) zzbaf.zza(r3, ParcelFileDescriptor.CREATOR);
        zzbaf.zzc(r3);
        zzf(r6);
    L13:
        r4.writeNoException();
        return true;
    L5:
        if (r2 != 2) goto L7;
        com.google.android.gms.ads.internal.util.zzbb r7 = (com.google.android.gms.ads.internal.util.zzbb) zzbaf.zza(r3, com.google.android.gms.ads.internal.util.zzbb.CREATOR);
        zzbaf.zzc(r3);
        zze(r7);
        goto L13
    L7:
        if (r2 == 3) goto L10;
        return false;
    L10:
        ParcelFileDescriptor r8 = (ParcelFileDescriptor) zzbaf.zza(r3, ParcelFileDescriptor.CREATOR);
        zzbxu r0 = (zzbxu) zzbaf.zza(r3, zzbxu.CREATOR);
        zzbaf.zzc(r3);
        zzg(r8, r0);
        goto L13
    }
}
