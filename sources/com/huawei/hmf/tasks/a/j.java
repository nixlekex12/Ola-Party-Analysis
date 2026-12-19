package com.huawei.hmf.tasks.a;

import android.os.Looper;
import com.huawei.hmf.tasks.OnCanceledListener;
import com.huawei.hmf.tasks.OnFailureListener;
import com.huawei.hmf.tasks.OnSuccessListener;
import com.huawei.hmf.tasks.Task;
import com.huawei.hmf.tasks.TaskCompletionSource;
import com.huawei.hmf.tasks.TaskExecutors;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.Callable;
import java.util.concurrent.CountDownLatch;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.Executor;

/* JADX INFO: loaded from: classes4.dex */
public final class j {

    public static class a<TResult> implements OnCanceledListener, OnFailureListener, OnSuccessListener<TResult> {
        public final CountDownLatch a;

        public a() {
            this.a = new CountDownLatch(1);
        }

        @Override // com.huawei.hmf.tasks.OnCanceledListener
        public final void onCanceled() {
            this.a.countDown();
        }

        @Override // com.huawei.hmf.tasks.OnFailureListener
        public final void onFailure(Exception r1) {
            this.a.countDown();
        }

        @Override // com.huawei.hmf.tasks.OnSuccessListener
        public final void onSuccess(TResult r1) {
            this.a.countDown();
        }
    }

    public j() {
    }

    public static <TResult> Task<TResult> a(TResult r1) {
        TaskCompletionSource r0 = new TaskCompletionSource();
        r0.setResult(r1);
        return r0.getTask();
    }

    public static Task<List<Task<?>>> a(final Collection<? extends Task<?>> r2) {
        return c(r2).continueWith(new AnonymousClass2(r2));
    }

    public static <TResult> TResult a(Task<TResult> r1) throws ExecutionException {
        if (r1.isSuccessful() == false) goto L7;
        return r1.getResult();
    L7:
        throw new ExecutionException(r1.getException());
    }

    public static void a(String r2) {
        if (Looper.myLooper() == Looper.getMainLooper()) goto L6;
        return;
    L6:
        throw new IllegalStateException(r2);
    }

    public static <TResult> Task<List<TResult>> b(final Collection<? extends Task<?>> r2) {
        return (Task<List<TResult>>) c(r2).continueWith(new AnonymousClass3(r2));
    }

    public static Task<Void> c(Collection<? extends Task<?>> r4) {
        if (r4.isEmpty() == true) goto L5;
        Iterator<? extends Task<?>> r0 = r4.iterator();
    L8:
        if (r0.hasNext() == false) goto L14;
        if (r0.next() != null) goto L8;
        throw new NullPointerException("task can not is null");
    L14:
        i r1 = new i();
        e r2 = new e(r4.size(), r1);
        Iterator<? extends Task<?>> r5 = r4.iterator();
    L16:
        if (r5.hasNext() == false) goto L18;
        Task<?> r3 = r5.next();
        r3.addOnSuccessListener(TaskExecutors.immediate(), r2);
        r3.addOnFailureListener(TaskExecutors.immediate(), r2);
        r3.addOnCanceledListener(TaskExecutors.immediate(), r2);
        goto L16
    L18:
        return r1;
    L5:
        return a(null);
    }

    public final <TResult> Task<TResult> a(Executor r3, final Callable<TResult> r4) {
        final TaskCompletionSource r0 = new TaskCompletionSource();
        r3.execute(new AnonymousClass1(this, r0, r4));     // Catch: Exception -> L5
    L8:
        return r0.getTask();
    L5:
        e = move-exception;
        r0.setException(e);
        goto L8
    }
}
