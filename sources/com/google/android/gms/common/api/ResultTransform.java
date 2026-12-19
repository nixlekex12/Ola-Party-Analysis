package com.google.android.gms.common.api;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.annotation.WorkerThread;
import com.google.android.gms.common.api.Result;
import com.google.android.gms.common.api.internal.zacp;

/* JADX INFO: loaded from: classes2.dex */
public abstract class ResultTransform<R extends Result, S extends Result> {
    public ResultTransform() {
    }

    @NonNull
    public final PendingResult<S> createFailedResult(@NonNull Status r2) {
        return new zacp(r2);
    }

    @NonNull
    public Status onFailure(@NonNull Status r1) {
        return r1;
    }

    @Nullable
    @WorkerThread
    public abstract PendingResult<S> onSuccess(@NonNull R r1);
}
