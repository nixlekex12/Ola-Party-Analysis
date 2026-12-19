package com.google.android.gms.signin.internal;

import android.os.Parcel;
import android.os.RemoteException;
import com.google.android.gms.auth.api.signin.GoogleSignInAccount;
import com.google.android.gms.common.ConnectionResult;
import com.google.android.gms.common.api.Status;

/* JADX INFO: loaded from: classes3.dex */
public abstract class zad extends com.google.android.gms.internal.base.zab implements zae {
    public zad() {
        super("com.google.android.gms.signin.internal.ISignInCallbacks");
    }

    @Override // com.google.android.gms.internal.base.zab
    protected final boolean zaa(int r1, Parcel r2, Parcel r3, int r4) throws RemoteException {
        switch(r1) {
            case 3: goto L9;
            case 4: goto L8;
            case 5: goto L3;
            case 6: goto L8;
            case 7: goto L7;
            case 8: goto L6;
            case 9: goto L5;
            default: goto L3;
        };
    L3:
        return false;
    L5:
        zag r5 = (zag) com.google.android.gms.internal.base.zac.zaa(r2, zag.CREATOR);
    L10:
        com.google.android.gms.internal.base.zac.zab(r2);
    L11:
        r3.writeNoException();
        return true;
    L6:
        zak r6 = (zak) com.google.android.gms.internal.base.zac.zaa(r2, zak.CREATOR);
        com.google.android.gms.internal.base.zac.zab(r2);
        zab(r6);
        goto L11
    L7:
        Status r7 = (Status) com.google.android.gms.internal.base.zac.zaa(r2, Status.CREATOR);
        GoogleSignInAccount r8 = (GoogleSignInAccount) com.google.android.gms.internal.base.zac.zaa(r2, GoogleSignInAccount.CREATOR);
        goto L10
    L8:
        Status r9 = (Status) com.google.android.gms.internal.base.zac.zaa(r2, Status.CREATOR);
        goto L10
    L9:
        ConnectionResult r10 = (ConnectionResult) com.google.android.gms.internal.base.zac.zaa(r2, ConnectionResult.CREATOR);
        zaa r11 = (zaa) com.google.android.gms.internal.base.zac.zaa(r2, zaa.CREATOR);
        goto L10
    }
}
