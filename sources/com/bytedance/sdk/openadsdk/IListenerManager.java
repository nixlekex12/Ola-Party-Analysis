package com.bytedance.sdk.openadsdk;

import android.os.Binder;
import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;
import android.os.RemoteException;

/* JADX INFO: loaded from: classes2.dex */
public interface IListenerManager extends IInterface {

    public static class Default implements IListenerManager {
        public Default() {
        }

        @Override // android.os.IInterface
        public IBinder asBinder() {
            return null;
        }

        @Override // com.bytedance.sdk.openadsdk.IListenerManager
        public void broadcastDialogListener(String r1, int r2) throws RemoteException {
        }

        @Override // com.bytedance.sdk.openadsdk.IListenerManager
        public void broadcastPermissionListener(String r1, String r2) throws RemoteException {
        }

        @Override // com.bytedance.sdk.openadsdk.IListenerManager
        public void executeAppOpenAdCallback(String r1, String r2) throws RemoteException {
        }

        @Override // com.bytedance.sdk.openadsdk.IListenerManager
        public void executeDisLikeClosedCallback(String r1, String r2) throws RemoteException {
        }

        @Override // com.bytedance.sdk.openadsdk.IListenerManager
        public void executeFullVideoCallback(String r1, String r2) throws RemoteException {
        }

        @Override // com.bytedance.sdk.openadsdk.IListenerManager
        public void executeRewardVideoCallback(String r1, String r2, boolean r3, int r4, String r5, int r6, String r7) throws RemoteException {
        }

        @Override // com.bytedance.sdk.openadsdk.IListenerManager
        public void registerAppOpenAdListener(String r1, IAppOpenAdInteractionListener r2) throws RemoteException {
        }

        @Override // com.bytedance.sdk.openadsdk.IListenerManager
        public void registerDialogListener(String r1, ICommonDialogListener r2) throws RemoteException {
        }

        @Override // com.bytedance.sdk.openadsdk.IListenerManager
        public void registerDisLikeClosedListener(String r1, IDislikeClosedListener r2) throws RemoteException {
        }

        @Override // com.bytedance.sdk.openadsdk.IListenerManager
        public void registerFullVideoListener(String r1, IFullScreenVideoAdInteractionListener r2) throws RemoteException {
        }

        @Override // com.bytedance.sdk.openadsdk.IListenerManager
        public void registerPermissionListener(String r1, ICommonPermissionListener r2) throws RemoteException {
        }

        @Override // com.bytedance.sdk.openadsdk.IListenerManager
        public void registerRewardVideoListener(String r1, IRewardAdInteractionListener r2) throws RemoteException {
        }

        @Override // com.bytedance.sdk.openadsdk.IListenerManager
        public void unregisterDisLikeClosedListener(String r1) throws RemoteException {
        }
    }

    public static abstract class Stub extends Binder implements IListenerManager {

        private static class pvs implements IListenerManager {
            public static IListenerManager pvs;
            private IBinder icD;

            pvs(IBinder r1) {
                this.icD = r1;
            }

            @Override // android.os.IInterface
            public IBinder asBinder() {
                return this.icD;
            }

            @Override // com.bytedance.sdk.openadsdk.IListenerManager
            public void broadcastDialogListener(String r6, int r7) throws RemoteException {
                Parcel r0 = Parcel.obtain();
                Parcel r1 = Parcel.obtain();
                r0.writeInterfaceToken("com.bytedance.sdk.openadsdk.IListenerManager");     // Catch: Throwable -> L12
                r0.writeString(r6);     // Catch: Throwable -> L12
                r0.writeInt(r7);     // Catch: Throwable -> L12
                if (this.icD.transact(6, r0, r1, 0) == false) goto L6;
            L10:
                r1.readException();     // Catch: Throwable -> L12
            L8:
                r1.recycle();
                r0.recycle();
                return;
            L6:
                if (Stub.getDefaultImpl() == null) goto L10;
                Stub.getDefaultImpl().broadcastDialogListener(r6, r7);     // Catch: Throwable -> L12
            L12:
                th = move-exception;
                r1.recycle();
                r0.recycle();
                throw th;
            }

