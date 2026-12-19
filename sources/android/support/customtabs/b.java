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
import java.util.List;

/* JADX INFO: loaded from: classes.dex */
@RestrictTo
public interface b extends IInterface {
    public static final String R7 = null;

    public static abstract class a extends Binder implements b {

        /* JADX INFO: renamed from: android.support.customtabs.b$a$a, reason: collision with other inner class name */
        private static class C0002a implements b {
            private IBinder a;

            C0002a(IBinder r1) {
                this.a = r1;
            }

            @Override // android.support.customtabs.b
            public boolean C(android.support.customtabs.a r4, Uri r5, Bundle r6) throws RemoteException {
                Parcel r0 = Parcel.obtain();
                Parcel r1 = Parcel.obtain();
                r0.writeInterfaceToken(b.R7);     // Catch: Throwable -> L8
                r0.writeStrongInterface(r4);     // Catch: Throwable -> L8
                boolean r7 = false;
                C0003b.b(r0, r5, 0);     // Catch: Throwable -> L8
                C0003b.b(r0, r6, 0);     // Catch: Throwable -> L8
                this.a.transact(11, r0, r1, 0);     // Catch: Throwable -> L8
                r1.readException();     // Catch: Throwable -> L8
                if (r1.readInt() == 0) goto L6;
                r7 = true;
            L6:
                r1.recycle();
                r0.recycle();
                return r7;
            L8:
                th = move-exception;
                r1.recycle();
                r0.recycle();
                throw th;
            }

            @Override // android.support.customtabs.b
            public boolean D(android.support.customtabs.a r4, Bundle r5) throws RemoteException {
                Parcel r0 = Parcel.obtain();
                Parcel r1 = Parcel.obtain();
                r0.writeInterfaceToken(b.R7);     // Catch: Throwable -> L8
                r0.writeStrongInterface(r4);     // Catch: Throwable -> L8
                boolean r6 = false;
                C0003b.b(r0, r5, 0);     // Catch: Throwable -> L8
                this.a.transact(10, r0, r1, 0);     // Catch: Throwable -> L8
                r1.readException();     // Catch: Throwable -> L8
                if (r1.readInt() == 0) goto L6;
                r6 = true;
            L6:
                r1.recycle();
                r0.recycle();
                return r6;
            L8:
                th = move-exception;
                r1.recycle();
                r0.recycle();
                throw th;
            }

            @Override // android.support.customtabs.b
            public boolean S(android.support.customtabs.a r4, Uri r5) throws RemoteException {
                Parcel r0 = Parcel.obtain();
                Parcel r1 = Parcel.obtain();
                r0.writeInterfaceToken(b.R7);     // Catch: Throwable -> L8
                r0.writeStrongInterface(r4);     // Catch: Throwable -> L8
                boolean r6 = false;
                C0003b.b(r0, r5, 0);     // Catch: Throwable -> L8
                this.a.transact(7, r0, r1, 0);     // Catch: Throwable -> L8
                r1.readException();     // Catch: Throwable -> L8
                if (r1.readInt() == 0) goto L6;
                r6 = true;
            L6:
                r1.recycle();
                r0.recycle();
                return r6;
            L8:
                th = move-exception;
                r1.recycle();
                r0.recycle();
                throw th;
            }

            @Override // android.support.customtabs.b
            public boolean W(android.support.customtabs.a r4, Bundle r5) throws RemoteException {
                Parcel r0 = Parcel.obtain();
                Parcel r1 = Parcel.obtain();
                r0.writeInterfaceToken(b.R7);     // Catch: Throwable -> L8
                r0.writeStrongInterface(r4);     // Catch: Throwable -> L8
                boolean r6 = false;
                C0003b.b(r0, r5, 0);     // Catch: Throwable -> L8
                this.a.transact(13, r0, r1, 0);     // Catch: Throwable -> L8
                r1.readException();     // Catch: Throwable -> L8
                if (r1.readInt() == 0) goto L6;
                r6 = true;
            L6:
                r1.recycle();
                r0.recycle();
                return r6;
            L8:
                th = move-exception;
                r1.recycle();
                r0.recycle();
                throw th;
            }

            @Override // android.os.IInterface
            public IBinder asBinder() {
                return this.a;
            }

