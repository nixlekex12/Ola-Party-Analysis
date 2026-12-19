package com.applovin.impl;

import android.os.Binder;
import android.os.Bundle;
import android.os.IBinder;
import android.os.Parcel;
import android.os.RemoteException;

/* JADX INFO: loaded from: classes.dex */
public abstract class k2 extends Binder {
    private static final int a = 0;

    static {
        if (yp.a < 30) goto L5;
        int r0 = cz.a();
    L6:
        a = r0;
        return;
    L5:
        r0 = 65536;
        goto L6
    }

    public static ab a(IBinder r7) {
        ab.a r0 = ab.f();
        int r3 = 1;
        int r4 = 0;
    L3:
        if (r3 == 0) goto L19;
        Parcel r5 = Parcel.obtain();
        Parcel r6 = Parcel.obtain();
        r5.writeInt(r4);     // Catch: Throwable -> L15
        r7.transact(1, r5, r6, 0);     // Catch: RemoteException -> L12 Throwable -> L15
    L7:
        int r8 = r6.readInt();     // Catch: Throwable -> L15
        if (r8 != 1) goto L11;
        r0.b((Bundle) a1.a(r6.readBundle()));     // Catch: Throwable -> L15
        r4 = r4 + 1;
        goto L7
    L11:
        r6.recycle();
        r5.recycle();
        r3 = r8;
        goto L3
    L12:
        e = move-exception;
        throw new RuntimeException(e);     // Catch: Throwable -> L15
    L15:
        th = move-exception;
        r6.recycle();
        r5.recycle();
        throw th;
    L19:
        return r0.a();
    }
}
