package com.google.android.gms.internal.p000authapi;

import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;
import android.os.RemoteException;

/* JADX INFO: loaded from: classes3.dex */
public class zba implements IInterface {
    private final IBinder zba;
    private final String zbb;

    protected zba(IBinder r1, String r2) {
        this.zba = r1;
        this.zbb = r2;
    }

    @Override // android.os.IInterface
    public final IBinder asBinder() {
        return this.zba;
    }

    protected final Parcel zba() {
        Parcel r0 = Parcel.obtain();
        r0.writeInterfaceToken(this.zbb);
        return r0;
    }

    protected final void zbb(int r4, Parcel r5) throws RemoteException {
        Parcel r0 = Parcel.obtain();
        this.zba.transact(r4, r5, r0, 0);     // Catch: Throwable -> L6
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
}
