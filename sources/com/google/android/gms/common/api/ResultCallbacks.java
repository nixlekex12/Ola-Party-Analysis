package com.google.android.gms.common.api;

import android.util.Log;
import androidx.annotation.NonNull;
import com.google.android.gms.common.annotation.KeepForSdk;
import com.google.android.gms.common.api.Result;

/* JADX INFO: loaded from: classes2.dex */
public abstract class ResultCallbacks<R extends Result> implements ResultCallback<R> {
    public ResultCallbacks() {
    }

    public abstract void onFailure(@NonNull Status r1);

    @Override // com.google.android.gms.common.api.ResultCallback
    @KeepForSdk
    public final void onResult(@NonNull R r3) {
        Status r0 = r3.getStatus();
        if (r0.isSuccess() == false) goto L6;
        onSuccess(r3);
        return;
    L6:
        onFailure(r0);
        if ((r3 instanceof Releasable) == false) goto L15;
        ((Releasable) r3).release();     // Catch: RuntimeException -> L10
        return;
    L10:
        e = move-exception;
        Log.w("ResultCallbacks", "Unable to release ".concat(String.valueOf(r3)), e);
        return;
    }

    public abstract void onSuccess(@NonNull R r1);
}
