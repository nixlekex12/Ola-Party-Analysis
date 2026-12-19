package android.support.customtabs.trusted;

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
public interface b extends IInterface {
    public static final String V7 = null;

    public static abstract class a extends Binder implements b {
        public a() {
            attachInterface(this, b.V7);
        }

        @Override // android.os.IInterface
        public IBinder asBinder() {
            return this;
        }

        @Override // android.os.Binder
        public boolean onTransact(int r4, Parcel r5, Parcel r6, int r7) throws RemoteException {
            String r0 = b.V7;
            if (r4 < 1) goto L8;
            if (r4 > 16777215) goto L8;
            r5.enforceInterface(r0);
        L8:
            if (r4 == 1598968902) goto L21;
            switch(r4) {
                case 2: goto L18;
                case 3: goto L17;
                case 4: goto L16;
                case 5: goto L15;
                case 6: goto L14;
                case 7: goto L13;
                case 8: goto L11;
                case 9: goto L12;
                default: goto L11;
            };
        L12:
            Bundle r8 = z(r5.readString(), (Bundle) C0007b.a(r5, Bundle.CREATOR), r5.readStrongBinder());
        L19:
            r6.writeNoException();
            C0007b.b(r6, r8, 1);
        L20:
            return true;
        L13:
            r8 = A();
            goto L19
        L14:
            r8 = P((Bundle) C0007b.a(r5, Bundle.CREATOR));
            goto L19
        L15:
            r8 = I();
            goto L19
        L16:
            int r9 = O();
            r6.writeNoException();
            r6.writeInt(r9);
            goto L20
        L17:
            R((Bundle) C0007b.a(r5, Bundle.CREATOR));
            r6.writeNoException();
            goto L20
        L18:
            r8 = l((Bundle) C0007b.a(r5, Bundle.CREATOR));
            goto L19
        L11:
            return super.onTransact(r4, r5, r6, r7);
        L21:
            r6.writeString(r0);
            return true;
        }
    }

    /* JADX INFO: renamed from: android.support.customtabs.trusted.b$b, reason: collision with other inner class name */
    public static class C0007b {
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
        V7 = "android$support$customtabs$trusted$ITrustedWebActivityService".replace('$', '.');
    }

    Bundle A() throws RemoteException;

    Bundle I() throws RemoteException;

    int O() throws RemoteException;

    Bundle P(Bundle r1) throws RemoteException;

    void R(Bundle r1) throws RemoteException;

    Bundle l(Bundle r1) throws RemoteException;

    Bundle z(String r1, Bundle r2, IBinder r3) throws RemoteException;
}
