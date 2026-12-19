package com.tradplus.ads.base.util.oaid;

import android.os.Binder;
import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;

/* JADX INFO: loaded from: classes4.dex */
public interface OppoOaidInterface extends IInterface {

    public static abstract class OppoOaidBinder extends Binder implements OppoOaidInterface {

        public static class OppoOaidInterfaceImpl implements OppoOaidInterface {
            public IBinder iBinder;

            public OppoOaidInterfaceImpl(IBinder r1) {
                this.iBinder = r1;
            }

            @Override // android.os.IInterface
            public final IBinder asBinder() {
                return this.iBinder;
            }

            public final String getOaid(String r4, String r5, String r6) {
                Parcel r0 = Parcel.obtain();
                Parcel r1 = Parcel.obtain();
                r0.writeInterfaceToken("com.heytap.openid.IOpenID");     // Catch: Throwable -> L5 Exception -> L7
                r0.writeString(r4);     // Catch: Throwable -> L5 Exception -> L7
                r0.writeString(r5);     // Catch: Throwable -> L5 Exception -> L7
                r0.writeString(r6);     // Catch: Throwable -> L5 Exception -> L7
                this.iBinder.transact(1, r0, r1, 0);     // Catch: Throwable -> L5 Exception -> L7
                r1.readException();     // Catch: Throwable -> L5 Exception -> L7
                String r7 = r1.readString();     // Catch: Throwable -> L5 Exception -> L7
                r0.recycle();
                r1.recycle();
                return r7;
            L7:
                e = move-exception;
                e.printStackTrace();     // Catch: Throwable -> L5
                r0.recycle();
                r1.recycle();
                return null;
            L5:
                th = move-exception;
                r0.recycle();
                r1.recycle();
                throw th;
            }
        }

        public OppoOaidBinder() {
        }

        public static OppoOaidInterface getOppoOaidInterface(IBinder r3) {
            if (r3 != null) goto L15;
            return null;
        L15:
            IInterface r1 = r3.queryLocalInterface("com.heytap.openid.IOpenID");     // Catch: Throwable -> L12
            if (r1 == null) goto L11;
            if ((r1 instanceof OppoOaidInterface) == false) goto L11;
            return (OppoOaidInterface) r1;
        L11:
            return new OppoOaidInterfaceImpl(r3);
        L12:
            th = move-exception;
            th.printStackTrace();
            return null;
        }
    }
}
