package com.bytedance.sdk.openadsdk;

import android.os.Binder;
import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;
import android.os.RemoteException;

/* JADX INFO: loaded from: classes2.dex */
public interface IRewardAdInteractionListener extends IInterface {

    public static class Default implements IRewardAdInteractionListener {
        public Default() {
        }

        @Override // android.os.IInterface
        public IBinder asBinder() {
            return null;
        }

        @Override // com.bytedance.sdk.openadsdk.IRewardAdInteractionListener
        public void onAdClose() throws RemoteException {
        }

        @Override // com.bytedance.sdk.openadsdk.IRewardAdInteractionListener
        public void onAdShow() throws RemoteException {
        }

        @Override // com.bytedance.sdk.openadsdk.IRewardAdInteractionListener
        public void onAdVideoBarClick() throws RemoteException {
        }

        @Override // com.bytedance.sdk.openadsdk.IRewardAdInteractionListener
        public void onDestroy() throws RemoteException {
        }

        @Override // com.bytedance.sdk.openadsdk.IRewardAdInteractionListener
        public void onRewardVerify(boolean r1, int r2, String r3, int r4, String r5) throws RemoteException {
        }
    }

    public static abstract class Stub extends Binder implements IRewardAdInteractionListener {

        private static class pvs implements IRewardAdInteractionListener {
            public static IRewardAdInteractionListener pvs;
            private IBinder icD;

            pvs(IBinder r1) {
                this.icD = r1;
            }

            @Override // android.os.IInterface
            public IBinder asBinder() {
                return this.icD;
            }

            @Override // com.bytedance.sdk.openadsdk.IRewardAdInteractionListener
            public void onAdClose() throws RemoteException {
                Parcel r0 = Parcel.obtain();
                Parcel r1 = Parcel.obtain();
                r0.writeInterfaceToken("com.bytedance.sdk.openadsdk.IRewardAdInteractionListener");     // Catch: Throwable -> L12
                if (this.icD.transact(4, r0, r1, 0) == false) goto L6;
            L10:
                r1.readException();     // Catch: Throwable -> L12
            L8:
                r1.recycle();
                r0.recycle();
                return;
            L6:
                if (Stub.getDefaultImpl() == null) goto L10;
                Stub.getDefaultImpl().onAdClose();     // Catch: Throwable -> L12
            L12:
                th = move-exception;
                r1.recycle();
                r0.recycle();
                throw th;
            }

            @Override // com.bytedance.sdk.openadsdk.IRewardAdInteractionListener
            public void onAdShow() throws RemoteException {
                Parcel r0 = Parcel.obtain();
                Parcel r1 = Parcel.obtain();
                r0.writeInterfaceToken("com.bytedance.sdk.openadsdk.IRewardAdInteractionListener");     // Catch: Throwable -> L12
                if (this.icD.transact(2, r0, r1, 0) == false) goto L6;
            L10:
                r1.readException();     // Catch: Throwable -> L12
            L8:
                r1.recycle();
                r0.recycle();
                return;
            L6:
                if (Stub.getDefaultImpl() == null) goto L10;
                Stub.getDefaultImpl().onAdShow();     // Catch: Throwable -> L12
            L12:
                th = move-exception;
                r1.recycle();
                r0.recycle();
                throw th;
            }

            @Override // com.bytedance.sdk.openadsdk.IRewardAdInteractionListener
            public void onAdVideoBarClick() throws RemoteException {
                Parcel r0 = Parcel.obtain();
                Parcel r1 = Parcel.obtain();
                r0.writeInterfaceToken("com.bytedance.sdk.openadsdk.IRewardAdInteractionListener");     // Catch: Throwable -> L12
                if (this.icD.transact(3, r0, r1, 0) == false) goto L6;
            L10:
                r1.readException();     // Catch: Throwable -> L12
            L8:
                r1.recycle();
                r0.recycle();
                return;
            L6:
                if (Stub.getDefaultImpl() == null) goto L10;
                Stub.getDefaultImpl().onAdVideoBarClick();     // Catch: Throwable -> L12
            L12:
                th = move-exception;
                r1.recycle();
                r0.recycle();
                throw th;
            }