            @Override // com.bytedance.sdk.openadsdk.IListenerManager
            public void broadcastPermissionListener(String r6, String r7) throws RemoteException {
                Parcel r0 = Parcel.obtain();
                Parcel r1 = Parcel.obtain();
                r0.writeInterfaceToken("com.bytedance.sdk.openadsdk.IListenerManager");     // Catch: Throwable -> L12
                r0.writeString(r6);     // Catch: Throwable -> L12
                r0.writeString(r7);     // Catch: Throwable -> L12
                if (this.icD.transact(8, r0, r1, 0) == false) goto L6;
            L10:
                r1.readException();     // Catch: Throwable -> L12
            L8:
                r1.recycle();
                r0.recycle();
                return;
            L6:
                if (Stub.getDefaultImpl() == null) goto L10;
                Stub.getDefaultImpl().broadcastPermissionListener(r6, r7);     // Catch: Throwable -> L12
            L12:
                th = move-exception;
                r1.recycle();
                r0.recycle();
                throw th;
            }

            @Override // com.bytedance.sdk.openadsdk.IListenerManager
            public void executeAppOpenAdCallback(String r6, String r7) throws RemoteException {
                Parcel r0 = Parcel.obtain();
                Parcel r1 = Parcel.obtain();
                r0.writeInterfaceToken("com.bytedance.sdk.openadsdk.IListenerManager");     // Catch: Throwable -> L12
                r0.writeString(r6);     // Catch: Throwable -> L12
                r0.writeString(r7);     // Catch: Throwable -> L12
                if (this.icD.transact(13, r0, r1, 0) == false) goto L6;
            L10:
                r1.readException();     // Catch: Throwable -> L12
            L8:
                r1.recycle();
                r0.recycle();
                return;
            L6:
                if (Stub.getDefaultImpl() == null) goto L10;
                Stub.getDefaultImpl().executeAppOpenAdCallback(r6, r7);     // Catch: Throwable -> L12
            L12:
                th = move-exception;
                r1.recycle();
                r0.recycle();
                throw th;
            }

            @Override // com.bytedance.sdk.openadsdk.IListenerManager
            public void executeDisLikeClosedCallback(String r6, String r7) throws RemoteException {
                Parcel r0 = Parcel.obtain();
                Parcel r1 = Parcel.obtain();
                r0.writeInterfaceToken("com.bytedance.sdk.openadsdk.IListenerManager");     // Catch: Throwable -> L12
                r0.writeString(r6);     // Catch: Throwable -> L12
                r0.writeString(r7);     // Catch: Throwable -> L12
                if (this.icD.transact(11, r0, r1, 0) == false) goto L6;
            L10:
                r1.readException();     // Catch: Throwable -> L12
            L8:
                r1.recycle();
                r0.recycle();
                return;
            L6:
                if (Stub.getDefaultImpl() == null) goto L10;
                Stub.getDefaultImpl().executeDisLikeClosedCallback(r6, r7);     // Catch: Throwable -> L12
            L12:
                th = move-exception;
                r1.recycle();
                r0.recycle();
                throw th;
            }

            @Override // com.bytedance.sdk.openadsdk.IListenerManager
            public void executeFullVideoCallback(String r6, String r7) throws RemoteException {
                Parcel r0 = Parcel.obtain();
                Parcel r1 = Parcel.obtain();
                r0.writeInterfaceToken("com.bytedance.sdk.openadsdk.IListenerManager");     // Catch: Throwable -> L12
                r0.writeString(r6);     // Catch: Throwable -> L12
                r0.writeString(r7);     // Catch: Throwable -> L12
                if (this.icD.transact(4, r0, r1, 0) == false) goto L6;
            L10:
                r1.readException();     // Catch: Throwable -> L12
            L8:
                r1.recycle();
                r0.recycle();
                return;
            L6:
                if (Stub.getDefaultImpl() == null) goto L10;
                Stub.getDefaultImpl().executeFullVideoCallback(r6, r7);     // Catch: Throwable -> L12
            L12:
                th = move-exception;
                r1.recycle();
                r0.recycle();
                throw th;
            }

