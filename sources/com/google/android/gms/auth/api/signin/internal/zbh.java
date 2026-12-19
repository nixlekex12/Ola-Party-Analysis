package com.google.android.gms.auth.api.signin.internal;

import android.os.RemoteException;
import com.google.android.gms.common.api.Status;

/* JADX INFO: loaded from: classes2.dex */
final class zbh extends zba {
    final /* synthetic */ zbi zba;

    zbh(zbi r1) {
        this.zba = r1;
    }

    @Override // com.google.android.gms.auth.api.signin.internal.zba, com.google.android.gms.auth.api.signin.internal.zbr
    public final void zbc(Status r2) throws RemoteException {
        this.zba.setResult(r2);
    }
}
