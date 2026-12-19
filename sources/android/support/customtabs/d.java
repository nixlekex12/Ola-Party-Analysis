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
public interface d extends IInterface {
    public static final String T7 = null;

    public static abstract class a extends Binder implements d {
        public a() {
            attachInterface(this, d.T7);
        }

        @Override // android.os.IInterface
        public IBinder asBinder() {
            return this;
        }

        @Override // android.os.Binder
        public boolean onTransact(int r4, Parcel r5, Parcel r6, int r7) throws RemoteException {
            String r0 = d.T7;
            if (r4 < 1) goto L8;
            if (r4 > 16777215) goto L8;
            r5.enforceInterface(r0);
        L8:
            if (r4 != 1598968902) goto L10;
            r6.writeString(r0);
            return true;
        L10:
            if (r4 != 2) goto L12;
            j(android.support.customtabs.a.AbstractBinderC0000a.Z(r5.readStrongBinder()), (Bundle) b.a(r5, Bundle.CREATOR));
        L17:
            r6.writeNoException();
            return true;
        L12:
            if (r4 != 3) goto L14;
            M(android.support.customtabs.a.AbstractBinderC0000a.Z(r5.readStrongBinder()), r5.readString(), (Bundle) b.a(r5, Bundle.CREATOR));
            goto L17
        L14:
            return super.onTransact(r4, r5, r6, r7);
        }
    }

    public static class b {
        static /* synthetic */ Object a(Parcel r0, Parcelable.Creator r1) {
            return b(r0, r1);
        }

        private static <T> T b(Parcel r1, Parcelable.Creator<T> r2) {
            if (r1.readInt() != 0) goto L5;
            return null;
        L5:
            return r2.createFromParcel(r1);
        }
    }

    static {
        T7 = "android$support$customtabs$IPostMessageService".replace('$', '.');
    }

    void M(android.support.customtabs.a r1, String r2, Bundle r3) throws RemoteException;

    void j(android.support.customtabs.a r1, Bundle r2) throws RemoteException;
}
