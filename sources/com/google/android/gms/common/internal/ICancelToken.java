package com.google.android.gms.common.internal;

import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;
import android.os.RemoteException;
import androidx.annotation.NonNull;

/* JADX INFO: loaded from: classes2.dex */
public interface ICancelToken extends IInterface {

    public static abstract class Stub extends com.google.android.gms.internal.common.zzb implements ICancelToken {
        public Stub() {
            super("com.google.android.gms.common.internal.ICancelToken");
        }

        @NonNull
        public static ICancelToken asInterface(@NonNull IBinder r2) {
            if (r2 != null) goto L5;
            return null;
        L5:
            IInterface r0 = r2.queryLocalInterface("com.google.android.gms.common.internal.ICancelToken");
            if ((r0 instanceof ICancelToken) == false) goto L10;
            return (ICancelToken) r0;
        L10:
            return new zzx(r2);
        }

        @Override // com.google.android.gms.internal.common.zzb
        protected final boolean zza(int r1, @NonNull Parcel r2, @NonNull Parcel r3, int r4) throws RemoteException {
            if (r1 != 2) goto L6;
            cancel();
            return true;
        L6:
            return false;
        }
    }

    void cancel() throws RemoteException;
}