            @Override // com.bytedance.sdk.openadsdk.IRewardAdInteractionListener
            public void onDestroy() throws RemoteException {
                Parcel r0 = Parcel.obtain();
                Parcel r1 = Parcel.obtain();
                r0.writeInterfaceToken("com.bytedance.sdk.openadsdk.IRewardAdInteractionListener");     // Catch: Throwable -> L12
                if (this.icD.transact(1, r0, r1, 0) == false) goto L6;
            L10:
                r1.readException();     // Catch: Throwable -> L12
            L8:
                r1.recycle();
                r0.recycle();
                return;
            L6:
                if (Stub.getDefaultImpl() == null) goto L10;
                Stub.getDefaultImpl().onDestroy();     // Catch: Throwable -> L12
            L12:
                th = move-exception;
                r1.recycle();
                r0.recycle();
                throw th;
            }

            @Override // com.bytedance.sdk.openadsdk.IRewardAdInteractionListener
            public void onRewardVerify(boolean r10, int r11, String r12, int r13, String r14) throws RemoteException {
                Parcel r0 = Parcel.obtain();
                Parcel r1 = Parcel.obtain();
                r0.writeInterfaceToken("com.bytedance.sdk.openadsdk.IRewardAdInteractionListener");     // Catch: Throwable -> L16
                if (r10 == false) goto L6;
                int r3 = 1;
            L7:
                r0.writeInt(r3);     // Catch: Throwable -> L16
                r0.writeInt(r11);     // Catch: Throwable -> L16
                r0.writeString(r12);     // Catch: Throwable -> L16
                r0.writeInt(r13);     // Catch: Throwable -> L16
                r0.writeString(r14);     // Catch: Throwable -> L16
                if (this.icD.transact(5, r0, r1, 0) == false) goto L10;
            L14:
                r1.readException();     // Catch: Throwable -> L16
            L12:
                r1.recycle();
                r0.recycle();
                return;
            L10:
                if (Stub.getDefaultImpl() == null) goto L14;
                Stub.getDefaultImpl().onRewardVerify(r10, r11, r12, r13, r14);     // Catch: Throwable -> L16
                goto L12
            L6:
                r3 = 0;
            L16:
                th = move-exception;
                r1.recycle();
                r0.recycle();
                throw th;
            }
        }

        public Stub() {
            attachInterface(this, "com.bytedance.sdk.openadsdk.IRewardAdInteractionListener");
        }

        public static IRewardAdInteractionListener asInterface(IBinder r2) {
            if (r2 != null) goto L5;
            return null;
        L5:
            IInterface r0 = r2.queryLocalInterface("com.bytedance.sdk.openadsdk.IRewardAdInteractionListener");
            if (r0 == null) goto L12;
            if ((r0 instanceof IRewardAdInteractionListener) == false) goto L12;
            return (IRewardAdInteractionListener) r0;
        L12:
            return new pvs(r2);
        }

        public static IRewardAdInteractionListener getDefaultImpl() {
            return pvs.pvs;
        }

        public static boolean setDefaultImpl(IRewardAdInteractionListener r1) {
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
        public boolean onTransact(int r8, Parcel r9, Parcel r10, int r11) throws RemoteException {
            if (r8 != 1) goto L5;
            r9.enforceInterface("com.bytedance.sdk.openadsdk.IRewardAdInteractionListener");
            onDestroy();
        L23:
            r10.writeNoException();
            return true;
        L5:
            if (r8 != 2) goto L7;
            r9.enforceInterface("com.bytedance.sdk.openadsdk.IRewardAdInteractionListener");
            onAdShow();
            goto L23
        L7:
            if (r8 != 3) goto L9;
            r9.enforceInterface("com.bytedance.sdk.openadsdk.IRewardAdInteractionListener");
            onAdVideoBarClick();
            goto L23
        L9:
            if (r8 != 4) goto L11;
            r9.enforceInterface("com.bytedance.sdk.openadsdk.IRewardAdInteractionListener");
            onAdClose();
            goto L23
        L11:
            if (r8 != 5) goto L13;
            r9.enforceInterface("com.bytedance.sdk.openadsdk.IRewardAdInteractionListener");
            if (r9.readInt() == 0) goto L21;
            boolean r2 = true;
        L22:
            onRewardVerify(r2, r9.readInt(), r9.readString(), r9.readInt(), r9.readString());
            goto L23
        L21:
            r2 = false;
            goto L22
        L13:
            if (r8 != 1598968902) goto L15;
            r10.writeString("com.bytedance.sdk.openadsdk.IRewardAdInteractionListener");
            return true;
        L15:
            return super.onTransact(r8, r9, r10, r11);
        }
    }

    void onAdClose() throws RemoteException;

    void onAdShow() throws RemoteException;

    void onAdVideoBarClick() throws RemoteException;

    void onDestroy() throws RemoteException;

    void onRewardVerify(boolean r1, int r2, String r3, int r4, String r5) throws RemoteException;
}
