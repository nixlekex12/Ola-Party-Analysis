package com.google.android.gms.common.internal;

import android.os.IBinder;
import android.os.Parcel;
import android.os.RemoteException;
import com.google.android.gms.dynamic.IObjectWrapper;

/* JADX INFO: loaded from: classes2.dex */
public final class zam extends com.google.android.gms.internal.base.zaa {
    zam(IBinder r2) {
        super(r2, "com.google.android.gms.common.internal.ISignInButtonCreator");
    }

    public final IObjectWrapper zae(IObjectWrapper r2, zax r3) throws RemoteException {
        Parcel r0 = zaa();
        com.google.android.gms.internal.base.zac.zae(r0, r2);
        com.google.android.gms.internal.base.zac.zad(r0, r3);
        Parcel r4 = zab(2, r0);
        IObjectWrapper r5 = IObjectWrapper.Stub.asInterface(r4.readStrongBinder());
        r4.recycle();
        return r5;
    }
}
