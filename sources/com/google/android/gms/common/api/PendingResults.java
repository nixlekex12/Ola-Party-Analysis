package com.google.android.gms.common.api;

import android.os.Looper;
import androidx.annotation.NonNull;
import com.google.android.gms.common.annotation.KeepForSdk;
import com.google.android.gms.common.api.internal.OptionalPendingResultImpl;
import com.google.android.gms.common.api.internal.StatusPendingResult;
import com.google.android.gms.common.internal.Preconditions;

/* JADX INFO: loaded from: classes2.dex */
public final class PendingResults {
    private PendingResults() {
    }

    @NonNull
    public static PendingResult<Status> canceledPendingResult() {
        StatusPendingResult r0 = new StatusPendingResult(Looper.getMainLooper());
        r0.cancel();
        return r0;
    }

    @NonNull
    public static <R extends Result> PendingResult<R> canceledPendingResult(@NonNull R r2) {
        Preconditions.checkNotNull(r2, "Result must not be null");
        if (r2.getStatus().getStatusCode() != 16) goto L5;
        boolean r0 = true;
    L6:
        Preconditions.checkArgument(r0, "Status code must be CommonStatusCodes.CANCELED");
        zaf r1 = new zaf(r2);
        r1.cancel();
        return r1;
    L5:
        r0 = false;
        goto L6
    }

    @NonNull
    @KeepForSdk
    public static <R extends Result> PendingResult<R> immediateFailedResult(@NonNull R r2, @NonNull GoogleApiClient r3) {
        Preconditions.checkNotNull(r2, "Result must not be null");
        Preconditions.checkArgument(!r2.getStatus().isSuccess(), "Status code must not be SUCCESS");
        zag r0 = new zag(r3, r2);
        r0.setResult(r2);
        return r0;
    }

    @NonNull
    public static <R extends Result> OptionalPendingResult<R> immediatePendingResult(@NonNull R r2) {
        Preconditions.checkNotNull(r2, "Result must not be null");
        zah r0 = new zah(null);
        r0.setResult(r2);
        return new OptionalPendingResultImpl(r0);
    }

    @NonNull
    @KeepForSdk
    public static <R extends Result> OptionalPendingResult<R> immediatePendingResult(@NonNull R r1, @NonNull GoogleApiClient r2) {
        Preconditions.checkNotNull(r1, "Result must not be null");
        zah r0 = new zah(r2);
        r0.setResult(r1);
        return new OptionalPendingResultImpl(r0);
    }

    @NonNull
    public static PendingResult<Status> immediatePendingResult(@NonNull Status r2) {
        Preconditions.checkNotNull(r2, "Result must not be null");
        StatusPendingResult r0 = new StatusPendingResult(Looper.getMainLooper());
        r0.setResult(r2);
        return r0;
    }

    @NonNull
    @KeepForSdk
    public static PendingResult<Status> immediatePendingResult(@NonNull Status r1, @NonNull GoogleApiClient r2) {
        Preconditions.checkNotNull(r1, "Result must not be null");
        StatusPendingResult r0 = new StatusPendingResult(r2);
        r0.setResult(r1);
        return r0;
    }
}
