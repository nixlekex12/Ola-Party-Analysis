package com.google.android.gms.ads.internal.util;

import android.os.Parcel;
import android.os.RemoteException;
import com.google.android.gms.dynamic.IObjectWrapper;
import com.google.android.gms.internal.ads.zzbae;
import com.google.android.gms.internal.ads.zzbaf;

/* JADX INFO: loaded from: classes2.dex */
public abstract class zzbs extends zzbae implements zzbt {
    public zzbs() {
        super("com.google.android.gms.ads.internal.util.IWorkManagerUtil");
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.google.android.gms.internal.ads.zzbae
    protected final boolean zzdF(int r3, Parcel r4, Parcel r5, int r6) throws RemoteException {
        if (r3 != 1) goto L5;
        IObjectWrapper r7 = IObjectWrapper.Stub.asInterface(r4.readStrongBinder());
        String r0 = r4.readString();
        String r1 = r4.readString();
        zzbaf.zzc(r4);
        int r8 = zzf(r7, r0, r1);
    L13:
        r5.writeNoException();
        r5.writeInt(r8);
    L14:
        return true;
    L5:
        if (r3 != 2) goto L7;
        IObjectWrapper r9 = IObjectWrapper.Stub.asInterface(r4.readStrongBinder());
        zzbaf.zzc(r4);
        zze(r9);
        r5.writeNoException();
        goto L14
    L7:
        if (r3 == 3) goto L10;
        return false;
    L10:
        IObjectWrapper r10 = IObjectWrapper.Stub.asInterface(r4.readStrongBinder());
        com.google.android.gms.ads.internal.offline.buffering.zza r2 = (com.google.android.gms.ads.internal.offline.buffering.zza) zzbaf.zza(r4, com.google.android.gms.ads.internal.offline.buffering.zza.CREATOR);
        zzbaf.zzc(r4);
        r8 = zzg(r10, r2);
        goto L13
    }
}
