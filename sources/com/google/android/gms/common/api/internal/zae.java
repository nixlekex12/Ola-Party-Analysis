package com.google.android.gms.common.api.internal;

import android.os.DeadObjectException;
import android.util.Log;
import androidx.annotation.NonNull;
import com.google.android.gms.common.api.Status;
import com.google.android.gms.common.internal.Preconditions;

/* JADX INFO: loaded from: classes2.dex */
public final class zae extends zai {
    protected final BaseImplementation.ApiMethodImpl zaa;

    public zae(int r1, BaseImplementation.ApiMethodImpl r2) {
        super(r1);
        this.zaa = (BaseImplementation.ApiMethodImpl) Preconditions.checkNotNull(r2, "Null methods are not runnable.");
    }

    @Override // com.google.android.gms.common.api.internal.zai
    public final void zad(@NonNull Status r3) {
        this.zaa.setFailedResult(r3);     // Catch: IllegalStateException -> L4
        return;
    L4:
        e = move-exception;
        Log.w("ApiCallRunner", "Exception reporting failure", e);
    }

    @Override // com.google.android.gms.common.api.internal.zai
    public final void zae(@NonNull Exception r4) {
        this.zaa.setFailedResult(new Status(10, r4.getClass().getSimpleName() + ": " + r4.getLocalizedMessage()));     // Catch: IllegalStateException -> L5
        return;
    L5:
        e = move-exception;
        Log.w("ApiCallRunner", "Exception reporting failure", e);
    }

    @Override // com.google.android.gms.common.api.internal.zai
    public final void zaf(zabq r2) throws DeadObjectException {
        this.zaa.run(r2.zaf());     // Catch: RuntimeException -> L4
        return;
    L4:
        e = move-exception;
        zae(e);
    }

    @Override // com.google.android.gms.common.api.internal.zai
    public final void zag(@NonNull zaad r2, boolean r3) {
        r2.zac(this.zaa, r3);
    }
}
