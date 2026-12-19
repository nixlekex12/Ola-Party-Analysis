package com.google.android.gms.auth.api.signin.internal;

import android.os.Parcel;
import android.os.RemoteException;
import com.google.android.gms.auth.api.signin.GoogleSignInAccount;
import com.google.android.gms.common.api.Status;

/* JADX INFO: loaded from: classes2.dex */
public abstract class zbq extends com.google.android.gms.internal.p000authapi.zbb implements zbr {
    public zbq() {
        super("com.google.android.gms.auth.api.signin.internal.ISignInCallbacks");
    }

    @Override // com.google.android.gms.internal.p000authapi.zbb
    protected final boolean zba(int r1, Parcel r2, Parcel r3, int r4) throws RemoteException {
        switch(r1) {
            case 101: goto L7;
            case 102: goto L6;
            case 103: goto L5;
            default: goto L3;
        };
    L3:
        return false;
    L5:
        Status r5 = (Status) com.google.android.gms.internal.p000authapi.zbc.zba(r2, Status.CREATOR);
        com.google.android.gms.internal.p000authapi.zbc.zbb(r2);
        zbb(r5);
    L8:
        r3.writeNoException();
        return true;
    L6:
        Status r6 = (Status) com.google.android.gms.internal.p000authapi.zbc.zba(r2, Status.CREATOR);
        com.google.android.gms.internal.p000authapi.zbc.zbb(r2);
        zbc(r6);
        goto L8
    L7:
        GoogleSignInAccount r7 = (GoogleSignInAccount) com.google.android.gms.internal.p000authapi.zbc.zba(r2, GoogleSignInAccount.CREATOR);
        Status r8 = (Status) com.google.android.gms.internal.p000authapi.zbc.zba(r2, Status.CREATOR);
        com.google.android.gms.internal.p000authapi.zbc.zbb(r2);
        zbd(r7, r8);
        goto L8
    }
}
