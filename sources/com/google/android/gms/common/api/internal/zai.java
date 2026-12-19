package com.google.android.gms.common.api.internal;

import android.os.DeadObjectException;
import android.os.RemoteException;
import androidx.annotation.NonNull;
import com.google.android.gms.common.api.Status;

/* JADX INFO: loaded from: classes2.dex */
public abstract class zai {
    public final int zac;

    public zai(int r1) {
        this.zac = r1;
    }

    static /* bridge */ /* synthetic */ Status zah(RemoteException r2) {
        return new Status(19, r2.getClass().getSimpleName() + ": " + r2.getLocalizedMessage());
    }

    public abstract void zad(@NonNull Status r1);

    public abstract void zae(@NonNull Exception r1);

    public abstract void zaf(zabq r1) throws DeadObjectException;

    public abstract void zag(@NonNull zaad r1, boolean r2);
}
