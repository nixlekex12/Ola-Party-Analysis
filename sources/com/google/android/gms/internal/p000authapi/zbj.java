package com.google.android.gms.internal.p000authapi;

import android.content.Context;
import android.os.RemoteException;
import com.google.android.gms.common.api.GoogleApiClient;
import com.google.android.gms.common.api.Result;
import com.google.android.gms.common.api.Status;

/* JADX INFO: loaded from: classes3.dex */
final class zbj extends zbm {
    zbj(zbl r1, GoogleApiClient r2) {
        super(r2);
    }

    @Override // com.google.android.gms.common.api.internal.BasePendingResult
    protected final /* bridge */ /* synthetic */ Result createFailedResult(Status r1) {
        return r1;
    }

    @Override // com.google.android.gms.internal.p000authapi.zbm
    protected final void zba(Context r1, zbt r2) throws RemoteException {
        r2.zbf(new zbk(this));
    }
}
