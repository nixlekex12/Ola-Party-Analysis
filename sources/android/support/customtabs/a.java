package android.support.customtabs;

import android.net.Uri;
import android.os.Binder;
import android.os.Bundle;
import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;
import android.os.Parcelable;
import android.os.RemoteException;
import androidx.annotation.RestrictTo;

/* JADX INFO: loaded from: classes.dex */
@RestrictTo
public interface a extends IInterface {
    public static final String Q7 = null;

    /* JADX INFO: renamed from: android.support.customtabs.a$a, reason: collision with other inner class name */
    public static abstract class AbstractBinderC0000a extends Binder implements a {

        /* JADX INFO: renamed from: android.support.customtabs.a$a$a, reason: collision with other inner class name */
        private static class C0001a implements a {
            private IBinder a;

            C0001a(IBinder r1) {
                this.a = r1;
            }

            @Override // android.support.customtabs.a
            public void E(String r4, Bundle r5) throws RemoteException {
                Parcel r0 = Parcel.obtain();
                r0.writeInterfaceToken(a.Q7);     // Catch: Throwable -> L6
                r0.writeString(r4);     // Catch: Throwable -> L6
                b.b(r0, r5, 0);     // Catch: Throwable -> L6
                this.a.transact(3, r0, null, 1);     // Catch: Throwable -> L6
                r0.recycle();
                return;
            L6:
                th = move-exception;
                r0.recycle();
                throw th;
            }

            @Override // android.support.customtabs.a
            public void T(String r4, Bundle r5) throws RemoteException {
                Parcel r0 = Parcel.obtain();
                Parcel r1 = Parcel.obtain();
                r0.writeInterfaceToken(a.Q7);     // Catch: Throwable -> L6
                r0.writeString(r4);     // Catch: Throwable -> L6
                b.b(r0, r5, 0);     // Catch: Throwable -> L6
                this.a.transact(5, r0, r1, 0);     // Catch: Throwable -> L6
                r1.readException();     // Catch: Throwable -> L6
                r1.recycle();
                r0.recycle();
                return;
            L6:
                th = move-exception;
                r1.recycle();
                r0.recycle();
                throw th;
            }

            @Override // android.support.customtabs.a
            public void U(Bundle r5) throws RemoteException {
                Parcel r0 = Parcel.obtain();
                Parcel r1 = Parcel.obtain();
                r0.writeInterfaceToken(a.Q7);     // Catch: Throwable -> L6
                b.b(r0, r5, 0);     // Catch: Throwable -> L6
                this.a.transact(4, r0, r1, 0);     // Catch: Throwable -> L6
                r1.readException();     // Catch: Throwable -> L6
                r1.recycle();
                r0.recycle();
                return;
            L6:
                th = move-exception;
                r1.recycle();
                r0.recycle();
                throw th;
            }

            @Override // android.support.customtabs.a
            public void V(int r3, Uri r4, boolean r5, Bundle r6) throws RemoteException {
                Parcel r0 = Parcel.obtain();
                r0.writeInterfaceToken(a.Q7);     // Catch: Throwable -> L10
                r0.writeInt(r3);     // Catch: Throwable -> L10
                b.b(r0, r4, 0);     // Catch: Throwable -> L10
                if (r5 == false) goto L6;
                int r7 = 1;
            L7:
                r0.writeInt(r7);     // Catch: Throwable -> L10
                b.b(r0, r6, 0);     // Catch: Throwable -> L10
                this.a.transact(6, r0, null, 1);     // Catch: Throwable -> L10
                r0.recycle();
                return;
            L6:
                r7 = 0;
            L10:
                th = move-exception;
                r0.recycle();
                throw th;
            }

            @Override // android.os.IInterface
            public IBinder asBinder() {
                return this.a;
            }

            @Override // android.support.customtabs.a
            public Bundle i(String r4, Bundle r5) throws RemoteException {
                Parcel r0 = Parcel.obtain();
                Parcel r1 = Parcel.obtain();
                r0.writeInterfaceToken(a.Q7);     // Catch: Throwable -> L6
                r0.writeString(r4);     // Catch: Throwable -> L6
                b.b(r0, r5, 0);     // Catch: Throwable -> L6
                this.a.transact(7, r0, r1, 0);     // Catch: Throwable -> L6
                r1.readException();     // Catch: Throwable -> L6
                Bundle r6 = (Bundle) b.a(r1, Bundle.CREATOR);     // Catch: Throwable -> L6
                r1.recycle();
                r0.recycle();
                return r6;
            L6:
                th = move-exception;
                r1.recycle();
                r0.recycle();
                throw th;
            }

