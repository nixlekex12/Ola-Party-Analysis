package com.google.android.gms.common.internal;

import android.accounts.Account;
import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;
import android.os.RemoteException;
import androidx.annotation.NonNull;

/* JADX INFO: loaded from: classes2.dex */
public interface IAccountAccessor extends IInterface {

    public static abstract class Stub extends com.google.android.gms.internal.common.zzb implements IAccountAccessor {
        public Stub() {
            super("com.google.android.gms.common.internal.IAccountAccessor");
        }

        @NonNull
        public static IAccountAccessor asInterface(@NonNull IBinder r2) {
            if (r2 != null) goto L5;
            return null;
        L5:
            IInterface r0 = r2.queryLocalInterface("com.google.android.gms.common.internal.IAccountAccessor");
            if ((r0 instanceof IAccountAccessor) == false) goto L10;
            return (IAccountAccessor) r0;
        L10:
            return new zzw(r2);
        }

        @Override // com.google.android.gms.internal.common.zzb
        protected final boolean zza(int r1, @NonNull Parcel r2, @NonNull Parcel r3, int r4) throws RemoteException {
            if (r1 != 2) goto L6;
            Account r5 = zzb();
            r3.writeNoException();
            com.google.android.gms.internal.common.zzc.zzd(r3, r5);
            return true;
        L6:
            return false;
        }
    }

    @NonNull
    Account zzb() throws RemoteException;
}
