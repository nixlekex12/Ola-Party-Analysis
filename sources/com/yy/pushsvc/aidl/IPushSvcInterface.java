package com.yy.pushsvc.aidl;

import android.os.Binder;
import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;
import android.os.RemoteException;

/* JADX INFO: loaded from: classes10.dex */
public interface IPushSvcInterface extends IInterface {

    public static class Default implements IPushSvcInterface {
        public Default() {
        }

        @Override // android.os.IInterface
        public IBinder asBinder() {
            return null;
        }

        @Override // com.yy.pushsvc.aidl.IPushSvcInterface
        public void setDispacthUnreadMsg(IPushUnreadCallback r1) throws RemoteException {
        }
    }

    public static abstract class Stub extends Binder implements IPushSvcInterface {

        private static class Proxy implements IPushSvcInterface {
            public static IPushSvcInterface sDefaultImpl;
            private IBinder mRemote;

            Proxy(IBinder r1) {
                this.mRemote = r1;
            }

            @Override // android.os.IInterface
            public IBinder asBinder() {
                return this.mRemote;
            }

            public String getInterfaceDescriptor() {
                return "com.yy.pushsvc.aidl.IPushSvcInterface";
            }

            @Override // com.yy.pushsvc.aidl.IPushSvcInterface
            public void setDispacthUnreadMsg(IPushUnreadCallback r5) throws RemoteException {
                Parcel r0 = Parcel.obtain();
                r0.writeInterfaceToken("com.yy.pushsvc.aidl.IPushSvcInterface");     // Catch: Throwable -> L16
                if (r5 == null) goto L6;
                IBinder r2 = r5.asBinder();     // Catch: Throwable -> L16
            L7:
                r0.writeStrongBinder(r2);     // Catch: Throwable -> L16
                if (this.mRemote.transact(1, r0, null, 1) == false) goto L10;
            L14:
                r0.recycle();
                return;
            L10:
                if (Stub.getDefaultImpl() == null) goto L14;
                Stub.getDefaultImpl().setDispacthUnreadMsg(r5);     // Catch: Throwable -> L16
                r0.recycle();
                return;
            L6:
                r2 = null;
            L16:
                th = move-exception;
                r0.recycle();
                throw th;
            }
        }

        public Stub() {
            attachInterface(this, "com.yy.pushsvc.aidl.IPushSvcInterface");
        }

        public static IPushSvcInterface asInterface(IBinder r2) {
            if (r2 != null) goto L5;
            return null;
        L5:
            IInterface r0 = r2.queryLocalInterface("com.yy.pushsvc.aidl.IPushSvcInterface");
            if (r0 == null) goto L12;
            if ((r0 instanceof IPushSvcInterface) == false) goto L12;
            return (IPushSvcInterface) r0;
        L12:
            return new Proxy(r2);
        }

        public static IPushSvcInterface getDefaultImpl() {
            return Proxy.sDefaultImpl;
        }

        public static boolean setDefaultImpl(IPushSvcInterface r1) {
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
            r5.enforceInterface("com.yy.pushsvc.aidl.IPushSvcInterface");
            setDispacthUnreadMsg(IPushUnreadCallback.Stub.asInterface(r5.readStrongBinder()));
            return true;
        L5:
            if (r4 != 1598968902) goto L7;
            r6.writeString("com.yy.pushsvc.aidl.IPushSvcInterface");
            return true;
        L7:
            return super.onTransact(r4, r5, r6, r7);
        }
    }

    void setDispacthUnreadMsg(IPushUnreadCallback r1) throws RemoteException;
}
