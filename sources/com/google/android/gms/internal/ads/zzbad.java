package com.google.android.gms.internal.ads;

import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;
import android.os.RemoteException;

/* JADX INFO: loaded from: classes3.dex */
public class zzbad implements IInterface {
    private final IBinder zza;
    private final String zzb;

    protected zzbad(IBinder r1, String r2) {
        this.zza = r1;
        this.zzb = r2;
    }

    @Override // android.os.IInterface
    public final IBinder asBinder() {
        return this.zza;
    }

    protected final Parcel zza() {
        Parcel r0 = Parcel.obtain();
        r0.writeInterfaceToken(this.zzb);
        return r0;
    }

    protected final Parcel zzdb(int r4, Parcel r5) throws RemoteException {
        Parcel r0 = Parcel.obtain();
        this.zza.transact(r4, r5, r0, 0);     // Catch: Throwable -> L6 RuntimeException -> L8
        r0.readException();     // Catch: Throwable -> L6 RuntimeException -> L8
        r5.recycle();
        return r0;
    L6:
        th = move-exception;
        r5.recycle();
        throw th;
    L8:
        e = move-exception;
        r0.recycle();     // Catch: Throwable -> L6
        throw e;     // Catch: Throwable -> L6
    }

    protected final void zzdc(int r4, Parcel r5) throws RemoteException {
        Parcel r0 = Parcel.obtain();
        this.zza.transact(r4, r5, r0, 0);     // Catch: Throwable -> L6
        r0.readException();     // Catch: Throwable -> L6
        r5.recycle();
        r0.recycle();
        return;
    L6:
        th = move-exception;
        r5.recycle();
        r0.recycle();
        throw th;
    }

    protected final void zzdd(int r4, Parcel r5) throws RemoteException {
        this.zza.transact(r4, r5, null, 1);     // Catch: Throwable -> L5
        r5.recycle();
        return;
    L5:
        th = move-exception;
        r5.recycle();
        throw th;
    }
}
