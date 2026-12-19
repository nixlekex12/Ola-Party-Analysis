package com.google.android.gms.internal.p000authapi;

import android.content.Context;
import android.os.RemoteException;
import com.google.android.gms.auth.api.credentials.CredentialRequest;
import com.google.android.gms.common.api.GoogleApiClient;
import com.google.android.gms.common.api.Result;
import com.google.android.gms.common.api.Status;

/* JADX INFO: loaded from: classes3.dex */
final class zbg extends zbm {
    final /* synthetic */ CredentialRequest zba;

    zbg(zbl r1, GoogleApiClient r2, CredentialRequest r3) {
        this.zba = r3;
        super(r2);
    }

    @Override // com.google.android.gms.common.api.internal.BasePendingResult
    protected final /* synthetic */ Result createFailedResult(Status r3) {
        return new zbe(r3, null);
    }

    @Override // com.google.android.gms.internal.p000authapi.zbm
    protected final void zba(Context r2, zbt r3) throws RemoteException {
        r3.zbd(new zbf(this), this.zba);
    }
}
