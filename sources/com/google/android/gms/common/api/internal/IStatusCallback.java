package com.google.android.gms.common.api.internal;

import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;
import android.os.RemoteException;
import androidx.annotation.NonNull;
import com.google.android.gms.common.api.Status;

/* JADX INFO: loaded from: classes2.dex */
public interface IStatusCallback extends IInterface {

    public static abstract class Stub extends com.google.android.gms.internal.base.zab implements IStatusCallback {
        public Stub() {
            super("com.google.android.gms.common.api.internal.IStatusCallback");
        }

        @NonNull
        public static IStatusCallback asInterface(@NonNull IBinder r2) {
            if (r2 != null) goto L5;
            return null;
        L5:
            IInterface r0 = r2.queryLocalInterface("com.google.android.gms.common.api.internal.IStatusCallback");
            if ((r0 instanceof IStatusCallback) == false) goto L10;
            return (IStatusCallback) r0;
        L10:
            return new zaby(r2);
        }

        @Override // com.google.android.gms.internal.base.zab
        protected final boolean zaa(int r1, @NonNull Parcel r2, @NonNull Parcel r3, int r4) throws RemoteException {
            if (r1 != 1) goto L6;
            Status r5 = (Status) com.google.android.gms.internal.base.zac.zaa(r2, Status.CREATOR);
            com.google.android.gms.internal.base.zac.zab(r2);
            onResult(r5);
            return true;
        L6:
            return false;
        }
    }

    void onResult(@NonNull Status r1) throws RemoteException;
}
