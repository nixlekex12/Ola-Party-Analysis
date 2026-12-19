package com.google.android.gms.internal.p000authapi;

import android.os.IBinder;
import android.os.Parcel;
import android.os.RemoteException;
import com.google.android.gms.auth.api.identity.SaveAccountLinkingTokenRequest;
import com.google.android.gms.auth.api.identity.SavePasswordRequest;

/* JADX INFO: loaded from: classes3.dex */
public final class zbad extends zba {
    zbad(IBinder r2) {
        super(r2, "com.google.android.gms.auth.api.identity.internal.ICredentialSavingService");
    }

    public final void zbc(zbaj r2, SaveAccountLinkingTokenRequest r3) throws RemoteException {
        Parcel r0 = zba();
        zbc.zbd(r0, r2);
        zbc.zbc(r0, r3);
        zbb(1, r0);
    }

    public final void zbd(zbal r2, SavePasswordRequest r3) throws RemoteException {
        Parcel r0 = zba();
        zbc.zbd(r0, r2);
        zbc.zbc(r0, r3);
        zbb(2, r0);
    }
}
