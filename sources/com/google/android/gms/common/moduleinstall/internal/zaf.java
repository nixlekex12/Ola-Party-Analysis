package com.google.android.gms.common.moduleinstall.internal;

import android.os.IBinder;
import android.os.Parcel;
import android.os.RemoteException;
import com.google.android.gms.common.api.internal.IStatusCallback;

/* JADX INFO: loaded from: classes2.dex */
public final class zaf extends com.google.android.gms.internal.base.zaa {
    zaf(IBinder r2) {
        super(r2, "com.google.android.gms.common.moduleinstall.internal.IModuleInstallService");
    }

    public final void zae(zae r2, ApiFeatureRequest r3) throws RemoteException {
        Parcel r0 = zaa();
        com.google.android.gms.internal.base.zac.zae(r0, r2);
        com.google.android.gms.internal.base.zac.zad(r0, r3);
        zac(1, r0);
    }

    public final void zaf(zae r2, ApiFeatureRequest r3) throws RemoteException {
        Parcel r0 = zaa();
        com.google.android.gms.internal.base.zac.zae(r0, r2);
        com.google.android.gms.internal.base.zac.zad(r0, r3);
        zac(3, r0);
    }

    public final void zag(zae r2, ApiFeatureRequest r3, zah r4) throws RemoteException {
        Parcel r0 = zaa();
        com.google.android.gms.internal.base.zac.zae(r0, r2);
        com.google.android.gms.internal.base.zac.zad(r0, r3);
        com.google.android.gms.internal.base.zac.zae(r0, r4);
        zac(2, r0);
    }

    public final void zah(IStatusCallback r2, ApiFeatureRequest r3) throws RemoteException {
        Parcel r0 = zaa();
        com.google.android.gms.internal.base.zac.zae(r0, r2);
        com.google.android.gms.internal.base.zac.zad(r0, r3);
        zac(4, r0);
    }

    public final void zai(IStatusCallback r2, zah r3) throws RemoteException {
        Parcel r0 = zaa();
        com.google.android.gms.internal.base.zac.zae(r0, r2);
        com.google.android.gms.internal.base.zac.zae(r0, r3);
        zac(6, r0);
    }
}
