package com.google.android.gms.common.internal.service;

import android.os.IBinder;
import android.os.Parcel;
import android.os.RemoteException;
import com.google.android.gms.common.internal.TelemetryData;

/* JADX INFO: loaded from: classes2.dex */
public final class zai extends com.google.android.gms.internal.base.zaa {
    zai(IBinder r2) {
        super(r2, "com.google.android.gms.common.internal.service.IClientTelemetryService");
    }

    public final void zae(TelemetryData r2) throws RemoteException {
        Parcel r0 = zaa();
        com.google.android.gms.internal.base.zac.zad(r0, r2);
        zad(1, r0);
    }
}