            @Override // android.support.customtabs.a
            public void s(int r3, int r4, Bundle r5) throws RemoteException {
                Parcel r0 = Parcel.obtain();
                r0.writeInterfaceToken(a.Q7);     // Catch: Throwable -> L6
                r0.writeInt(r3);     // Catch: Throwable -> L6
                r0.writeInt(r4);     // Catch: Throwable -> L6
                b.b(r0, r5, 0);     // Catch: Throwable -> L6
                this.a.transact(8, r0, null, 1);     // Catch: Throwable -> L6
                r0.recycle();
                return;
            L6:
                th = move-exception;
                r0.recycle();
                throw th;
            }

            @Override // android.support.customtabs.a
            public void v(int r4, Bundle r5) throws RemoteException {
                Parcel r0 = Parcel.obtain();
                r0.writeInterfaceToken(a.Q7);     // Catch: Throwable -> L6
                r0.writeInt(r4);     // Catch: Throwable -> L6
                b.b(r0, r5, 0);     // Catch: Throwable -> L6
                this.a.transact(2, r0, null, 1);     // Catch: Throwable -> L6
                r0.recycle();
                return;
            L6:
                th = move-exception;
                r0.recycle();
                throw th;
            }
        }

        public AbstractBinderC0000a() {
            attachInterface(this, a.Q7);
        }

        public static a Z(IBinder r2) {
            if (r2 != null) goto L5;
            return null;
        L5:
            IInterface r0 = r2.queryLocalInterface(a.Q7);
            if (r0 == null) goto L12;
            if ((r0 instanceof a) == false) goto L12;
            return (a) r0;
        L12:
            return new C0001a(r2);
        }

        @Override // android.os.IInterface
        public IBinder asBinder() {
            return this;
        }

        @Override // android.os.Binder
        public boolean onTransact(int r4, Parcel r5, Parcel r6, int r7) throws RemoteException {
            String r0 = a.Q7;
            if (r4 < 1) goto L8;
            if (r4 > 16777215) goto L8;
            r5.enforceInterface(r0);
        L8:
            if (r4 == 1598968902) goto L25;
            switch(r4) {
                case 2: goto L23;
                case 3: goto L22;
                case 4: goto L20;
                case 5: goto L19;
                case 6: goto L14;
                case 7: goto L13;
                case 8: goto L12;
                default: goto L11;
            };
        L12:
            s(r5.readInt(), r5.readInt(), (Bundle) b.a(r5, Bundle.CREATOR));
        L24:
            return true;
        L13:
            Bundle r8 = i(r5.readString(), (Bundle) b.a(r5, Bundle.CREATOR));
            r6.writeNoException();
            b.b(r6, r8, 1);
            goto L24
        L14:
            int r9 = r5.readInt();
            Uri r10 = (Uri) b.a(r5, Uri.CREATOR);
            if (r5.readInt() == 0) goto L17;
            boolean r11 = true;
        L18:
            V(r9, r10, r11, (Bundle) b.a(r5, Bundle.CREATOR));
            goto L24
        L17:
            r11 = false;
            goto L18
        L19:
            T(r5.readString(), (Bundle) b.a(r5, Bundle.CREATOR));
        L21:
            r6.writeNoException();
            goto L24
        L20:
            U((Bundle) b.a(r5, Bundle.CREATOR));
            goto L21
        L22:
            E(r5.readString(), (Bundle) b.a(r5, Bundle.CREATOR));
            goto L24
        L23:
            v(r5.readInt(), (Bundle) b.a(r5, Bundle.CREATOR));
            goto L24
        L11:
            return super.onTransact(r4, r5, r6, r7);
        L25:
            r6.writeString(r0);
            return true;
        }
    }

    public static class b {
        static /* synthetic */ Object a(Parcel r0, Parcelable.Creator r1) {
            return c(r0, r1);
        }

        static /* synthetic */ void b(Parcel r0, Parcelable r1, int r2) {
            d(r0, r1, r2);
        }

        private static <T> T c(Parcel r1, Parcelable.Creator<T> r2) {
            if (r1.readInt() != 0) goto L5;
            return null;
        L5:
            return r2.createFromParcel(r1);
        }

        private static <T extends Parcelable> void d(Parcel r1, T r2, int r3) {
            if (r2 == null) goto L4;
            r1.writeInt(1);
            r2.writeToParcel(r1, r3);
            return;
        L4:
            r1.writeInt(0);
        }
    }

    static {
        Q7 = "android$support$customtabs$ICustomTabsCallback".replace('$', '.');
    }

    void E(String r1, Bundle r2) throws RemoteException;

    void T(String r1, Bundle r2) throws RemoteException;

    void U(Bundle r1) throws RemoteException;

    void V(int r1, Uri r2, boolean r3, Bundle r4) throws RemoteException;

    Bundle i(String r1, Bundle r2) throws RemoteException;

    void s(int r1, int r2, Bundle r3) throws RemoteException;

    void v(int r1, Bundle r2) throws RemoteException;
}
