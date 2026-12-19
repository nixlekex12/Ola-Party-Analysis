package com.google.android.gms.internal.base;

import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;
import android.os.RemoteException;

/* JADX INFO: loaded from: classes3.dex */
public class zaa implements IInterface {
    private final IBinder zaa;
    private final String zab;

    protected zaa(IBinder r1, String r2) {
        this.zaa = r1;
        this.zab = r2;
    }

    @Override // android.os.IInterface
    public final IBinder asBinder() {
        return this.zaa;
    }

    protected final Parcel zaa() {
        Parcel r0 = Parcel.obtain();
        r0.writeInterfaceToken(this.zab);
        return r0;
    }

    protected final Parcel zab(int r4, Parcel r5) throws RemoteException {
        Parcel r6 = Parcel.obtain();
        this.zaa.transact(2, r5, r6, 0);     // Catch: Throwable -> L6 RuntimeException -> L8
        r6.readException();     // Catch: Throwable -> L6 RuntimeException -> L8
        r5.recycle();
        return r6;
    L6:
        th = move-exception;
        r5.recycle();
        throw th;
    L8:
        e = move-exception;
        r6.recycle();     // Catch: Throwable -> L6
        throw e;     // Catch: Throwable -> L6
    }

    protected final void zac(int r4, Parcel r5) throws RemoteException {
        Parcel r0 = Parcel.obtain();
        this.zaa.transact(r4, r5, r0, 0);     // Catch: Throwable -> L6
        r0.readException();     // Catch: Throwable -> L6
        r5.recycle();
        r0.recycle();
        return;
    L6:
        th = move-exception;
        r5.recycle();
        r0.recycle();
        throw th;
    }

    protected final void zad(int r3, Parcel r4) throws RemoteException {
        this.zaa.transact(1, r4, null, 1);     // Catch: Throwable -> L5
        r4.recycle();
        return;
    L5:
        th = move-exception;
        r4.recycle();
        throw th;
    }
}
