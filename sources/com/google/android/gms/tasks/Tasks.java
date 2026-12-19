package com.google.android.gms.tasks;

import android.os.Looper;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.google.android.gms.common.internal.Preconditions;
import java.util.Arrays;
import java.util.Collection;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.Callable;
import java.util.concurrent.CancellationException;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.Executor;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.TimeoutException;

/* JADX INFO: loaded from: classes3.dex */
public final class Tasks {
    private Tasks() {
    }

    public static <TResult> TResult await(@NonNull Task<TResult> r2) throws ExecutionException, InterruptedException {
        Preconditions.checkNotMainThread();
        Preconditions.checkNotGoogleApiHandlerThread();
        Preconditions.checkNotNull(r2, "Task must not be null");
        if (r2.isComplete() == true) goto L5;
        zzad r0 = new zzad(null);
        zzb(r2, r0);
        r0.zza();
        return (TResult) zza(r2);
    L5:
        return (TResult) zza(r2);
    }

    public static <TResult> TResult await(@NonNull Task<TResult> r2, long r3, @NonNull TimeUnit r5) throws ExecutionException, InterruptedException, TimeoutException {
        Preconditions.checkNotMainThread();
        Preconditions.checkNotGoogleApiHandlerThread();
        Preconditions.checkNotNull(r2, "Task must not be null");
        Preconditions.checkNotNull(r5, "TimeUnit must not be null");
        if (r2.isComplete() == true) goto L5;
        zzad r0 = new zzad(null);
        zzb(r2, r0);
        if (r0.zzb(r3, r5) == false) goto L11;
        return (TResult) zza(r2);
    L11:
        throw new TimeoutException("Timed out waiting for Task");
    L5:
        return (TResult) zza(r2);
    }

    @NonNull
    @Deprecated
    public static <TResult> Task<TResult> call(@NonNull Callable<TResult> r1) {
        return call(TaskExecutors.MAIN_THREAD, r1);
    }

    @NonNull
    @Deprecated
    public static <TResult> Task<TResult> call(@NonNull Executor r2, @NonNull Callable<TResult> r3) {
        Preconditions.checkNotNull(r2, "Executor must not be null");
        Preconditions.checkNotNull(r3, "Callback must not be null");
        zzw r0 = new zzw();
        r2.execute(new zzz(r0, r3));
        return r0;
    }

    @NonNull
    public static <TResult> Task<TResult> forCanceled() {
        zzw r0 = new zzw();
        r0.zzc();
        return r0;
    }

    @NonNull
    public static <TResult> Task<TResult> forException(@NonNull Exception r1) {
        zzw r0 = new zzw();
        r0.zza(r1);
        return r0;
    }

    @NonNull
    public static <TResult> Task<TResult> forResult(TResult r1) {
        zzw r0 = new zzw();
        r0.zzb(r1);
        return r0;
    }

    @NonNull
    public static Task<Void> whenAll(@Nullable Collection<? extends Task<?>> r3) {
        if (r3 == null) goto L20;
        if (r3.isEmpty() == true) goto L20;
        Iterator<? extends Task<?>> r0 = r3.iterator();
    L8:
        if (r0.hasNext() == false) goto L14;
        if (r0.next() != null) goto L8;
        throw new NullPointerException("null tasks are not accepted");
    L14:
        zzw r1 = new zzw();
        zzaf r2 = new zzaf(r3.size(), r1);
        Iterator<? extends Task<?>> r4 = r3.iterator();
    L16:
        if (r4.hasNext() == false) goto L18;
        zzb(r4.next(), r2);
        goto L16
    L18:
        return r1;
    L20:
        return forResult(null);
    }

    @NonNull
    public static Task<Void> whenAll(@Nullable Task<?>... r1) {
        if (r1 == null) goto L9;
        if (r1.length == 0) goto L9;
        return whenAll(Arrays.asList(r1));
    L9:
        return forResult(null);
    }