            @Override // android.support.customtabs.b
            public boolean b(android.support.customtabs.a r4, int r5, Uri r6, Bundle r7) throws RemoteException {
                Parcel r0 = Parcel.obtain();
                Parcel r1 = Parcel.obtain();
                r0.writeInterfaceToken(b.R7);     // Catch: Throwable -> L8
                r0.writeStrongInterface(r4);     // Catch: Throwable -> L8
                r0.writeInt(r5);     // Catch: Throwable -> L8
                boolean r8 = false;
                C0003b.b(r0, r6, 0);     // Catch: Throwable -> L8
                C0003b.b(r0, r7, 0);     // Catch: Throwable -> L8
                this.a.transact(9, r0, r1, 0);     // Catch: Throwable -> L8
                r1.readException();     // Catch: Throwable -> L8
                if (r1.readInt() == 0) goto L6;
                r8 = true;
            L6:
                r1.recycle();
                r0.recycle();
                return r8;
            L8:
                th = move-exception;
                r1.recycle();
                r0.recycle();
                throw th;
            }

            @Override // android.support.customtabs.b
            public boolean k(android.support.customtabs.a r4, IBinder r5, Bundle r6) throws RemoteException {
                Parcel r0 = Parcel.obtain();
                Parcel r1 = Parcel.obtain();
                r0.writeInterfaceToken(b.R7);     // Catch: Throwable -> L8
                r0.writeStrongInterface(r4);     // Catch: Throwable -> L8
                r0.writeStrongBinder(r5);     // Catch: Throwable -> L8
                boolean r7 = false;
                C0003b.b(r0, r6, 0);     // Catch: Throwable -> L8
                this.a.transact(14, r0, r1, 0);     // Catch: Throwable -> L8
                r1.readException();     // Catch: Throwable -> L8
                if (r1.readInt() == 0) goto L6;
                r7 = true;
            L6:
                r1.recycle();
                r0.recycle();
                return r7;
            L8:
                th = move-exception;
                r1.recycle();
                r0.recycle();
                throw th;
            }

            @Override // android.support.customtabs.b
            public boolean p(android.support.customtabs.a r4, Uri r5, Bundle r6, List<Bundle> r7) throws RemoteException {
                Parcel r0 = Parcel.obtain();
                Parcel r1 = Parcel.obtain();
                r0.writeInterfaceToken(b.R7);     // Catch: Throwable -> L8
                r0.writeStrongInterface(r4);     // Catch: Throwable -> L8
                boolean r8 = false;
                C0003b.b(r0, r5, 0);     // Catch: Throwable -> L8
                C0003b.b(r0, r6, 0);     // Catch: Throwable -> L8
                C0003b.c(r0, r7, 0);     // Catch: Throwable -> L8
                this.a.transact(4, r0, r1, 0);     // Catch: Throwable -> L8
                r1.readException();     // Catch: Throwable -> L8
                if (r1.readInt() == 0) goto L6;
                r8 = true;
            L6:
                r1.recycle();
                r0.recycle();
                return r8;
            L8:
                th = move-exception;
                r1.recycle();
                r0.recycle();
                throw th;
            }

            @Override // android.support.customtabs.b
            public boolean r(long r4) throws RemoteException {
                Parcel r0 = Parcel.obtain();
                Parcel r1 = Parcel.obtain();
                r0.writeInterfaceToken(b.R7);     // Catch: Throwable -> L8
                r0.writeLong(r4);     // Catch: Throwable -> L8
                boolean r2 = false;
                this.a.transact(2, r0, r1, 0);     // Catch: Throwable -> L8
                r1.readException();     // Catch: Throwable -> L8
                if (r1.readInt() == 0) goto L6;
                r2 = true;
            L6:
                r1.recycle();
                r0.recycle();
                return r2;
            L8:
                th = move-exception;
                r1.recycle();
                r0.recycle();
                throw th;
            }

