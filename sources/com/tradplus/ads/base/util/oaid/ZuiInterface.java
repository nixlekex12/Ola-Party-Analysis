package com.tradplus.ads.base.util.oaid;

import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;

/* JADX INFO: loaded from: classes4.dex */
public interface ZuiInterface extends IInterface {

    public static class ZuiInterfaceImpl implements ZuiInterface {
        private IBinder iBinder;

        public ZuiInterfaceImpl(IBinder r1) {
            this.iBinder = r1;
        }

        @Override // android.os.IInterface
        public final IBinder asBinder() {
            return null;
        }

        @Override // com.tradplus.ads.base.util.oaid.ZuiInterface
        public final String getOaid() {
            Parcel r0 = Parcel.obtain();
            Parcel r1 = Parcel.obtain();
            r0.writeInterfaceToken("com.zui.deviceidservice.IDeviceidInterface");     // Catch: Throwable -> L6 Exception -> L8
            this.iBinder.transact(1, r0, r1, 0);     // Catch: Throwable -> L6 Exception -> L8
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

        @Override // com.tradplus.ads.base.util.oaid.ZuiInterface
        public final String getOaid(String r5) {
            Parcel r6 = Parcel.obtain();
            Parcel r0 = Parcel.obtain();
            r6.writeInterfaceToken("com.zui.deviceidservice.IDeviceidInterface");     // Catch: Throwable -> L6 Exception -> L8
            this.iBinder.transact(4, r6, r0, 0);     // Catch: Throwable -> L6 Exception -> L8
            r0.readException();     // Catch: Throwable -> L6 Exception -> L8
            String r1 = r0.readString();     // Catch: Throwable -> L6 Exception -> L8
            r0.recycle();
            r6.recycle();
            return r1;
        L6:
            th = move-exception;
            r0.recycle();
            r6.recycle();
            throw th;
        L8:
            e = move-exception;
            e.printStackTrace();     // Catch: Throwable -> L6
            r0.recycle();
            r6.recycle();
            return null;
        }
    }

    String getOaid();

    String getOaid(String r1);
}
