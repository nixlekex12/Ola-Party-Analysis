package androidx.room;

import android.os.Binder;
import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;
import android.os.RemoteException;

/* JADX INFO: loaded from: classes.dex */
public interface r extends IInterface {

    public static abstract class a extends Binder implements r {

        /* JADX INFO: renamed from: androidx.room.r$a$a, reason: collision with other inner class name */
        private static class C0085a implements r {
            public static r b;
            private IBinder a;

            C0085a(IBinder r1) {
                this.a = r1;
            }

            @Override // android.os.IInterface
            public IBinder asBinder() {
                return this.a;
            }

            @Override // androidx.room.r
            public void f(String[] r5) throws RemoteException {
                Parcel r0 = Parcel.obtain();
                r0.writeInterfaceToken("androidx.room.IMultiInstanceInvalidationCallback");     // Catch: Throwable -> L12
                r0.writeStringArray(r5);     // Catch: Throwable -> L12
                if (this.a.transact(1, r0, null, 1) == false) goto L6;
            L10:
                r0.recycle();
                return;
            L6:
                if (a.a0() == null) goto L10;
                a.a0().f(r5);     // Catch: Throwable -> L12
                r0.recycle();
                return;
            L12:
                th = move-exception;
                r0.recycle();
                throw th;
            }
        }

        public a() {
            attachInterface(this, "androidx.room.IMultiInstanceInvalidationCallback");
        }

        public static r Z(IBinder r2) {
            if (r2 != null) goto L5;
            return null;
        L5:
            IInterface r0 = r2.queryLocalInterface("androidx.room.IMultiInstanceInvalidationCallback");
            if (r0 == null) goto L12;
            if ((r0 instanceof r) == false) goto L12;
            return (r) r0;
        L12:
            return new C0085a(r2);
        }

        public static r a0() {
            return C0085a.b;
        }

        @Override // android.os.IInterface
        public IBinder asBinder() {
            return this;
        }

        @Override // android.os.Binder
        public boolean onTransact(int r4, Parcel r5, Parcel r6, int r7) throws RemoteException {
            if (r4 != 1) goto L5;
            r5.enforceInterface("androidx.room.IMultiInstanceInvalidationCallback");
            f(r5.createStringArray());
            return true;
        L5:
            if (r4 != 1598968902) goto L7;
            r6.writeString("androidx.room.IMultiInstanceInvalidationCallback");
            return true;
        L7:
            return super.onTransact(r4, r5, r6, r7);
        }
    }

    void f(String[] r1) throws RemoteException;
}
