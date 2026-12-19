package com.google.android.gms.internal.p000authapi;

import android.os.IBinder;
import android.os.Parcel;
import android.os.RemoteException;
import com.google.android.gms.auth.api.identity.AuthorizationRequest;

/* JADX INFO: loaded from: classes3.dex */
public final class zbaa extends zba {
    zbaa(IBinder r2) {
        super(r2, "com.google.android.gms.auth.api.identity.internal.IAuthorizationService");
    }

    public final void zbc(zbz r2, AuthorizationRequest r3) throws RemoteException {
        Parcel r0 = zba();
        zbc.zbd(r0, r2);
        zbc.zbc(r0, r3);
        zbb(1, r0);
    }
}
