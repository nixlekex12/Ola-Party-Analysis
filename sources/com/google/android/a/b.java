package com.google.android.a;

import android.os.Binder;
import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;
import android.os.RemoteException;

/* JADX INFO: loaded from: classes2.dex */
public class b extends Binder implements IInterface {
    protected b(String r1) {
        attachInterface(this, r1);
    }

    @Override // android.os.IInterface
    public final IBinder asBinder() {
        return this;
    }

    @Override // android.os.Binder
    public final boolean onTransact(int r1, Parcel r2, Parcel r3, int r4) throws RemoteException {
        throw null;
    }
}
