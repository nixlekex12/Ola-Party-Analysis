package com.yy.pushsvc.aidl;

import android.os.Binder;
import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;
import android.os.RemoteException;

/* JADX INFO: loaded from: classes10.dex */
public interface IPushUnreadCallback extends IInterface {

    public static class Default implements IPushUnreadCallback {
        public Default() {
        }

        @Override // android.os.IInterface
        public IBinder asBinder() {
            return null;
        }

        @Override // com.yy.pushsvc.aidl.IPushUnreadCallback
        public void callback(PushUnreadMsg r1) throws RemoteException {
        }

        @Override // com.yy.pushsvc.aidl.IPushUnreadCallback
        public boolean isActivityFrontGround() throws RemoteException {
            return false;
        }
    }

    public static abstract class Stub extends Binder implements IPushUnreadCallback {

        private static class Proxy implements IPushUnreadCallback {
            public static IPushUnreadCallback sDefaultImpl;
            private IBinder mRemote;

            Proxy(IBinder r1) {
                this.mRemote = r1;
            }

            @Override // android.os.IInterface
            public IBinder asBinder() {
                return this.mRemote;
            }

            @Override // com.yy.pushsvc.aidl.IPushUnreadCallback
            public void callback(PushUnreadMsg r5) throws RemoteException {
                Parcel r0 = Parcel.obtain();
                r0.writeInterfaceToken("com.yy.pushsvc.aidl.IPushUnreadCallback");     // Catch: Throwable -> L16
                if (r5 == null) goto L6;
                r0.writeInt(1);     // Catch: Throwable -> L16
                r5.writeToParcel(r0, 0);     // Catch: Throwable -> L16
            L8:
                if (this.mRemote.transact(1, r0, null, 1) == false) goto L10;
            L14:
                r0.recycle();
                return;
            L10:
                if (Stub.getDefaultImpl() == null) goto L14;
                Stub.getDefaultImpl().callback(r5);     // Catch: Throwable -> L16
                r0.recycle();
                return;
            L6:
                r0.writeInt(0);     // Catch: Throwable -> L16
            L16:
                th = move-exception;
                r0.recycle();
                throw th;
            }

            public String getInterfaceDescriptor() {
                return "com.yy.pushsvc.aidl.IPushUnreadCallback";
            }

            @Override // com.yy.pushsvc.aidl.IPushUnreadCallback
            public boolean isActivityFrontGround() throws RemoteException {
                Parcel r0 = Parcel.obtain();
                Parcel r1 = Parcel.obtain();
                r0.writeInterfaceToken("com.yy.pushsvc.aidl.IPushUnreadCallback");     // Catch: Throwable -> L15
                boolean r4 = false;
                if (this.mRemote.transact(2, r0, r1, 0) == false) goto L6;
            L10:
                r1.readException();     // Catch: Throwable -> L15
                if (r1.readInt() == 0) goto L13;
                r4 = true;
            L13:
                r1.recycle();
                r0.recycle();
                return r4;
            L6:
                if (Stub.getDefaultImpl() == null) goto L10;
                boolean r2 = Stub.getDefaultImpl().isActivityFrontGround();     // Catch: Throwable -> L15
                r1.recycle();
                r0.recycle();
                return r2;
            L15:
                th = move-exception;
                r1.recycle();
                r0.recycle();
                throw th;
            }
        }

        public Stub() {
            attachInterface(this, "com.yy.pushsvc.aidl.IPushUnreadCallback");
        }

        public static IPushUnreadCallback asInterface(IBinder r2) {
            if (r2 != null) goto L5;
            return null;
        L5:
            IInterface r0 = r2.queryLocalInterface("com.yy.pushsvc.aidl.IPushUnreadCallback");
            if (r0 == null) goto L12;
            if ((r0 instanceof IPushUnreadCallback) == false) goto L12;
            return (IPushUnreadCallback) r0;
        L12:
            return new Proxy(r2);
        }

        public static IPushUnreadCallback getDefaultImpl() {
            return Proxy.sDefaultImpl;
        }

        public static boolean setDefaultImpl(IPushUnreadCallback r1) {
            if (Proxy.sDefaultImpl != null) goto L7;
            if (r1 == null) goto L9;
            Proxy.sDefaultImpl = r1;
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
            r5.enforceInterface("com.yy.pushsvc.aidl.IPushUnreadCallback");
            if (r5.readInt() == 0) goto L17;
            PushUnreadMsg r8 = PushUnreadMsg.CREATOR.createFromParcel(r5);
        L18:
            callback(r8);
            return true;
        L17:
            r8 = null;
            goto L18
        L5:
            if (r4 != 2) goto L7;
            r5.enforceInterface("com.yy.pushsvc.aidl.IPushUnreadCallback");
            boolean r9 = isActivityFrontGround();
            r6.writeNoException();
            r6.writeInt(r9 ? 1 : 0);
            return true;
        L7:
            if (r4 != 1598968902) goto L9;
            r6.writeString("com.yy.pushsvc.aidl.IPushUnreadCallback");
            return true;
        L9:
            return super.onTransact(r4, r5, r6, r7);
        }
    }

    void callback(PushUnreadMsg r1) throws RemoteException;

    boolean isActivityFrontGround() throws RemoteException;
}
