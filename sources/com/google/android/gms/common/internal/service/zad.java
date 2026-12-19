package com.google.android.gms.common.internal.service;

import android.os.RemoteException;
import com.google.android.gms.common.api.Status;
import com.google.android.gms.common.api.internal.BaseImplementation;

/* JADX INFO: loaded from: classes2.dex */
final class zad extends zaa {
    private final BaseImplementation.ResultHolder zaa;

    public zad(BaseImplementation.ResultHolder r1) {
        this.zaa = r1;
    }

    @Override // com.google.android.gms.common.internal.service.zaa, com.google.android.gms.common.internal.service.zak
    public final void zab(int r3) throws RemoteException {
        this.zaa.setResult(new Status(r3));
    }
}
