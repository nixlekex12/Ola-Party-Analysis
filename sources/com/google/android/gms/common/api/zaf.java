package com.google.android.gms.common.api;

import android.os.Looper;
import com.google.android.gms.common.api.Result;
import com.google.android.gms.common.api.internal.BasePendingResult;

/* JADX INFO: loaded from: classes2.dex */
final class zaf<R extends Result> extends BasePendingResult<R> {
    private final Result zae;

    public zaf(Result r2) {
        super(Looper.getMainLooper());
        this.zae = r2;
    }

    @Override // com.google.android.gms.common.api.internal.BasePendingResult
    protected final R createFailedResult(Status r2) {
        if (r2.getStatusCode() != this.zae.getStatus().getStatusCode()) goto L7;
        return (R) this.zae;
    L7:
        throw new UnsupportedOperationException("Creating failed results is not supported");
    }
}
