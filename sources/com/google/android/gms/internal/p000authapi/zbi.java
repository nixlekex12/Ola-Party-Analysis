package com.google.android.gms.internal.p000authapi;

import android.content.Context;
import android.os.RemoteException;
import com.google.android.gms.auth.api.credentials.Credential;
import com.google.android.gms.common.api.GoogleApiClient;
import com.google.android.gms.common.api.Result;
import com.google.android.gms.common.api.Status;

/* JADX INFO: loaded from: classes3.dex */
final class zbi extends zbm {
    final /* synthetic */ Credential zba;

    zbi(zbl r1, GoogleApiClient r2, Credential r3) {
        this.zba = r3;
        super(r2);
    }

    @Override // com.google.android.gms.common.api.internal.BasePendingResult
    protected final /* bridge */ /* synthetic */ Result createFailedResult(Status r1) {
        return r1;
    }

    @Override // com.google.android.gms.internal.p000authapi.zbm
    protected final void zba(Context r3, zbt r4) throws RemoteException {
        r4.zbc(new zbk(this), new zbp(this.zba));
    }
}
