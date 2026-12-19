package com.google.android.gms.maps.model;

import android.os.RemoteException;
import androidx.annotation.NonNull;
import com.google.android.gms.common.internal.Preconditions;

/* JADX INFO: loaded from: classes3.dex */
public final class IndoorLevel {
    private final com.google.android.gms.internal.maps.zzq zzdg;

    public IndoorLevel(com.google.android.gms.internal.maps.zzq r1) {
        this.zzdg = (com.google.android.gms.internal.maps.zzq) Preconditions.checkNotNull(r1);
    }

    public final void activate() {
        this.zzdg.activate();     // Catch: RemoteException -> L4
        return;
    L4:
        e = move-exception;
        throw new RuntimeRemoteException(e);
    }

    public final boolean equals(Object r2) {
        if ((r2 instanceof IndoorLevel) == true) goto L11;
        return false;
    L11:
        return this.zzdg.zzb(((IndoorLevel) r2).zzdg);
    L8:
        e = move-exception;
        throw new RuntimeRemoteException(e);
    }

    @NonNull
    public final String getName() {
        return this.zzdg.getName();
    L4:
        e = move-exception;
        throw new RuntimeRemoteException(e);
    }

    @NonNull
    public final String getShortName() {
        return this.zzdg.getShortName();
    L4:
        e = move-exception;
        throw new RuntimeRemoteException(e);
    }

    public final int hashCode() {
        return this.zzdg.zzj();
    L4:
        e = move-exception;
        throw new RuntimeRemoteException(e);
    }
}
