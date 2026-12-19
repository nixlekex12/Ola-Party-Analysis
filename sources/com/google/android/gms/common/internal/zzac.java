package com.google.android.gms.common.internal;

import android.os.Bundle;
import android.os.IBinder;
import android.os.Parcel;
import android.os.RemoteException;

/* JADX INFO: loaded from: classes2.dex */
public abstract class zzac extends com.google.android.gms.internal.common.zzb implements IGmsCallbacks {
    public zzac() {
        super("com.google.android.gms.common.internal.IGmsCallbacks");
    }

    @Override // com.google.android.gms.internal.common.zzb
    protected final boolean zza(int r3, Parcel r4, Parcel r5, int r6) throws RemoteException {
        if (r3 != 1) goto L5;
        int r7 = r4.readInt();
        IBinder r0 = r4.readStrongBinder();
        Bundle r1 = (Bundle) com.google.android.gms.internal.common.zzc.zza(r4, Bundle.CREATOR);
        com.google.android.gms.internal.common.zzc.zzb(r4);
        onPostInitComplete(r7, r0, r1);
    L13:
        r5.writeNoException();
        return true;
    L5:
        if (r3 != 2) goto L7;
        int r8 = r4.readInt();
        Bundle r2 = (Bundle) com.google.android.gms.internal.common.zzc.zza(r4, Bundle.CREATOR);
        com.google.android.gms.internal.common.zzc.zzb(r4);
        zzb(r8, r2);
        goto L13
    L7:
        if (r3 == 3) goto L10;
        return false;
    L10:
        int r9 = r4.readInt();
        IBinder r10 = r4.readStrongBinder();
        zzk r11 = (zzk) com.google.android.gms.internal.common.zzc.zza(r4, zzk.CREATOR);
        com.google.android.gms.internal.common.zzc.zzb(r4);
        zzc(r9, r10, r11);
        goto L13
    }
}