    @NonNull
    public static Task<List<Task<?>>> whenAllComplete(@Nullable Collection<? extends Task<?>> r1) {
        return whenAllComplete(TaskExecutors.MAIN_THREAD, r1);
    }

    @NonNull
    public static Task<List<Task<?>>> whenAllComplete(@NonNull Executor r2, @Nullable Collection<? extends Task<?>> r3) {
        if (r3 == null) goto L9;
        if (r3.isEmpty() == true) goto L9;
        return whenAll(r3).continueWithTask(r2, new zzab(r3));
    L9:
        return forResult(Collections.emptyList());
    }

    @NonNull
    public static Task<List<Task<?>>> whenAllComplete(@NonNull Executor r1, @Nullable Task<?>... r2) {
        if (r2 == null) goto L9;
        if (r2.length == 0) goto L9;
        return whenAllComplete(r1, Arrays.asList(r2));
    L9:
        return forResult(Collections.emptyList());
    }

    @NonNull
    public static Task<List<Task<?>>> whenAllComplete(@Nullable Task<?>... r1) {
        if (r1 == null) goto L9;
        if (r1.length == 0) goto L9;
        return whenAllComplete(Arrays.asList(r1));
    L9:
        return forResult(Collections.emptyList());
    }

    @NonNull
    public static <TResult> Task<List<TResult>> whenAllSuccess(@Nullable Collection<? extends Task> r1) {
        return whenAllSuccess(TaskExecutors.MAIN_THREAD, r1);
    }

    @NonNull
    public static <TResult> Task<List<TResult>> whenAllSuccess(@NonNull Executor r2, @Nullable Collection<? extends Task> r3) {
        if (r3 == null) goto L9;
        if (r3.isEmpty() == true) goto L9;
        return (Task<List<TResult>>) whenAll(r3).continueWith(r2, new zzaa(r3));
    L9:
        return forResult(Collections.emptyList());
    }

    @NonNull
    public static <TResult> Task<List<TResult>> whenAllSuccess(@NonNull Executor r1, @Nullable Task... r2) {
        if (r2 == null) goto L9;
        if (r2.length == 0) goto L9;
        return whenAllSuccess(r1, Arrays.asList(r2));
    L9:
        return forResult(Collections.emptyList());
    }

    @NonNull
    public static <TResult> Task<List<TResult>> whenAllSuccess(@Nullable Task... r1) {
        if (r1 == null) goto L9;
        if (r1.length == 0) goto L9;
        return whenAllSuccess(Arrays.asList(r1));
    L9:
        return forResult(Collections.emptyList());
    }

    @NonNull
    public static <T> Task<T> withTimeout(@NonNull Task<T> r4, long r5, @NonNull TimeUnit r7) {
        Preconditions.checkNotNull(r4, "Task must not be null");
        if (r5 <= 0) goto L5;
        boolean r0 = true;
    L6:
        Preconditions.checkArgument(r0, "Timeout must be positive");
        Preconditions.checkNotNull(r7, "TimeUnit must not be null");
        final zzb r1 = new zzb();
        final TaskCompletionSource r2 = new TaskCompletionSource(r1);
        final com.google.android.gms.internal.tasks.zza r3 = new com.google.android.gms.internal.tasks.zza(Looper.getMainLooper());
        r3.postDelayed(new zzx(r2), r7.toMillis(r5));
        r4.addOnCompleteListener(new zzy(r3, r2, r1));
        return r2.getTask();
    L5:
        r0 = false;
        goto L6
    }

    private static Object zza(@NonNull Task r1) throws ExecutionException {
        if (r1.isSuccessful() == false) goto L7;
        return r1.getResult();
    L7:
        if (r1.isCanceled() == false) goto L11;
        throw new CancellationException("Task is already canceled");
    L11:
        throw new ExecutionException(r1.getException());
    }

    private static void zzb(Task r1, zzae r2) {
        Executor r0 = TaskExecutors.zza;
        r1.addOnSuccessListener(r0, r2);
        r1.addOnFailureListener(r0, r2);
        r1.addOnCanceledListener(r0, r2);
    }
}
