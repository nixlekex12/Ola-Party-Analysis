package com.google.android.gms.common.api.internal;

import android.os.DeadObjectException;
import android.os.RemoteException;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.google.android.gms.common.Feature;
import com.google.android.gms.common.api.Status;
import com.google.android.gms.tasks.TaskCompletionSource;

/* JADX INFO: loaded from: classes2.dex */
public final class zag extends zac {
    private final TaskApiCall zaa;
    private final TaskCompletionSource zab;
    private final StatusExceptionMapper zad;

    public zag(int r1, TaskApiCall r2, TaskCompletionSource r3, StatusExceptionMapper r4) {
        super(r1);
        this.zab = r3;
        this.zaa = r2;
        this.zad = r4;
        if (r1 == 2) goto L5;
        return;
    L5:
        if (r2.shouldAutoResolveMissingFeatures() == true) goto L8;
        return;
    L8:
        throw new IllegalArgumentException("Best-effort write calls cannot pass methods that should auto-resolve missing features.");
    }

    @Override // com.google.android.gms.common.api.internal.zac
    public final boolean zaa(zabq r1) {
        return this.zaa.shouldAutoResolveMissingFeatures();
    }

    @Override // com.google.android.gms.common.api.internal.zac
    @Nullable
    public final Feature[] zab(zabq r1) {
        return this.zaa.zab();
    }

    @Override // com.google.android.gms.common.api.internal.zai
    public final void zad(@NonNull Status r3) {
        this.zab.trySetException(this.zad.getException(r3));
    }

    @Override // com.google.android.gms.common.api.internal.zai
    public final void zae(@NonNull Exception r2) {
        this.zab.trySetException(r2);
    }

    @Override // com.google.android.gms.common.api.internal.zai
    public final void zaf(zabq r3) throws DeadObjectException {
        this.zaa.doExecute(r3.zaf(), this.zab);     // Catch: RuntimeException -> L4 RemoteException -> L7 DeadObjectException -> L10
        return;
    L10:
        e = move-exception;
        throw e;
    L7:
        e = move-exception;
        zad(zai.zah(e));
        return;
    L4:
        e = move-exception;
        this.zab.trySetException(e);
    }

    @Override // com.google.android.gms.common.api.internal.zai
    public final void zag(@NonNull zaad r2, boolean r3) {
        r2.zad(this.zab, r3);
    }
}
