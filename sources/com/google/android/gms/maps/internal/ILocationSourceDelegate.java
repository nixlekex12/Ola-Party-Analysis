package com.google.android.gms.maps.internal;

import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;
import android.os.RemoteException;

/* JADX INFO: loaded from: classes3.dex */
public interface ILocationSourceDelegate extends IInterface {

    public static abstract class zza extends com.google.android.gms.internal.maps.zzb implements ILocationSourceDelegate {
        public zza() {
            super("com.google.android.gms.maps.internal.ILocationSourceDelegate");
        }

        @Override // com.google.android.gms.internal.maps.zzb
        protected final boolean dispatchTransaction(int r2, Parcel r3, Parcel r4, int r5) throws RemoteException {
            if (r2 != 1) goto L5;
            IBinder r6 = r3.readStrongBinder();
            if (r6 != null) goto L12;
            zzah r7 = null;
        L16:
            activate(r7);
        L17:
            r4.writeNoException();
            return true;
        L12:
            IInterface r8 = r6.queryLocalInterface("com.google.android.gms.maps.internal.IOnLocationChangeListener");
            if ((r8 instanceof zzah) == false) goto L15;
            r7 = (zzah) r8;
            goto L16
        L15:
            r7 = new zzai(r6);
            goto L16
        L5:
            if (r2 == 2) goto L8;
            return false;
        L8:
            deactivate();
            goto L17
        }
    }

    void activate(zzah r1) throws RemoteException;

    void deactivate() throws RemoteException;
}
