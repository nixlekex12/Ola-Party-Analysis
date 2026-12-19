package com.google.android.a;

import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;
import android.os.RemoteException;

/* JADX INFO: loaded from: classes2.dex */
public class a implements IInterface {
    private final IBinder a;
    private final String b;

    protected a(IBinder r1, String r2) {
        this.a = r1;
        this.b = r2;
    }

    protected final Parcel a() {
        Parcel r0 = Parcel.obtain();
        r0.writeInterfaceToken(this.b);
        return r0;
    }

    protected final Parcel a(Parcel r5) throws RemoteException {
        Parcel r0 = Parcel.obtain();
        this.a.transact(1, r5, r0, 0);     // Catch: Throwable -> L6 RuntimeException -> L8
        r0.readException();     // Catch: Throwable -> L6 RuntimeException -> L8
        r5.recycle();
        return r0;
    L6:
        th = move-exception;
        r5.recycle();
        throw th;
    L8:
        e = move-exception;
        r0.recycle();     // Catch: Throwable -> L6
        throw e;     // Catch: Throwable -> L6
    }

    @Override // android.os.IInterface
    public final IBinder asBinder() {
        return this.a;
    }
}
