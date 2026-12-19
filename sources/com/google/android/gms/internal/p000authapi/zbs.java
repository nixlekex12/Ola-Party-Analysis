package com.google.android.gms.internal.p000authapi;

import android.os.IInterface;
import android.os.RemoteException;
import com.google.android.gms.auth.api.credentials.Credential;
import com.google.android.gms.common.api.Status;

/* JADX INFO: loaded from: classes3.dex */
public interface zbs extends IInterface {
    void zbb(Status r1, Credential r2) throws RemoteException;

    void zbc(Status r1) throws RemoteException;

    void zbd(Status r1, String r2) throws RemoteException;
}