            @Override // android.support.customtabs.b
            public int t(android.support.customtabs.a r4, String r5, Bundle r6) throws RemoteException {
                Parcel r0 = Parcel.obtain();
                Parcel r1 = Parcel.obtain();
                r0.writeInterfaceToken(b.R7);     // Catch: Throwable -> L6
                r0.writeStrongInterface(r4);     // Catch: Throwable -> L6
                r0.writeString(r5);     // Catch: Throwable -> L6
                C0003b.b(r0, r6, 0);     // Catch: Throwable -> L6
                this.a.transact(8, r0, r1, 0);     // Catch: Throwable -> L6
                r1.readException();     // Catch: Throwable -> L6
                int r7 = r1.readInt();     // Catch: Throwable -> L6
                r1.recycle();
                r0.recycle();
                return r7;
            L6:
                th = move-exception;
                r1.recycle();
                r0.recycle();
                throw th;
            }

            @Override // android.support.customtabs.b
            public boolean u(android.support.customtabs.a r5) throws RemoteException {
                Parcel r0 = Parcel.obtain();
                Parcel r1 = Parcel.obtain();
                r0.writeInterfaceToken(b.R7);     // Catch: Throwable -> L8
                r0.writeStrongInterface(r5);     // Catch: Throwable -> L8
                boolean r3 = false;
                this.a.transact(3, r0, r1, 0);     // Catch: Throwable -> L8
                r1.readException();     // Catch: Throwable -> L8
                if (r1.readInt() == 0) goto L6;
                r3 = true;
            L6:
                r1.recycle();
                r0.recycle();
                return r3;
            L8:
                th = move-exception;
                r1.recycle();
                r0.recycle();
                throw th;
            }
        }

        public a() {
            attachInterface(this, b.R7);
        }

        public static b Z(IBinder r2) {
            if (r2 != null) goto L5;
            return null;
        L5:
            IInterface r0 = r2.queryLocalInterface(b.R7);
            if (r0 == null) goto L12;
            if ((r0 instanceof b) == false) goto L12;
            return (b) r0;
        L12:
            return new C0002a(r2);
        }

        @Override // android.os.IInterface
        public IBinder asBinder() {
            return this;
        }

        /* JADX WARN: Multi-variable type inference failed */
        @Override // android.os.Binder
        public boolean onTransact(int r4, Parcel r5, Parcel r6, int r7) throws RemoteException {
            String r0 = b.R7;
            if (r4 < 1) goto L8;
            if (r4 > 16777215) goto L8;
            r5.enforceInterface(r0);
        L8:
            if (r4 == 1598968902) goto L27;
            switch(r4) {
                case 2: goto L25;
                case 3: goto L24;
                case 4: goto L23;
                case 5: goto L22;
                case 6: goto L21;
                case 7: goto L20;
                case 8: goto L18;
                case 9: goto L17;
                case 10: goto L16;
                case 11: goto L15;
                case 12: goto L14;
                case 13: goto L13;
                case 14: goto L12;
                default: goto L11;
            };
        L12:
            int r8 = k(android.support.customtabs.a.AbstractBinderC0000a.Z(r5.readStrongBinder()), r5.readStrongBinder(), (Bundle) C0003b.a(r5, Bundle.CREATOR));
        L19:
            r6.writeNoException();
            r6.writeInt(r8);
        L26:
            return true;
        L13:
            r8 = W(android.support.customtabs.a.AbstractBinderC0000a.Z(r5.readStrongBinder()), (Bundle) C0003b.a(r5, Bundle.CREATOR));
            goto L19
        L14:
            r8 = g(android.support.customtabs.a.AbstractBinderC0000a.Z(r5.readStrongBinder()), (Uri) C0003b.a(r5, Uri.CREATOR), r5.readInt(), (Bundle) C0003b.a(r5, Bundle.CREATOR));
            goto L19
        L15:
            r8 = C(android.support.customtabs.a.AbstractBinderC0000a.Z(r5.readStrongBinder()), (Uri) C0003b.a(r5, Uri.CREATOR), (Bundle) C0003b.a(r5, Bundle.CREATOR));
            goto L19
        L16:
            r8 = D(android.support.customtabs.a.AbstractBinderC0000a.Z(r5.readStrongBinder()), (Bundle) C0003b.a(r5, Bundle.CREATOR));
            goto L19
        L17:
            r8 = b(android.support.customtabs.a.AbstractBinderC0000a.Z(r5.readStrongBinder()), r5.readInt(), (Uri) C0003b.a(r5, Uri.CREATOR), (Bundle) C0003b.a(r5, Bundle.CREATOR));
            goto L19
        L18:
            r8 = t(android.support.customtabs.a.AbstractBinderC0000a.Z(r5.readStrongBinder()), r5.readString(), (Bundle) C0003b.a(r5, Bundle.CREATOR));
            goto L19
        L20:
            r8 = S(android.support.customtabs.a.AbstractBinderC0000a.Z(r5.readStrongBinder()), (Uri) C0003b.a(r5, Uri.CREATOR));
            goto L19
        L21:
            r8 = m(android.support.customtabs.a.AbstractBinderC0000a.Z(r5.readStrongBinder()), (Bundle) C0003b.a(r5, Bundle.CREATOR));
            goto L19
        L22:
            Bundle r9 = y(r5.readString(), (Bundle) C0003b.a(r5, Bundle.CREATOR));
            r6.writeNoException();
            C0003b.b(r6, r9, 1);
            goto L26
        L23:
            android.support.customtabs.a r10 = android.support.customtabs.a.AbstractBinderC0000a.Z(r5.readStrongBinder());
            Uri r11 = (Uri) C0003b.a(r5, Uri.CREATOR);
            Parcelable.Creator r1 = Bundle.CREATOR;
            r8 = p(r10, r11, (Bundle) C0003b.a(r5, r1), r5.createTypedArrayList(r1));
            goto L19
        L24:
            r8 = u(android.support.customtabs.a.AbstractBinderC0000a.Z(r5.readStrongBinder()));
            goto L19
        L25:
            r8 = r(r5.readLong());
            goto L19
        L11:
            return super.onTransact(r4, r5, r6, r7);
        L27:
            r6.writeString(r0);
            return true;
        }
    }

