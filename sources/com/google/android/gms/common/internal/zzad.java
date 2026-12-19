package com.google.android.gms.common.internal;

import android.os.IBinder;
import android.os.Parcel;
import android.os.RemoteException;
import androidx.annotation.Nullable;

/* JADX INFO: loaded from: classes2.dex */
final class zzad implements IGmsServiceBroker {
    private final IBinder zza;

    zzad(IBinder r1) {
        this.zza = r1;
    }

    @Override // android.os.IInterface
    public final IBinder asBinder() {
        return this.zza;
    }

    @Override // com.google.android.gms.common.internal.IGmsServiceBroker
    public final void getService(IGmsCallbacks r4, @Nullable GetServiceRequest r5) throws RemoteException {
        Parcel r0 = Parcel.obtain();
        Parcel r1 = Parcel.obtain();
        r0.writeInterfaceToken("com.google.android.gms.common.internal.IGmsServiceBroker");     // Catch: Throwable -> L14
        if (r4 == null) goto L6;
        IBinder r6 = r4.asBinder();     // Catch: Throwable -> L14
    L7:
        r0.writeStrongBinder(r6);     // Catch: Throwable -> L14
        if (r5 == null) goto L10;
        r0.writeInt(1);     // Catch: Throwable -> L14
        zzn.zza(r5, r0, 0);     // Catch: Throwable -> L14
    L11:
        this.zza.transact(46, r0, r1, 0);     // Catch: Throwable -> L14
        r1.readException();     // Catch: Throwable -> L14
        r1.recycle();
        r0.recycle();
        return;
    L10:
        r0.writeInt(0);     // Catch: Throwable -> L14
        goto L11
    L6:
        r6 = null;
    L14:
        th = move-exception;
        r1.recycle();
        r0.recycle();
        throw th;
    }
}
