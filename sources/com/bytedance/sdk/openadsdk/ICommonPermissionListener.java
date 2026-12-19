package com.bytedance.sdk.openadsdk;

import android.os.Binder;
import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;
import android.os.RemoteException;

/* JADX INFO: loaded from: classes2.dex */
public interface ICommonPermissionListener extends IInterface {

    public static class Default implements ICommonPermissionListener {
        public Default() {
        }

        @Override // android.os.IInterface
        public IBinder asBinder() {
            return null;
        }

        @Override // com.bytedance.sdk.openadsdk.ICommonPermissionListener
        public void onDenied(String r1) throws RemoteException {
        }

        @Override // com.bytedance.sdk.openadsdk.ICommonPermissionListener
        public void onGranted() throws RemoteException {
        }
    }

    public static abstract class Stub extends Binder implements ICommonPermissionListener {

        private static class pvs implements ICommonPermissionListener {
            public static ICommonPermissionListener pvs;
            private IBinder icD;

            pvs(IBinder r1) {
                this.icD = r1;
            }

            @Override // android.os.IInterface
            public IBinder asBinder() {
                return this.icD;
            }

            @Override // com.bytedance.sdk.openadsdk.ICommonPermissionListener
            public void onDenied(String r6) throws RemoteException {
                Parcel r0 = Parcel.obtain();
                Parcel r1 = Parcel.obtain();
                r0.writeInterfaceToken("com.bytedance.sdk.openadsdk.ICommonPermissionListener");     // Catch: Throwable -> L12
                r0.writeString(r6);     // Catch: Throwable -> L12
                if (this.icD.transact(2, r0, r1, 0) == false) goto L6;
            L10:
                r1.readException();     // Catch: Throwable -> L12
            L8:
                r1.recycle();
                r0.recycle();
                return;
            L6:
                if (Stub.getDefaultImpl() == null) goto L10;
                Stub.getDefaultImpl().onDenied(r6);     // Catch: Throwable -> L12
            L12:
                th = move-exception;
                r1.recycle();
                r0.recycle();
                throw th;
            }

            @Override // com.bytedance.sdk.openadsdk.ICommonPermissionListener
            public void onGranted() throws RemoteException {
                Parcel r0 = Parcel.obtain();
                Parcel r1 = Parcel.obtain();
                r0.writeInterfaceToken("com.bytedance.sdk.openadsdk.ICommonPermissionListener");     // Catch: Throwable -> L12
                if (this.icD.transact(1, r0, r1, 0) == false) goto L6;
            L10:
                r1.readException();     // Catch: Throwable -> L12
            L8:
                r1.recycle();
                r0.recycle();
                return;
            L6:
                if (Stub.getDefaultImpl() == null) goto L10;
                Stub.getDefaultImpl().onGranted();     // Catch: Throwable -> L12
            L12:
                th = move-exception;
                r1.recycle();
                r0.recycle();
                throw th;
            }
        }

        public Stub() {
            attachInterface(this, "com.bytedance.sdk.openadsdk.ICommonPermissionListener");
        }

        public static ICommonPermissionListener asInterface(IBinder r2) {
            if (r2 != null) goto L5;
            return null;
        L5:
            IInterface r0 = r2.queryLocalInterface("com.bytedance.sdk.openadsdk.ICommonPermissionListener");
            if (r0 == null) goto L12;
            if ((r0 instanceof ICommonPermissionListener) == false) goto L12;
            return (ICommonPermissionListener) r0;
        L12:
            return new pvs(r2);
        }

        public static ICommonPermissionListener getDefaultImpl() {
            return pvs.pvs;
        }

        public static boolean setDefaultImpl(ICommonPermissionListener r1) {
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
            r5.enforceInterface("com.bytedance.sdk.openadsdk.ICommonPermissionListener");
            onGranted();
        L13:
            r6.writeNoException();
            return true;
        L5:
            if (r4 != 2) goto L7;
            r5.enforceInterface("com.bytedance.sdk.openadsdk.ICommonPermissionListener");
            onDenied(r5.readString());
            goto L13
        L7:
            if (r4 != 1598968902) goto L9;
            r6.writeString("com.bytedance.sdk.openadsdk.ICommonPermissionListener");
            return true;
        L9:
            return super.onTransact(r4, r5, r6, r7);
        }
    }

    void onDenied(String r1) throws RemoteException;

    void onGranted() throws RemoteException;
}
