package com.tradplus.ads.base.util.oaid;

import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;

/* JADX INFO: loaded from: classes4.dex */
public interface SamsungInterface extends IInterface {

    public static class SamsungInterfaceImpl implements SamsungInterface {
        private IBinder binder;

        public SamsungInterfaceImpl(IBinder r1) {
            this.binder = r1;
        }

        @Override // android.os.IInterface
        public final IBinder asBinder() {
            return this.binder;
        }

        public final String getOaid() {
            Parcel r0 = Parcel.obtain();
            Parcel r1 = Parcel.obtain();
            r0.writeInterfaceToken("com.samsung.android.deviceidservice.IDeviceIdService");     // Catch: Throwable -> L5
            this.binder.transact(1, r0, r1, 0);     // Catch: Throwable -> L5
            r1.readException();     // Catch: Throwable -> L5
            String r2 = r1.readString();     // Catch: Throwable -> L5
        L7:
            r1.recycle();
            r0.recycle();
            return r2;
        L5:
            th = move-exception;
            r1.recycle();
            r0.recycle();
            th.printStackTrace();
            r2 = null;
            goto L7
        }
    }
}
