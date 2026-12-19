package com.bytedance.sdk.openadsdk;

import android.os.Binder;
import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;
import android.os.RemoteException;

/* JADX INFO: loaded from: classes2.dex */
public interface IDislikeClosedListener extends IInterface {

    public static class Default implements IDislikeClosedListener {
        public Default() {
        }

        @Override // android.os.IInterface
        public IBinder asBinder() {
            return null;
        }

        @Override // com.bytedance.sdk.openadsdk.IDislikeClosedListener
        public void onItemClickClosed() throws RemoteException {
        }
    }

    public static abstract class Stub extends Binder implements IDislikeClosedListener {

        private static class pvs implements IDislikeClosedListener {
            public static IDislikeClosedListener pvs;
            private IBinder icD;

            pvs(IBinder r1) {
                this.icD = r1;
            }

            @Override // android.os.IInterface
            public IBinder asBinder() {
                return this.icD;
            }

            @Override // com.bytedance.sdk.openadsdk.IDislikeClosedListener
            public void onItemClickClosed() throws RemoteException {
                Parcel r0 = Parcel.obtain();
                Parcel r1 = Parcel.obtain();
                r0.writeInterfaceToken("com.bytedance.sdk.openadsdk.IDislikeClosedListener");     // Catch: Throwable -> L12
                if (this.icD.transact(1, r0, r1, 0) == false) goto L6;
            L10:
                r1.readException();     // Catch: Throwable -> L12
            L8:
                r1.recycle();
                r0.recycle();
                return;
            L6:
                if (Stub.getDefaultImpl() == null) goto L10;
                Stub.getDefaultImpl().onItemClickClosed();     // Catch: Throwable -> L12
            L12:
                th = move-exception;
                r1.recycle();
                r0.recycle();
                throw th;
            }
        }

        public Stub() {
            attachInterface(this, "com.bytedance.sdk.openadsdk.IDislikeClosedListener");
        }

        public static IDislikeClosedListener asInterface(IBinder r2) {
            if (r2 != null) goto L5;
            return null;
        L5:
            IInterface r0 = r2.queryLocalInterface("com.bytedance.sdk.openadsdk.IDislikeClosedListener");
            if (r0 == null) goto L12;
            if ((r0 instanceof IDislikeClosedListener) == false) goto L12;
            return (IDislikeClosedListener) r0;
        L12:
            return new pvs(r2);
        }

        public static IDislikeClosedListener getDefaultImpl() {
            return pvs.pvs;
        }

        public static boolean setDefaultImpl(IDislikeClosedListener r1) {
            if (pvs.pvs != null) goto L7;
            if (r1 == null) goto L9;
            pvs.pvs = r1;
            return true;
        L9:
            return false;
        L7:
            return false;
        }

        @Override // android.os.IInterface
        public IBinder asBinder() {
            return this;
        }

        @Override // android.os.Binder
        public boolean onTransact(int r4, Parcel r5, Parcel r6, int r7) throws RemoteException {
            if (r4 != 1) goto L5;
            r5.enforceInterface("com.bytedance.sdk.openadsdk.IDislikeClosedListener");
            onItemClickClosed();
            r6.writeNoException();
            return true;
        L5:
            if (r4 != 1598968902) goto L7;
            r6.writeString("com.bytedance.sdk.openadsdk.IDislikeClosedListener");
            return true;
        L7:
            return super.onTransact(r4, r5, r6, r7);
        }
    }

    void onItemClickClosed() throws RemoteException;
}
