package com.google.android.gms.internal.p000authapi;

import android.os.IBinder;
import android.os.Parcel;
import android.os.RemoteException;
import com.google.android.gms.auth.api.credentials.CredentialRequest;

/* JADX INFO: loaded from: classes3.dex */
public final class zbt extends zba {
    zbt(IBinder r2) {
        super(r2, "com.google.android.gms.auth.api.credentials.internal.ICredentialsService");
    }

    public final void zbc(zbs r2, zbp r3) throws RemoteException {
        Parcel r0 = zba();
        zbc.zbd(r0, r2);
        zbc.zbc(r0, r3);
        zbb(3, r0);
    }

    public final void zbd(zbs r2, CredentialRequest r3) throws RemoteException {
        Parcel r0 = zba();
        zbc.zbd(r0, r2);
        zbc.zbc(r0, r3);
        zbb(1, r0);
    }

    public final void zbe(zbs r2, zbu r3) throws RemoteException {
        Parcel r0 = zba();
        zbc.zbd(r0, r2);
        zbc.zbc(r0, r3);
        zbb(2, r0);
    }

    public final void zbf(zbs r2) throws RemoteException {
        Parcel r0 = zba();
        zbc.zbd(r0, r2);
        zbb(4, r0);
    }
}
