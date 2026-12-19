package com.google.android.gms.common.internal;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.google.android.gms.common.annotation.KeepForSdk;
import com.google.android.gms.common.api.PendingResult;
import com.google.android.gms.common.api.Response;
import com.google.android.gms.common.api.Result;
import com.google.android.gms.tasks.Task;
import com.google.android.gms.tasks.TaskCompletionSource;

/* JADX INFO: loaded from: classes2.dex */
@KeepForSdk
public class PendingResultUtil {
    private static final zas zaa = null;

    @KeepForSdk
    public interface ResultConverter<R extends Result, T> {
        @Nullable
        @KeepForSdk
        T convert(@NonNull R r1);
    }

    static {
        zaa = new zao();
    }

    public PendingResultUtil() {
    }

    @NonNull
    @KeepForSdk
    public static <R extends Result, T extends Response<R>> Task<T> toResponseTask(@NonNull PendingResult<R> r1, @NonNull T r2) {
        return toTask(r1, new zaq(r2));
    }

    @NonNull
    @KeepForSdk
    public static <R extends Result, T> Task<T> toTask(@NonNull PendingResult<R> r3, @NonNull ResultConverter<R, T> r4) {
        zas r0 = zaa;
        TaskCompletionSource r1 = new TaskCompletionSource();
        r3.addStatusListener(new zap(r3, r1, r4, r0));
        return r1.getTask();
    }

    @NonNull
    @KeepForSdk
    public static <R extends Result> Task<Void> toVoidTask(@NonNull PendingResult<R> r1) {
        return toTask(r1, new zar());
    }
}
