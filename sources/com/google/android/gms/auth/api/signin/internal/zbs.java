package com.google.android.gms.auth.api.signin.internal;

import android.os.IBinder;
import android.os.Parcel;
import android.os.RemoteException;
import com.google.android.gms.auth.api.signin.GoogleSignInOptions;
import com.google.android.gms.location.LocationRequest;

/* JADX INFO: loaded from: classes2.dex */
public final class zbs extends com.google.android.gms.internal.p000authapi.zba {
    zbs(IBinder r2) {
        super(r2, "com.google.android.gms.auth.api.signin.internal.ISignInService");
    }

    public final void zbc(zbr r2, GoogleSignInOptions r3) throws RemoteException {
        Parcel r0 = zba();
        com.google.android.gms.internal.p000authapi.zbc.zbd(r0, r2);
        com.google.android.gms.internal.p000authapi.zbc.zbc(r0, r3);
        zbb(103, r0);
    }

    public final void zbd(zbr r2, GoogleSignInOptions r3) throws RemoteException {
        Parcel r0 = zba();
        com.google.android.gms.internal.p000authapi.zbc.zbd(r0, r2);
        com.google.android.gms.internal.p000authapi.zbc.zbc(r0, r3);
        zbb(LocationRequest.PRIORITY_BALANCED_POWER_ACCURACY, r0);
    }

    public final void zbe(zbr r2, GoogleSignInOptions r3) throws RemoteException {
        Parcel r0 = zba();
        com.google.android.gms.internal.p000authapi.zbc.zbd(r0, r2);
        com.google.android.gms.internal.p000authapi.zbc.zbc(r0, r3);
        zbb(101, r0);
    }
}
