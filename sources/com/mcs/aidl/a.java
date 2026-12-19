package com.mcs.aidl;

import android.os.Bundle;
import android.os.IBinder;
import android.os.Parcel;

/* JADX INFO: loaded from: classes4.dex */
class a implements c {
    private IBinder a;

    a(IBinder r1) {
        this.a = r1;
    }

    @Override // android.os.IInterface
    public IBinder asBinder() {
        return this.a;
    }

    @Override // com.mcs.aidl.c
    public void q(Bundle r5) {
        Parcel r0 = Parcel.obtain();
        Parcel r1 = Parcel.obtain();
        r0.writeInterfaceToken("com.mcs.aidl.IMcsSdkService");     // Catch: Throwable -> L10
        if (r5 == null) goto L6;
        r0.writeInt(1);     // Catch: Throwable -> L10
        r5.writeToParcel(r0, 0);     // Catch: Throwable -> L10
    L7:
        this.a.transact(1, r0, r1, 0);     // Catch: Throwable -> L10
        r1.readException();     // Catch: Throwable -> L10
        r1.recycle();
        r0.recycle();
        return;
    L6:
        r0.writeInt(0);     // Catch: Throwable -> L10
    L10:
        th = move-exception;
        r1.recycle();
        r0.recycle();
        throw th;
    }
}
