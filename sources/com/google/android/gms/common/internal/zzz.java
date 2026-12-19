package com.google.android.gms.common.internal;

import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;
import android.os.RemoteException;
import com.google.android.gms.dynamic.IObjectWrapper;

/* JADX INFO: loaded from: classes2.dex */
public abstract class zzz extends com.google.android.gms.internal.common.zzb implements zzaa {
    public zzz() {
        super("com.google.android.gms.common.internal.ICertData");
    }

    public static zzaa zzg(IBinder r2) {
        IInterface r0 = r2.queryLocalInterface("com.google.android.gms.common.internal.ICertData");
        if ((r0 instanceof zzaa) == false) goto L7;
        return (zzaa) r0;
    L7:
        return new zzy(r2);
    }

    @Override // com.google.android.gms.internal.common.zzb
    protected final boolean zza(int r1, Parcel r2, Parcel r3, int r4) throws RemoteException {
        if (r1 != 1) goto L5;
        IObjectWrapper r5 = zzd();
        r3.writeNoException();
        com.google.android.gms.internal.common.zzc.zze(r3, r5);
    L10:
        return true;
    L5:
        if (r1 == 2) goto L8;
        return false;
    L8:
        int r6 = zzc();
        r3.writeNoException();
        r3.writeInt(r6);
        goto L10
    }
}
