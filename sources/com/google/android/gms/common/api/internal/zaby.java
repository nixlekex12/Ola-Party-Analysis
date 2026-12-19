package com.google.android.gms.common.api.internal;

import android.os.IBinder;
import android.os.RemoteException;
import com.google.android.gms.common.api.Status;

/* JADX INFO: loaded from: classes2.dex */
public final class zaby extends com.google.android.gms.internal.base.zaa implements IStatusCallback {
    zaby(IBinder r2) {
        super(r2, "com.google.android.gms.common.api.internal.IStatusCallback");
    }

    @Override // com.google.android.gms.common.api.internal.IStatusCallback
    public final void onResult(Status r1) throws RemoteException {
        throw null;
    }
}
