package com.google.android.gms.common.api.internal;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.google.android.gms.common.annotation.KeepForSdk;
import com.google.android.gms.common.api.Status;
import com.google.android.gms.common.internal.ApiExceptionUtil;
import com.google.android.gms.tasks.Task;
import com.google.android.gms.tasks.TaskCompletionSource;
import com.google.errorprone.annotations.ResultIgnorabilityUnspecified;

/* JADX INFO: loaded from: classes2.dex */
@KeepForSdk
public class TaskUtil {
    public TaskUtil() {
    }

    @KeepForSdk
    public static void setResultOrApiException(@NonNull Status r1, @NonNull TaskCompletionSource<Void> r2) {
        setResultOrApiException(r1, null, r2);
    }

    @KeepForSdk
    public static <ResultT> void setResultOrApiException(@NonNull Status r1, @Nullable ResultT r2, @NonNull TaskCompletionSource<ResultT> r3) {
        if (r1.isSuccess() == false) goto L6;
        r3.setResult(r2);
        return;
    L6:
        r3.setException(ApiExceptionUtil.fromStatus(r1));
    }

    @NonNull
    @KeepForSdk
    @Deprecated
    public static Task<Void> toVoidTaskThatFailsOnFalse(@NonNull Task<Boolean> r1) {
        return r1.continueWith(new zacx());
    }

    @ResultIgnorabilityUnspecified
    @KeepForSdk
    public static <ResultT> boolean trySetResultOrApiException(@NonNull Status r1, @Nullable ResultT r2, @NonNull TaskCompletionSource<ResultT> r3) {
        if (r1.isSuccess() == false) goto L7;
        return r3.trySetResult(r2);
    L7:
        return r3.trySetException(ApiExceptionUtil.fromStatus(r1));
    }
}