            @Override // com.bytedance.sdk.openadsdk.IListenerManager
            public void executeRewardVideoCallback(String r13, String r14, boolean r15, int r16, String r17, int r18, String r19) throws RemoteException {
                Parcel r1 = Parcel.obtain();
                Parcel r2 = Parcel.obtain();
                r1.writeInterfaceToken("com.bytedance.sdk.openadsdk.IListenerManager");     // Catch: Throwable -> L20
                r1.writeString(r13);     // Catch: Throwable -> L20
                r1.writeString(r14);     // Catch: Throwable -> L20
                if (r15 == false) goto L6;
                int r4 = 1;
            L7:
                r1.writeInt(r4);     // Catch: Throwable -> L20
                r1.writeInt(r16);     // Catch: Throwable -> L20
                r1.writeString(r17);     // Catch: Throwable -> L20
                r1.writeInt(r18);     // Catch: Throwable -> L20
                r1.writeString(r19);     // Catch: Throwable -> L20
            L18:
                th = th;
            L22:
                r2.recycle();
                r1.recycle();
                throw th;
            L10:
                if (this.icD.transact(2, r1, r2, 0) == false) goto L12;
            L16:
                r2.readException();     // Catch: Throwable -> L18
            L14:
                r2.recycle();
                r1.recycle();
                return;
            L12:
                if (Stub.getDefaultImpl() == null) goto L16;
                Stub.getDefaultImpl().executeRewardVideoCallback(r13, r14, r15, r16, r17, r18, r19);     // Catch: Throwable -> L18
                goto L14
            L6:
                r4 = 0;
            L20:
                th = th;
                goto L22
            }

            @Override // com.bytedance.sdk.openadsdk.IListenerManager
            public void registerAppOpenAdListener(String r6, IAppOpenAdInteractionListener r7) throws RemoteException {
                Parcel r0 = Parcel.obtain();
                Parcel r1 = Parcel.obtain();
                r0.writeInterfaceToken("com.bytedance.sdk.openadsdk.IListenerManager");     // Catch: Throwable -> L16
                r0.writeString(r6);     // Catch: Throwable -> L16
                if (r7 == null) goto L6;
                IBinder r2 = r7.asBinder();     // Catch: Throwable -> L16
            L7:
                r0.writeStrongBinder(r2);     // Catch: Throwable -> L16
                if (this.icD.transact(12, r0, r1, 0) == false) goto L10;
            L14:
                r1.readException();     // Catch: Throwable -> L16
            L12:
                r1.recycle();
                r0.recycle();
                return;
            L10:
                if (Stub.getDefaultImpl() == null) goto L14;
                Stub.getDefaultImpl().registerAppOpenAdListener(r6, r7);     // Catch: Throwable -> L16
                goto L12
            L6:
                r2 = null;
            L16:
                th = move-exception;
                r1.recycle();
                r0.recycle();
                throw th;
            }

            @Override // com.bytedance.sdk.openadsdk.IListenerManager
            public void registerDialogListener(String r6, ICommonDialogListener r7) throws RemoteException {
                Parcel r0 = Parcel.obtain();
                Parcel r1 = Parcel.obtain();
                r0.writeInterfaceToken("com.bytedance.sdk.openadsdk.IListenerManager");     // Catch: Throwable -> L16
                r0.writeString(r6);     // Catch: Throwable -> L16
                if (r7 == null) goto L6;
                IBinder r2 = r7.asBinder();     // Catch: Throwable -> L16
            L7:
                r0.writeStrongBinder(r2);     // Catch: Throwable -> L16
                if (this.icD.transact(5, r0, r1, 0) == false) goto L10;
            L14:
                r1.readException();     // Catch: Throwable -> L16
            L12:
                r1.recycle();
                r0.recycle();
                return;
            L10:
                if (Stub.getDefaultImpl() == null) goto L14;
                Stub.getDefaultImpl().registerDialogListener(r6, r7);     // Catch: Throwable -> L16
                goto L12
            L6:
                r2 = null;
            L16:
                th = move-exception;
                r1.recycle();
                r0.recycle();
                throw th;
            }

