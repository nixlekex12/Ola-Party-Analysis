package com.google.android.gms.common.moduleinstall.internal;

import android.os.IInterface;
import android.os.RemoteException;
import androidx.annotation.Nullable;
import com.google.android.gms.common.api.Status;
import com.google.android.gms.common.moduleinstall.ModuleAvailabilityResponse;
import com.google.android.gms.common.moduleinstall.ModuleInstallIntentResponse;
import com.google.android.gms.common.moduleinstall.ModuleInstallResponse;

/* JADX INFO: loaded from: classes2.dex */
public interface zae extends IInterface {
    void zab(Status r1) throws RemoteException;

    void zac(Status r1, @Nullable ModuleInstallIntentResponse r2) throws RemoteException;

    void zad(Status r1, @Nullable ModuleInstallResponse r2) throws RemoteException;

    void zae(Status r1, @Nullable ModuleAvailabilityResponse r2) throws RemoteException;
}
