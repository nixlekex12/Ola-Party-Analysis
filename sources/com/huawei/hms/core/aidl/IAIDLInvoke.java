package com.huawei.hms.core.aidl;

import android.os.Binder;
import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;
import android.os.RemoteException;

/* JADX INFO: loaded from: classes4.dex */
public interface IAIDLInvoke extends IInterface {

    public static abstract class Stub extends Binder implements IAIDLInvoke {

        private static class a implements IAIDLInvoke {
            public static IAIDLInvoke b;
            private IBinder a;

            a(IBinder r1) {
                this.a = r1;
            }

            @Override // android.os.IInterface
            public IBinder asBinder() {
                return this.a;
            }

            @Override // com.huawei.hms.core.aidl.IAIDLInvoke
            public void asyncCall(DataBuffer r6, IAIDLCallback r7) throws RemoteException {
                Parcel r0 = Parcel.obtain();
                r0.writeInterfaceToken("com.huawei.hms.core.aidl.IAIDLInvoke");     // Catch: Throwable -> L20
                if (r6 == null) goto L6;
                r0.writeInt(1);     // Catch: Throwable -> L20
                r6.writeToParcel(r0, 0);     // Catch: Throwable -> L20
            L8:
                if (r7 == null) goto L10;
                IBinder r3 = r7.asBinder();     // Catch: Throwable -> L20
            L11:
                r0.writeStrongBinder(r3);     // Catch: Throwable -> L20
                if (this.a.transact(2, r0, null, 1) == false) goto L14;
            L18:
                r0.recycle();
                return;
            L14:
                if (Stub.getDefaultImpl() == null) goto L18;
                Stub.getDefaultImpl().asyncCall(r6, r7);     // Catch: Throwable -> L20
                r0.recycle();
                return;
            L10:
                r3 = null;
                goto L11
            L6:
                r0.writeInt(0);     // Catch: Throwable -> L20
            L20:
                th = move-exception;
                r0.recycle();
                throw th;
            }

            @Override // com.huawei.hms.core.aidl.IAIDLInvoke
            public void syncCall(DataBuffer r6) throws RemoteException {
                Parcel r0 = Parcel.obtain();
                Parcel r1 = Parcel.obtain();
                r0.writeInterfaceToken("com.huawei.hms.core.aidl.IAIDLInvoke");     // Catch: Throwable -> L16
                if (r6 == null) goto L6;
                r0.writeInt(1);     // Catch: Throwable -> L16
                r6.writeToParcel(r0, 0);     // Catch: Throwable -> L16
            L8:
                if (this.a.transact(1, r0, r1, 0) == false) goto L10;
            L14:
                r1.readException();     // Catch: Throwable -> L16
            L12:
                r1.recycle();
                r0.recycle();
                return;
            L10:
                if (Stub.getDefaultImpl() == null) goto L14;
                Stub.getDefaultImpl().syncCall(r6);     // Catch: Throwable -> L16
                goto L12
            L6:
                r0.writeInt(0);     // Catch: Throwable -> L16
            L16:
                th = move-exception;
                r1.recycle();
                r0.recycle();
                throw th;
            }
        }

        public Stub() {
            attachInterface(this, "com.huawei.hms.core.aidl.IAIDLInvoke");
        }

        public static IAIDLInvoke asInterface(IBinder r2) {
            if (r2 != null) goto L5;
            return null;
        L5:
            IInterface r0 = r2.queryLocalInterface("com.huawei.hms.core.aidl.IAIDLInvoke");
            if (r0 == null) goto L12;
            if ((r0 instanceof IAIDLInvoke) == false) goto L12;
            return (IAIDLInvoke) r0;
        L12:
            return new a(r2);
        }

        public static IAIDLInvoke getDefaultImpl() {
            return a.b;
        }

        public static boolean setDefaultImpl(IAIDLInvoke r1) {
            if (a.b != null) goto L7;
            if (r1 == null) goto L9;
            a.b = r1;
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
        public boolean onTransact(int r5, Parcel r6, Parcel r7, int r8) throws RemoteException {
            DataBuffer r0 = null;
            if (r5 != 1) goto L5;
            r6.enforceInterface("com.huawei.hms.core.aidl.IAIDLInvoke");
            if (r6.readInt() == 0) goto L20;
            r0 = DataBuffer.CREATOR.createFromParcel(r6);
        L20:
            syncCall(r0);
            r7.writeNoException();
            return true;
        L5:
            if (r5 != 2) goto L7;
            r6.enforceInterface("com.huawei.hms.core.aidl.IAIDLInvoke");
            if (r6.readInt() == 0) goto L15;
            r0 = DataBuffer.CREATOR.createFromParcel(r6);
        L15:
            asyncCall(r0, IAIDLCallback.Stub.asInterface(r6.readStrongBinder()));
            return true;
        L7:
            if (r5 != 1598968902) goto L9;
            r7.writeString("com.huawei.hms.core.aidl.IAIDLInvoke");
            return true;
        L9:
            return super.onTransact(r5, r6, r7, r8);
        }
    }

    void asyncCall(DataBuffer r1, IAIDLCallback r2) throws RemoteException;

    void syncCall(DataBuffer r1) throws RemoteException;
}
