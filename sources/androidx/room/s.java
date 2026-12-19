package androidx.room;

import android.os.Binder;
import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;
import android.os.RemoteException;

/* JADX INFO: loaded from: classes.dex */
public interface s extends IInterface {

    public static abstract class a extends Binder implements s {

        /* JADX INFO: renamed from: androidx.room.s$a$a, reason: collision with other inner class name */
        private static class C0086a implements s {
            public static s b;
            private IBinder a;

            C0086a(IBinder r1) {
                this.a = r1;
            }

            @Override // androidx.room.s
            public void G(int r6, String[] r7) throws RemoteException {
                Parcel r0 = Parcel.obtain();
                r0.writeInterfaceToken("androidx.room.IMultiInstanceInvalidationService");     // Catch: Throwable -> L12
                r0.writeInt(r6);     // Catch: Throwable -> L12
                r0.writeStringArray(r7);     // Catch: Throwable -> L12
                if (this.a.transact(3, r0, null, 1) == false) goto L6;
            L10:
                r0.recycle();
                return;
            L6:
                if (a.a0() == null) goto L10;
                a.a0().G(r6, r7);     // Catch: Throwable -> L12
                r0.recycle();
                return;
            L12:
                th = move-exception;
                r0.recycle();
                throw th;
            }

            @Override // androidx.room.s
            public int J(r r6, String r7) throws RemoteException {
                Parcel r0 = Parcel.obtain();
                Parcel r1 = Parcel.obtain();
                r0.writeInterfaceToken("androidx.room.IMultiInstanceInvalidationService");     // Catch: Throwable -> L17
                if (r6 == null) goto L6;
                IBinder r2 = r6.asBinder();     // Catch: Throwable -> L17
            L7:
                r0.writeStrongBinder(r2);     // Catch: Throwable -> L17
                r0.writeString(r7);     // Catch: Throwable -> L17
                if (this.a.transact(1, r0, r1, 0) == false) goto L10;
            L14:
                r1.readException();     // Catch: Throwable -> L17
                int r8 = r1.readInt();     // Catch: Throwable -> L17
                r1.recycle();
                r0.recycle();
                return r8;
            L10:
                if (a.a0() == null) goto L14;
                int r9 = a.a0().J(r6, r7);     // Catch: Throwable -> L17
                r1.recycle();
                r0.recycle();
                return r9;
            L6:
                r2 = null;
            L17:
                th = move-exception;
                r1.recycle();
                r0.recycle();
                throw th;
            }

            @Override // android.os.IInterface
            public IBinder asBinder() {
                return this.a;
            }
        }

        public a() {
            attachInterface(this, "androidx.room.IMultiInstanceInvalidationService");
        }

        public static s Z(IBinder r2) {
            if (r2 != null) goto L5;
            return null;
        L5:
            IInterface r0 = r2.queryLocalInterface("androidx.room.IMultiInstanceInvalidationService");
            if (r0 == null) goto L12;
            if ((r0 instanceof s) == false) goto L12;
            return (s) r0;
        L12:
            return new C0086a(r2);
        }

        public static s a0() {
            return C0086a.b;
        }

        @Override // android.os.IInterface
        public IBinder asBinder() {
            return this;
        }

        @Override // android.os.Binder
        public boolean onTransact(int r4, Parcel r5, Parcel r6, int r7) throws RemoteException {
            if (r4 != 1) goto L5;
            r5.enforceInterface("androidx.room.IMultiInstanceInvalidationService");
            int r8 = J(r.a.Z(r5.readStrongBinder()), r5.readString());
            r6.writeNoException();
            r6.writeInt(r8);
            return true;
        L5:
            if (r4 != 2) goto L7;
            r5.enforceInterface("androidx.room.IMultiInstanceInvalidationService");
            X(r.a.Z(r5.readStrongBinder()), r5.readInt());
            r6.writeNoException();
            return true;
        L7:
            if (r4 != 3) goto L9;
            r5.enforceInterface("androidx.room.IMultiInstanceInvalidationService");
            G(r5.readInt(), r5.createStringArray());
            return true;
        L9:
            if (r4 != 1598968902) goto L11;
            r6.writeString("androidx.room.IMultiInstanceInvalidationService");
            return true;
        L11:
            return super.onTransact(r4, r5, r6, r7);
        }
    }

    void G(int r1, String[] r2) throws RemoteException;

    int J(r r1, String r2) throws RemoteException;

    void X(r r1, int r2) throws RemoteException;
}
