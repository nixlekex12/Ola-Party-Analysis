package com.facebook.ppml.receiver;

import android.os.Binder;
import android.os.Bundle;
import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;
import android.os.RemoteException;

/* JADX INFO: loaded from: classes2.dex */
public interface a extends IInterface {

    /* JADX INFO: renamed from: com.facebook.ppml.receiver.a$a, reason: collision with other inner class name */
    public static abstract class AbstractBinderC0332a extends Binder implements a {

        /* JADX INFO: renamed from: com.facebook.ppml.receiver.a$a$a, reason: collision with other inner class name */
        private static class C0333a implements a {
            public static a b;
            private IBinder a;

            C0333a(IBinder r1) {
                this.a = r1;
            }

            @Override // android.os.IInterface
            public IBinder asBinder() {
                return this.a;
            }

            @Override // com.facebook.ppml.receiver.a
            public int x(Bundle r6) throws RemoteException {
                Parcel r0 = Parcel.obtain();
                Parcel r1 = Parcel.obtain();
                r0.writeInterfaceToken("com.facebook.ppml.receiver.IReceiverService");     // Catch: Throwable -> L17
                if (r6 == null) goto L6;
                r0.writeInt(1);     // Catch: Throwable -> L17
                r6.writeToParcel(r0, 0);     // Catch: Throwable -> L17
            L8:
                if (this.a.transact(1, r0, r1, 0) == false) goto L10;
            L14:
                r1.readException();     // Catch: Throwable -> L17
                int r7 = r1.readInt();     // Catch: Throwable -> L17
                r1.recycle();
                r0.recycle();
                return r7;
            L10:
                if (AbstractBinderC0332a.a0() == null) goto L14;
                int r8 = AbstractBinderC0332a.a0().x(r6);     // Catch: Throwable -> L17
                r1.recycle();
                r0.recycle();
                return r8;
            L6:
                r0.writeInt(0);     // Catch: Throwable -> L17
            L17:
                th = move-exception;
                r1.recycle();
                r0.recycle();
                throw th;
            }
        }

        public static a Z(IBinder r2) {
            if (r2 != null) goto L5;
            return null;
        L5:
            IInterface r0 = r2.queryLocalInterface("com.facebook.ppml.receiver.IReceiverService");
            if (r0 == null) goto L12;
            if ((r0 instanceof a) == false) goto L12;
            return (a) r0;
        L12:
            return new C0333a(r2);
        }

        public static a a0() {
            return C0333a.b;
        }
    }

    int x(Bundle r1) throws RemoteException;
}
