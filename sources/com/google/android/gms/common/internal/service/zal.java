package com.google.android.gms.common.internal.service;

import android.os.IBinder;
import android.os.Parcel;
import android.os.RemoteException;

/* JADX INFO: loaded from: classes2.dex */
public final class zal extends com.google.android.gms.internal.base.zaa {
    zal(IBinder r2) {
        super(r2, "com.google.android.gms.common.internal.service.ICommonService");
    }

    public final void zae(zak r2) throws RemoteException {
        Parcel r0 = zaa();
        com.google.android.gms.internal.base.zac.zae(r0, r2);
        zad(1, r0);
    }
}
