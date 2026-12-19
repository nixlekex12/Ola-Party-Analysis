package com.google.android.gms.common.moduleinstall.internal;

import android.os.Parcel;
import android.os.RemoteException;
import com.google.android.gms.common.moduleinstall.ModuleInstallStatusUpdate;

/* JADX INFO: loaded from: classes2.dex */
public abstract class zag extends com.google.android.gms.internal.base.zab implements zah {
    public zag() {
        super("com.google.android.gms.common.moduleinstall.internal.IModuleInstallStatusListener");
    }

    @Override // com.google.android.gms.internal.base.zab
    protected final boolean zaa(int r1, Parcel r2, Parcel r3, int r4) throws RemoteException {
        if (r1 != 1) goto L6;
        ModuleInstallStatusUpdate r5 = (ModuleInstallStatusUpdate) com.google.android.gms.internal.base.zac.zaa(r2, ModuleInstallStatusUpdate.CREATOR);
        com.google.android.gms.internal.base.zac.zab(r2);
        zab(r5);
        return true;
    L6:
        return false;
    }
}
