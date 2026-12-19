package com.google.android.play.core.splitinstall.internal;

import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;
import android.os.RemoteException;

/* JADX INFO: loaded from: classes3.dex */
public class zzk implements IInterface {
    private final IBinder zza;
    private final String zzb;

    protected zzk(IBinder r1, String r2) {
        this.zza = r1;
        this.zzb = "com.google.android.play.core.splitinstall.protocol.ISplitInstallService";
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

    protected final void zzb(int r4, Parcel r5) throws RemoteException {
        this.zza.transact(r4, r5, null, 1);     // Catch: Throwable -> L5
        r5.recycle();
        return;
    L5:
        th = move-exception;
        r5.recycle();
        throw th;
    }
}
