package com.google.android.gms.auth.api.signin.internal;

import android.os.RemoteException;
import com.google.android.gms.auth.api.signin.GoogleSignInAccount;
import com.google.android.gms.auth.api.signin.GoogleSignInResult;
import com.google.android.gms.common.api.Status;

/* JADX INFO: loaded from: classes2.dex */
final class zbf extends zba {
    final /* synthetic */ zbg zba;

    zbf(zbg r1) {
        this.zba = r1;
    }

    @Override // com.google.android.gms.auth.api.signin.internal.zba, com.google.android.gms.auth.api.signin.internal.zbr
    public final void zbd(GoogleSignInAccount r3, Status r4) throws RemoteException {
        if (r3 == null) goto L4;
        zbn.zbc(this.zba.zba).zbe(this.zba.zbb, r3);
    L4:
        this.zba.setResult(new GoogleSignInResult(r3, r4));
    }
}
