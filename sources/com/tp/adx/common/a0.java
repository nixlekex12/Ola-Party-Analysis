package com.tp.adx.common;

import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;

/* JADX INFO: loaded from: classes4.dex */
public interface a0 extends IInterface {

    public static class a implements a0 {
        public IBinder a;

        public a(IBinder r1) {
            this.a = r1;
        }

        @Override // android.os.IInterface
        public final IBinder asBinder() {
            return null;
        }

        public final String b() {
            Parcel r0 = Parcel.obtain();
            Parcel r1 = Parcel.obtain();
            r0.writeInterfaceToken("com.zui.deviceidservice.IDeviceidInterface");     // Catch: Throwable -> L6 Exception -> L8
            this.a.transact(1, r0, r1, 0);     // Catch: Throwable -> L6 Exception -> L8
            r1.readException();     // Catch: Throwable -> L6 Exception -> L8
            String r2 = r1.readString();     // Catch: Throwable -> L6 Exception -> L8
            r1.recycle();
            r0.recycle();
            return r2;
        L6:
            th = move-exception;
            r1.recycle();
            r0.recycle();
            throw th;
        L8:
            e = move-exception;
            e.printStackTrace();     // Catch: Throwable -> L6
            r1.recycle();
            r0.recycle();
            return null;
        }
    }
}