            @Override // com.bytedance.sdk.openadsdk.IListenerManager
            public void registerDisLikeClosedListener(String r6, IDislikeClosedListener r7) throws RemoteException {
                Parcel r0 = Parcel.obtain();
                Parcel r1 = Parcel.obtain();
                r0.writeInterfaceToken("com.bytedance.sdk.openadsdk.IListenerManager");     // Catch: Throwable -> L16
                r0.writeString(r6);     // Catch: Throwable -> L16
                if (r7 == null) goto L6;
                IBinder r2 = r7.asBinder();     // Catch: Throwable -> L16
            L7:
                r0.writeStrongBinder(r2);     // Catch: Throwable -> L16
                if (this.icD.transact(9, r0, r1, 0) == false) goto L10;
            L14:
                r1.readException();     // Catch: Throwable -> L16
            L12:
                r1.recycle();
                r0.recycle();
                return;
            L10:
                if (Stub.getDefaultImpl() == null) goto L14;
                Stub.getDefaultImpl().registerDisLikeClosedListener(r6, r7);     // Catch: Throwable -> L16
                goto L12
            L6:
                r2 = null;
            L16:
                th = move-exception;
                r1.recycle();
                r0.recycle();
                throw th;
            }

            @Override // com.bytedance.sdk.openadsdk.IListenerManager
            public void registerFullVideoListener(String r6, IFullScreenVideoAdInteractionListener r7) throws RemoteException {
                Parcel r0 = Parcel.obtain();
                Parcel r1 = Parcel.obtain();
                r0.writeInterfaceToken("com.bytedance.sdk.openadsdk.IListenerManager");     // Catch: Throwable -> L16
                r0.writeString(r6);     // Catch: Throwable -> L16
                if (r7 == null) goto L6;
                IBinder r2 = r7.asBinder();     // Catch: Throwable -> L16
            L7:
                r0.writeStrongBinder(r2);     // Catch: Throwable -> L16
                if (this.icD.transact(3, r0, r1, 0) == false) goto L10;
            L14:
                r1.readException();     // Catch: Throwable -> L16
            L12:
                r1.recycle();
                r0.recycle();
                return;
            L10:
                if (Stub.getDefaultImpl() == null) goto L14;
                Stub.getDefaultImpl().registerFullVideoListener(r6, r7);     // Catch: Throwable -> L16
                goto L12
            L6:
                r2 = null;
            L16:
                th = move-exception;
                r1.recycle();
                r0.recycle();
                throw th;
            }

            @Override // com.bytedance.sdk.openadsdk.IListenerManager
            public void registerPermissionListener(String r6, ICommonPermissionListener r7) throws RemoteException {
                Parcel r0 = Parcel.obtain();
                Parcel r1 = Parcel.obtain();
                r0.writeInterfaceToken("com.bytedance.sdk.openadsdk.IListenerManager");     // Catch: Throwable -> L16
                r0.writeString(r6);     // Catch: Throwable -> L16
                if (r7 == null) goto L6;
                IBinder r2 = r7.asBinder();     // Catch: Throwable -> L16
            L7:
                r0.writeStrongBinder(r2);     // Catch: Throwable -> L16
                if (this.icD.transact(7, r0, r1, 0) == false) goto L10;
            L14:
                r1.readException();     // Catch: Throwable -> L16
            L12:
                r1.recycle();
                r0.recycle();
                return;
            L10:
                if (Stub.getDefaultImpl() == null) goto L14;
                Stub.getDefaultImpl().registerPermissionListener(r6, r7);     // Catch: Throwable -> L16
                goto L12
            L6:
                r2 = null;
            L16:
                th = move-exception;
                r1.recycle();
                r0.recycle();
                throw th;
            }