    /* JADX INFO: renamed from: android.support.customtabs.b$b, reason: collision with other inner class name */
    public static class C0003b {
        static /* synthetic */ Object a(Parcel r0, Parcelable.Creator r1) {
            return d(r0, r1);
        }

        static /* synthetic */ void b(Parcel r0, Parcelable r1, int r2) {
            f(r0, r1, r2);
        }

        static /* synthetic */ void c(Parcel r0, List r1, int r2) {
            e(r0, r1, r2);
        }

        private static <T> T d(Parcel r1, Parcelable.Creator<T> r2) {
            if (r1.readInt() != 0) goto L5;
            return null;
        L5:
            return r2.createFromParcel(r1);
        }

        private static <T extends Parcelable> void e(Parcel r3, List<T> r4, int r5) {
            if (r4 != null) goto L4;
            r3.writeInt(-1);
            return;
        L4:
            int r0 = r4.size();
            int r1 = 0;
            r3.writeInt(r0);
        L5:
            if (r1 >= r0) goto L9;
            f(r3, r4.get(r1), r5);
            r1 = r1 + 1;
            goto L5
        }

        private static <T extends Parcelable> void f(Parcel r1, T r2, int r3) {
            if (r2 == null) goto L4;
            r1.writeInt(1);
            r2.writeToParcel(r1, r3);
            return;
        L4:
            r1.writeInt(0);
        }
    }

    static {
        R7 = "android$support$customtabs$ICustomTabsService".replace('$', '.');
    }

    boolean C(android.support.customtabs.a r1, Uri r2, Bundle r3) throws RemoteException;

    boolean D(android.support.customtabs.a r1, Bundle r2) throws RemoteException;

    boolean S(android.support.customtabs.a r1, Uri r2) throws RemoteException;

    boolean W(android.support.customtabs.a r1, Bundle r2) throws RemoteException;

    boolean b(android.support.customtabs.a r1, int r2, Uri r3, Bundle r4) throws RemoteException;

    boolean g(android.support.customtabs.a r1, Uri r2, int r3, Bundle r4) throws RemoteException;

    boolean k(android.support.customtabs.a r1, IBinder r2, Bundle r3) throws RemoteException;

    boolean m(android.support.customtabs.a r1, Bundle r2) throws RemoteException;

    boolean p(android.support.customtabs.a r1, Uri r2, Bundle r3, List<Bundle> r4) throws RemoteException;

    boolean r(long r1) throws RemoteException;

    int t(android.support.customtabs.a r1, String r2, Bundle r3) throws RemoteException;

    boolean u(android.support.customtabs.a r1) throws RemoteException;

    Bundle y(String r1, Bundle r2) throws RemoteException;
}
