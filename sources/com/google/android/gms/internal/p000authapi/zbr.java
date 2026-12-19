package com.google.android.gms.internal.p000authapi;

import android.os.Parcel;
import android.os.RemoteException;
import com.google.android.gms.auth.api.credentials.Credential;
import com.google.android.gms.common.api.Status;

/* JADX INFO: loaded from: classes3.dex */
public abstract class zbr extends zbb implements zbs {
    public zbr() {
        super("com.google.android.gms.auth.api.credentials.internal.ICredentialsCallbacks");
    }

    @Override // com.google.android.gms.internal.p000authapi.zbb
    protected final boolean zba(int r2, Parcel r3, Parcel r4, int r5) throws RemoteException {
        if (r2 != 1) goto L5;
        Status r6 = (Status) zbc.zba(r3, Status.CREATOR);
        Credential r0 = (Credential) zbc.zba(r3, Credential.CREATOR);
        zbc.zbb(r3);
        zbb(r6, r0);
    L13:
        r4.writeNoException();
        return true;
    L5:
        if (r2 != 2) goto L7;
        Status r7 = (Status) zbc.zba(r3, Status.CREATOR);
        zbc.zbb(r3);
        zbc(r7);
        goto L13
    L7:
        if (r2 == 3) goto L10;
        return false;
    L10:
        Status r8 = (Status) zbc.zba(r3, Status.CREATOR);
        String r1 = r3.readString();
        zbc.zbb(r3);
        zbd(r8, r1);
        goto L13
    }
}
