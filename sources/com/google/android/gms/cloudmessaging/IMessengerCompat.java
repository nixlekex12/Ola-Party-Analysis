package com.google.android.gms.cloudmessaging;

import android.os.Binder;
import android.os.IBinder;
import android.os.IInterface;
import android.os.Message;
import android.os.Parcel;
import android.os.RemoteException;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;

/* JADX INFO: loaded from: classes2.dex */
interface IMessengerCompat extends IInterface {

    public static class Impl extends Binder implements IMessengerCompat {
        @Override // android.os.IInterface
        @NonNull
        public IBinder asBinder() {
            throw null;
        }

        @Override // android.os.Binder
        public boolean onTransact(int r1, @NonNull Parcel r2, @Nullable Parcel r3, int r4) throws RemoteException {
            throw null;
        }

        @Override // com.google.android.gms.cloudmessaging.IMessengerCompat
        public void send(@NonNull Message r1) throws RemoteException {
            throw null;
        }
    }

    public static class Proxy implements IMessengerCompat {
        private final IBinder zza;

        Proxy(@NonNull IBinder r1) {
            this.zza = r1;
        }

        @Override // android.os.IInterface
        @NonNull
        public IBinder asBinder() {
            return this.zza;
        }

        @Override // com.google.android.gms.cloudmessaging.IMessengerCompat
        public void send(@NonNull Message r4) throws RemoteException {
            Parcel r0 = Parcel.obtain();
            r0.writeInterfaceToken("com.google.android.gms.iid.IMessengerCompat");
            r0.writeInt(1);
            r4.writeToParcel(r0, 0);
            this.zza.transact(1, r0, null, 1);     // Catch: Throwable -> L6
            r0.recycle();
            return;
        L6:
            th = move-exception;
            r0.recycle();
            throw th;
        }
    }

    void send(@NonNull Message r1) throws RemoteException;
}
