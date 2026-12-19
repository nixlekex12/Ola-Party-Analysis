package com.google.android.gms.common.api.internal;

import android.os.DeadObjectException;
import android.os.RemoteException;
import androidx.annotation.NonNull;
import com.google.android.gms.common.api.ApiException;
import com.google.android.gms.common.api.Status;
import com.google.android.gms.tasks.TaskCompletionSource;

/* JADX INFO: loaded from: classes2.dex */
abstract class zad extends zac {
    protected final TaskCompletionSource zaa;

    public zad(int r1, TaskCompletionSource r2) {
        super(r1);
        this.zaa = r2;
    }

    protected abstract void zac(zabq r1) throws RemoteException;

    @Override // com.google.android.gms.common.api.internal.zai
    public final void zad(@NonNull Status r3) {
        this.zaa.trySetException(new ApiException(r3));
    }

    @Override // com.google.android.gms.common.api.internal.zai
    public final void zae(@NonNull Exception r2) {
        this.zaa.trySetException(r2);
    }

    @Override // com.google.android.gms.common.api.internal.zai
    public final void zaf(zabq r2) throws DeadObjectException {
        zac(r2);     // Catch: RuntimeException -> L4 RemoteException -> L7 DeadObjectException -> L10
        return;
    L10:
        e = move-exception;
        zad(zai.zah(e));
        throw e;
    L7:
        e = move-exception;
        zad(zai.zah(e));
        return;
    L4:
        e = move-exception;
        this.zaa.trySetException(e);
    }

    @Override // com.google.android.gms.common.api.internal.zai
    public void zag(@NonNull zaad r1, boolean r2) {
    }
}
