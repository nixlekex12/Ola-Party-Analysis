package android.support.customtabs;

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
public interface c extends IInterface {
    public static final String S7 = null;

    public static abstract class a extends Binder implements c {

        /* JADX INFO: renamed from: android.support.customtabs.c$a$a, reason: collision with other inner class name */
        private static class C0004a implements c {
            private IBinder a;

            C0004a(IBinder r1) {
                this.a = r1;
            }

            @Override // android.os.IInterface
            public IBinder asBinder() {
                return this.a;
            }

            @Override // android.support.customtabs.c
            public void onGreatestScrollPercentageIncreased(int r4, Bundle r5) throws RemoteException {
                Parcel r0 = Parcel.obtain();
                r0.writeInterfaceToken(c.S7);     // Catch: Throwable -> L6
                r0.writeInt(r4);     // Catch: Throwable -> L6
                b.b(r0, r5, 0);     // Catch: Throwable -> L6
                this.a.transact(3, r0, null, 1);     // Catch: Throwable -> L6
                r0.recycle();
                return;
            L6:
                th = move-exception;
                r0.recycle();
                throw th;
            }

            @Override // android.support.customtabs.c
            public void onSessionEnded(boolean r4, Bundle r5) throws RemoteException {
                Parcel r0 = Parcel.obtain();
                r0.writeInterfaceToken(c.S7);     // Catch: Throwable -> L10
                if (r4 == false) goto L6;
                int r6 = 1;
            L7:
                r0.writeInt(r6);     // Catch: Throwable -> L10
                b.b(r0, r5, 0);     // Catch: Throwable -> L10
                this.a.transact(4, r0, null, 1);     // Catch: Throwable -> L10
                r0.recycle();
                return;
            L6:
                r6 = 0;
            L10:
                th = move-exception;
                r0.recycle();
                throw th;
            }

            @Override // android.support.customtabs.c
            public void onVerticalScrollEvent(boolean r4, Bundle r5) throws RemoteException {
                Parcel r0 = Parcel.obtain();
                r0.writeInterfaceToken(c.S7);     // Catch: Throwable -> L10
                if (r4 == false) goto L6;
                int r6 = 1;
            L7:
                r0.writeInt(r6);     // Catch: Throwable -> L10
                b.b(r0, r5, 0);     // Catch: Throwable -> L10
                this.a.transact(2, r0, null, 1);     // Catch: Throwable -> L10
                r0.recycle();
                return;
            L6:
                r6 = 0;
            L10:
                th = move-exception;
                r0.recycle();
                throw th;
            }
        }

        public a() {
            attachInterface(this, c.S7);
        }

        public static c Z(IBinder r2) {
            if (r2 != null) goto L5;
            return null;
        L5:
            IInterface r0 = r2.queryLocalInterface(c.S7);
            if (r0 == null) goto L12;
            if ((r0 instanceof c) == false) goto L12;
            return (c) r0;
        L12:
            return new C0004a(r2);
        }

        @Override // android.os.IInterface
        public IBinder asBinder() {
            return this;
        }

        @Override // android.os.Binder
        public boolean onTransact(int r4, Parcel r5, Parcel r6, int r7) throws RemoteException {
            String r0 = c.S7;
            if (r4 < 1) goto L8;
            if (r4 > 16777215) goto L8;
            r5.enforceInterface(r0);
        L8:
            if (r4 == 1598968902) goto L27;
            boolean r2 = false;
            if (r4 == 2) goto L23;
            if (r4 != 3) goto L14;
            onGreatestScrollPercentageIncreased(r5.readInt(), (Bundle) b.a(r5, Bundle.CREATOR));
        L26:
            return true;
        L14:
            if (r4 == 4) goto L18;
            return super.onTransact(r4, r5, r6, r7);
        L18:
            if (r5.readInt() == 0) goto L20;
            r2 = true;
        L20:
            onSessionEnded(r2, (Bundle) b.a(r5, Bundle.CREATOR));
            goto L26
        L23:
            if (r5.readInt() == 0) goto L25;
            r2 = true;
        L25:
            onVerticalScrollEvent(r2, (Bundle) b.a(r5, Bundle.CREATOR));
            goto L26
        L27:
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
        S7 = "android$support$customtabs$IEngagementSignalsCallback".replace('$', '.');
    }

    void onGreatestScrollPercentageIncreased(int r1, Bundle r2) throws RemoteException;

    void onSessionEnded(boolean r1, Bundle r2) throws RemoteException;

    void onVerticalScrollEvent(boolean r1, Bundle r2) throws RemoteException;
}
