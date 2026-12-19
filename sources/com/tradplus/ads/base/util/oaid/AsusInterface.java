package com.tradplus.ads.base.util.oaid;

import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;

/* JADX INFO: loaded from: classes4.dex */
public class AsusInterface implements IInterface {
    private IBinder iBinder;

    public AsusInterface(IBinder r1) {
        this.iBinder = r1;
    }

    @Override // android.os.IInterface
    public final IBinder asBinder() {
        return this.iBinder;
    }

    public final String getOaid() {
        Parcel r0 = Parcel.obtain();
        Parcel r1 = Parcel.obtain();
        r0.writeInterfaceToken("com.asus.msa.SupplementaryDID.IDidAidlInterface");     // Catch: Throwable -> L5
        this.iBinder.transact(3, r0, r1, 0);     // Catch: Throwable -> L5
        r1.readException();     // Catch: Throwable -> L5
        String r2 = r1.readString();     // Catch: Throwable -> L5
    L7:
        r0.recycle();
        r1.recycle();
        return r2;
    L5:
        th = move-exception;
        r0.recycle();
        r1.recycle();
        th.printStackTrace();
        r2 = null;
        goto L7
    }
}
