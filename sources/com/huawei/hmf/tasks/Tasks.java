package com.huawei.hmf.tasks;

import com.huawei.hmf.tasks.a.i;
import com.huawei.hmf.tasks.a.j;
import java.util.Arrays;
import java.util.Collection;
import java.util.List;
import java.util.concurrent.Callable;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.Executor;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.TimeoutException;

/* JADX INFO: loaded from: classes4.dex */
public class Tasks {
    private static j IMPL;

    static {
        IMPL = new j();
    }

    public Tasks() {
    }

    public static Task<List<Task<?>>> allOf(Collection<? extends Task<?>> r0) {
        return j.a(r0);
    }

    public static Task<List<Task<?>>> allOf(Task<?>... r0) {
        return j.a(Arrays.asList(r0));
    }

    public static <TResult> TResult await(Task<TResult> r2) throws ExecutionException, InterruptedException {
        j.a("await must not be called on the UI thread");
        if (r2.isComplete() == true) goto L5;
        j.a r0 = new j.a();
        r2.addOnSuccessListener(r0).addOnFailureListener(r0);
        r0.a.await();
        return (TResult) j.a(r2);
    L5:
        return (TResult) j.a(r2);
    }

    public static <TResult> TResult await(Task<TResult> r2, long r3, TimeUnit r5) throws ExecutionException, InterruptedException, TimeoutException {
        j.a("await must not be called on the UI thread");
        if (r2.isComplete() == true) goto L10;
        j.a r0 = new j.a();
        r2.addOnSuccessListener(r0).addOnFailureListener(r0);
        if (r0.a.await(r3, r5) == true) goto L10;
        throw new TimeoutException("Timed out waiting for Task");
    L10:
        return (TResult) j.a(r2);
    }

    public static <TResult> Task<TResult> call(Callable<TResult> r2) {
        return IMPL.a(TaskExecutors.immediate(), r2);
    }

    public static <TResult> Task<TResult> callInBackground(Callable<TResult> r2) {
        return IMPL.a(TaskExecutors.background(), r2);
    }

    public static <TResult> Task<TResult> callInBackground(Executor r1, Callable<TResult> r2) {
        return IMPL.a(r1, r2);
    }

    public static <TResult> Task<TResult> fromCanceled() {
        i r0 = new i();
        r0.a();
        return r0;
    }

    public static <TResult> Task<TResult> fromException(Exception r1) {
        TaskCompletionSource r0 = new TaskCompletionSource();
        r0.setException(r1);
        return r0.getTask();
    }

    public static <TResult> Task<TResult> fromResult(TResult r0) {
        return j.a(r0);
    }

    public static Task<Void> join(Collection<? extends Task<?>> r0) {
        return j.c(r0);
    }

    public static Task<Void> join(Task<?>... r0) {
        return j.c(Arrays.asList(r0));
    }

    public static <TResult> Task<List<TResult>> successOf(Collection<? extends Task<TResult>> r0) {
        return j.b(r0);
    }

    public static <TResult> Task<List<TResult>> successOf(Task<?>... r0) {
        return j.b(Arrays.asList(r0));
    }
}