            @Override // com.bytedance.sdk.openadsdk.IListenerManager
            public void registerRewardVideoListener(String r6, IRewardAdInteractionListener r7) throws RemoteException {
                Parcel r0 = Parcel.obtain();
                Parcel r1 = Parcel.obtain();
                r0.writeInterfaceToken("com.bytedance.sdk.openadsdk.IListenerManager");     // Catch: Throwable -> L16
                r0.writeString(r6);     // Catch: Throwable -> L16
                if (r7 == null) goto L6;
                IBinder r2 = r7.asBinder();     // Catch: Throwable -> L16
            L7:
                r0.writeStrongBinder(r2);     // Catch: Throwable -> L16
                if (this.icD.transact(1, r0, r1, 0) == false) goto L10;
            L14:
                r1.readException();     // Catch: Throwable -> L16
            L12:
                r1.recycle();
                r0.recycle();
                return;
            L10:
                if (Stub.getDefaultImpl() == null) goto L14;
                Stub.getDefaultImpl().registerRewardVideoListener(r6, r7);     // Catch: Throwable -> L16
                goto L12
            L6:
                r2 = null;
            L16:
                th = move-exception;
                r1.recycle();
                r0.recycle();
                throw th;
            }

            @Override // com.bytedance.sdk.openadsdk.IListenerManager
            public void unregisterDisLikeClosedListener(String r6) throws RemoteException {
                Parcel r0 = Parcel.obtain();
                Parcel r1 = Parcel.obtain();
                r0.writeInterfaceToken("com.bytedance.sdk.openadsdk.IListenerManager");     // Catch: Throwable -> L12
                r0.writeString(r6);     // Catch: Throwable -> L12
                if (this.icD.transact(10, r0, r1, 0) == false) goto L6;
            L10:
                r1.readException();     // Catch: Throwable -> L12
            L8:
                r1.recycle();
                r0.recycle();
                return;
            L6:
                if (Stub.getDefaultImpl() == null) goto L10;
                Stub.getDefaultImpl().unregisterDisLikeClosedListener(r6);     // Catch: Throwable -> L12
            L12:
                th = move-exception;
                r1.recycle();
                r0.recycle();
                throw th;
            }
        }

        public Stub() {
            attachInterface(this, "com.bytedance.sdk.openadsdk.IListenerManager");
        }

        public static IListenerManager asInterface(IBinder r2) {
            if (r2 != null) goto L5;
            return null;
        L5:
            IInterface r0 = r2.queryLocalInterface("com.bytedance.sdk.openadsdk.IListenerManager");
            if (r0 == null) goto L12;
            if ((r0 instanceof IListenerManager) == false) goto L12;
            return (IListenerManager) r0;
        L12:
            return new pvs(r2);
        }

        public static IListenerManager getDefaultImpl() {
            return pvs.pvs;
        }

