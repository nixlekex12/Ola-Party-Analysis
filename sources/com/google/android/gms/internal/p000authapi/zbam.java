package com.google.android.gms.internal.p000authapi;

import android.os.IBinder;
import android.os.Parcel;
import android.os.RemoteException;
import com.google.android.gms.auth.api.identity.BeginSignInRequest;
import com.google.android.gms.auth.api.identity.GetPhoneNumberHintIntentRequest;
import com.google.android.gms.auth.api.identity.GetSignInIntentRequest;
import com.google.android.gms.common.api.internal.IStatusCallback;

/* JADX INFO: loaded from: classes3.dex */
public final class zbam extends zba {
    zbam(IBinder r2) {
        super(r2, "com.google.android.gms.auth.api.identity.internal.ISignInService");
    }

    public final void zbc(zbac r2, BeginSignInRequest r3) throws RemoteException {
        Parcel r0 = zba();
        zbc.zbd(r0, r2);
        zbc.zbc(r0, r3);
        zbb(1, r0);
    }

    public final void zbd(zbaf r2, GetPhoneNumberHintIntentRequest r3, String r4) throws RemoteException {
        Parcel r0 = zba();
        zbc.zbd(r0, r2);
        zbc.zbc(r0, r3);
        r0.writeString(r4);
        zbb(4, r0);
    }

    public final void zbe(zbah r2, GetSignInIntentRequest r3) throws RemoteException {
        Parcel r0 = zba();
        zbc.zbd(r0, r2);
        zbc.zbc(r0, r3);
        zbb(3, r0);
    }

    public final void zbf(IStatusCallback r2, String r3) throws RemoteException {
        Parcel r0 = zba();
        zbc.zbd(r0, r2);
        r0.writeString(r3);
        zbb(2, r0);
    }
}
