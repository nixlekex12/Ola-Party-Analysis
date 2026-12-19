package com.google.android.gms.common.api;

import androidx.annotation.NonNull;
import com.google.android.gms.common.internal.Preconditions;
import com.google.errorprone.annotations.ResultIgnorabilityUnspecified;
import java.util.concurrent.TimeUnit;

/* JADX INFO: loaded from: classes2.dex */
public final class BatchResult implements Result {
    private final Status zaa;
    private final PendingResult[] zab;

    BatchResult(Status r1, PendingResult[] r2) {
        this.zaa = r1;
        this.zab = r2;
    }

    @Override // com.google.android.gms.common.api.Result
    @NonNull
    public Status getStatus() {
        return this.zaa;
    }

    @NonNull
    @ResultIgnorabilityUnspecified
    public <R extends Result> R take(@NonNull BatchResultToken<R> r4) {
        if (r4.mId >= this.zab.length) goto L5;
        boolean r0 = true;
    L6:
        Preconditions.checkArgument(r0, "The result token does not belong to this batch");
        return (R) this.zab[r4.mId].await(0, TimeUnit.MILLISECONDS);
    L5:
        r0 = false;
        goto L6
    }
}