        public static boolean setDefaultImpl(IListenerManager r1) {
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
        public boolean onTransact(int r11, Parcel r12, Parcel r13, int r14) throws RemoteException {
            if (r11 == 1598968902) goto L26;
            switch(r11) {
                case 1: goto L25;
                case 2: goto L20;
                case 3: goto L19;
                case 4: goto L18;
                case 5: goto L17;
                case 6: goto L16;
                case 7: goto L15;
                case 8: goto L14;
                case 9: goto L13;
                case 10: goto L12;
                case 11: goto L11;
                case 12: goto L10;
                case 13: goto L7;
                default: goto L6;
            };
        L7:
            r12.enforceInterface("com.bytedance.sdk.openadsdk.IListenerManager");
            executeAppOpenAdCallback(r12.readString(), r12.readString());
        L8:
            r13.writeNoException();
            return true;
        L10:
            r12.enforceInterface("com.bytedance.sdk.openadsdk.IListenerManager");
            registerAppOpenAdListener(r12.readString(), IAppOpenAdInteractionListener.Stub.asInterface(r12.readStrongBinder()));
            goto L8
        L11:
            r12.enforceInterface("com.bytedance.sdk.openadsdk.IListenerManager");
            executeDisLikeClosedCallback(r12.readString(), r12.readString());
            goto L8
        L12:
            r12.enforceInterface("com.bytedance.sdk.openadsdk.IListenerManager");
            unregisterDisLikeClosedListener(r12.readString());
            goto L8
        L13:
            r12.enforceInterface("com.bytedance.sdk.openadsdk.IListenerManager");
            registerDisLikeClosedListener(r12.readString(), IDislikeClosedListener.Stub.asInterface(r12.readStrongBinder()));
            goto L8
        L14:
            r12.enforceInterface("com.bytedance.sdk.openadsdk.IListenerManager");
            broadcastPermissionListener(r12.readString(), r12.readString());
            goto L8
        L15:
            r12.enforceInterface("com.bytedance.sdk.openadsdk.IListenerManager");
            registerPermissionListener(r12.readString(), ICommonPermissionListener.Stub.asInterface(r12.readStrongBinder()));
            goto L8
        L16:
            r12.enforceInterface("com.bytedance.sdk.openadsdk.IListenerManager");
            broadcastDialogListener(r12.readString(), r12.readInt());
            goto L8
        L17:
            r12.enforceInterface("com.bytedance.sdk.openadsdk.IListenerManager");
            registerDialogListener(r12.readString(), ICommonDialogListener.Stub.asInterface(r12.readStrongBinder()));
            goto L8
        L18:
            r12.enforceInterface("com.bytedance.sdk.openadsdk.IListenerManager");
            executeFullVideoCallback(r12.readString(), r12.readString());
            goto L8
        L19:
            r12.enforceInterface("com.bytedance.sdk.openadsdk.IListenerManager");
            registerFullVideoListener(r12.readString(), IFullScreenVideoAdInteractionListener.Stub.asInterface(r12.readStrongBinder()));
            goto L8
        L20:
            r12.enforceInterface("com.bytedance.sdk.openadsdk.IListenerManager");
            String r3 = r12.readString();
            String r4 = r12.readString();
            if (r12.readInt() == 0) goto L23;
            boolean r5 = true;
        L24:
            executeRewardVideoCallback(r3, r4, r5, r12.readInt(), r12.readString(), r12.readInt(), r12.readString());
            goto L8
        L23:
            r5 = false;
            goto L24
        L25:
            r12.enforceInterface("com.bytedance.sdk.openadsdk.IListenerManager");
            registerRewardVideoListener(r12.readString(), IRewardAdInteractionListener.Stub.asInterface(r12.readStrongBinder()));
            goto L8
        L6:
            return super.onTransact(r11, r12, r13, r14);
        L26:
            r13.writeString("com.bytedance.sdk.openadsdk.IListenerManager");
            return true;
        }
    }

    void broadcastDialogListener(String r1, int r2) throws RemoteException;

    void broadcastPermissionListener(String r1, String r2) throws RemoteException;

    void executeAppOpenAdCallback(String r1, String r2) throws RemoteException;

    void executeDisLikeClosedCallback(String r1, String r2) throws RemoteException;

    void executeFullVideoCallback(String r1, String r2) throws RemoteException;

    void executeRewardVideoCallback(String r1, String r2, boolean r3, int r4, String r5, int r6, String r7) throws RemoteException;

    void registerAppOpenAdListener(String r1, IAppOpenAdInteractionListener r2) throws RemoteException;

    void registerDialogListener(String r1, ICommonDialogListener r2) throws RemoteException;

    void registerDisLikeClosedListener(String r1, IDislikeClosedListener r2) throws RemoteException;

    void registerFullVideoListener(String r1, IFullScreenVideoAdInteractionListener r2) throws RemoteException;

    void registerPermissionListener(String r1, ICommonPermissionListener r2) throws RemoteException;

    void registerRewardVideoListener(String r1, IRewardAdInteractionListener r2) throws RemoteException;

    void unregisterDisLikeClosedListener(String r1) throws RemoteException;
}
