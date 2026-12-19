package com.google.android.gms.common.moduleinstall.internal;

import android.os.Parcel;
import android.os.RemoteException;
import com.google.android.gms.common.api.Status;
import com.google.android.gms.common.moduleinstall.ModuleAvailabilityResponse;
import com.google.android.gms.common.moduleinstall.ModuleInstallIntentResponse;
import com.google.android.gms.common.moduleinstall.ModuleInstallResponse;

/* JADX INFO: loaded from: classes2.dex */
public abstract class zad extends com.google.android.gms.internal.base.zab implements zae {
    public zad() {
        super("com.google.android.gms.common.moduleinstall.internal.IModuleInstallCallbacks");
    }

    @Override // com.google.android.gms.internal.base.zab
    protected final boolean zaa(int r1, Parcel r2, Parcel r3, int r4) throws RemoteException {
        if (r1 != 1) goto L5;
        Status r5 = (Status) com.google.android.gms.internal.base.zac.zaa(r2, Status.CREATOR);
        ModuleAvailabilityResponse r6 = (ModuleAvailabilityResponse) com.google.android.gms.internal.base.zac.zaa(r2, ModuleAvailabilityResponse.CREATOR);
        com.google.android.gms.internal.base.zac.zab(r2);
        zae(r5, r6);
    L16:
        return true;
    L5:
        if (r1 != 2) goto L7;
        Status r7 = (Status) com.google.android.gms.internal.base.zac.zaa(r2, Status.CREATOR);
        ModuleInstallResponse r8 = (ModuleInstallResponse) com.google.android.gms.internal.base.zac.zaa(r2, ModuleInstallResponse.CREATOR);
        com.google.android.gms.internal.base.zac.zab(r2);
        zad(r7, r8);
        goto L16
    L7:
        if (r1 != 3) goto L9;
        Status r9 = (Status) com.google.android.gms.internal.base.zac.zaa(r2, Status.CREATOR);
        ModuleInstallIntentResponse r10 = (ModuleInstallIntentResponse) com.google.android.gms.internal.base.zac.zaa(r2, ModuleInstallIntentResponse.CREATOR);
        com.google.android.gms.internal.base.zac.zab(r2);
        zac(r9, r10);
        goto L16
    L9:
        if (r1 == 4) goto L12;
        return false;
    L12:
        Status r11 = (Status) com.google.android.gms.internal.base.zac.zaa(r2, Status.CREATOR);
        com.google.android.gms.internal.base.zac.zab(r2);
        zab(r11);
        goto L16
    }
}
