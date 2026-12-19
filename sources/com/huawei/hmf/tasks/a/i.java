package com.huawei.hmf.tasks.a;

import android.app.Activity;
import com.huawei.hmf.tasks.Continuation;
import com.huawei.hmf.tasks.ExecuteResult;
import com.huawei.hmf.tasks.OnCanceledListener;
import com.huawei.hmf.tasks.OnCompleteListener;
import com.huawei.hmf.tasks.OnFailureListener;
import com.huawei.hmf.tasks.OnSuccessListener;
import com.huawei.hmf.tasks.SuccessContinuation;
import com.huawei.hmf.tasks.Task;
import com.huawei.hmf.tasks.TaskExecutors;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.Executor;

/* JADX INFO: loaded from: classes4.dex */
public final class i<TResult> extends Task<TResult> {
    private final Object a;
    private boolean b;
    private volatile boolean c;
    private TResult d;
    private Exception e;
    private List<ExecuteResult<TResult>> f;

    public i() {
        this.a = new Object();
        this.f = new ArrayList();
    }

    private Task<TResult> a(ExecuteResult<TResult> r4) {
        Object r0 = this.a;
        monitor-enter(r0);
        boolean r1 = isComplete();     // Catch: Throwable -> L11
        if (r1 == true) goto L7;
        this.f.add(r4);     // Catch: Throwable -> L11
    L7:
        monitor-exit(r0);     // Catch: Throwable -> L11
        if (r1 == false) goto L10;
        r4.onComplete(this);
    L10:
        return this;
    L11:
        th = move-exception;
        throw th;
    }

    private void b() {
        Object r0 = this.a;
        monitor-enter(r0);
        Iterator<ExecuteResult<TResult>> r1 = this.f.iterator();     // Catch: Throwable -> L18
    L6:
        if (r1.hasNext() == false) goto L15;
        r1.next().onComplete(this);     // Catch: Exception -> L10 RuntimeException -> L13 Throwable -> L18
    L13:
        e = move-exception;
        throw e;     // Catch: Throwable -> L18
    L10:
        e = move-exception;
        throw new RuntimeException(e);     // Catch: Throwable -> L18
    L15:
        this.f = null;     // Catch: Throwable -> L18
        monitor-exit(r0);     // Catch: Throwable -> L18
        return;
    L18:
        th = move-exception;
        throw th;
    }

    public final void a(Exception r3) {
        Object r0 = this.a;
        monitor-enter(r0);
    L11:
        th = move-exception;
        throw th;
    L5:
        if (this.b == false) goto L8;
        monitor-exit(r0);     // Catch: Throwable -> L11
        return;
    L8:
        this.b = true;     // Catch: Throwable -> L11
        this.e = r3;     // Catch: Throwable -> L11
        this.a.notifyAll();     // Catch: Throwable -> L11
        b();     // Catch: Throwable -> L11
        monitor-exit(r0);     // Catch: Throwable -> L11
    }

    public final void a(TResult r3) {
        Object r0 = this.a;
        monitor-enter(r0);
    L11:
        th = move-exception;
        throw th;
    L5:
        if (this.b == false) goto L8;
        monitor-exit(r0);     // Catch: Throwable -> L11
        return;
    L8:
        this.b = true;     // Catch: Throwable -> L11
        this.d = r3;     // Catch: Throwable -> L11
        this.a.notifyAll();     // Catch: Throwable -> L11
        b();     // Catch: Throwable -> L11
        monitor-exit(r0);     // Catch: Throwable -> L11
    }

    public final boolean a() {
        Object r0 = this.a;
        monitor-enter(r0);
    L12:
        th = move-exception;
        throw th;
    L5:
        if (this.b == true) goto L7;
        this.b = true;     // Catch: Throwable -> L12
        this.c = true;     // Catch: Throwable -> L12
        this.a.notifyAll();     // Catch: Throwable -> L12
        b();     // Catch: Throwable -> L12
        monitor-exit(r0);     // Catch: Throwable -> L12
        return true;
    L7:
        monitor-exit(r0);     // Catch: Throwable -> L12
        return false;
    }

    @Override // com.huawei.hmf.tasks.Task
    public final Task<TResult> addOnCanceledListener(Activity r3, OnCanceledListener r4) {
        b r0 = new b(TaskExecutors.uiThread(), r4);
        g.a(r3, r0);
        return a(r0);
    }

    @Override // com.huawei.hmf.tasks.Task
    public final Task<TResult> addOnCanceledListener(OnCanceledListener r2) {
        return addOnCanceledListener(TaskExecutors.uiThread(), r2);
    }

    @Override // com.huawei.hmf.tasks.Task
    public final Task<TResult> addOnCanceledListener(Executor r2, OnCanceledListener r3) {
        return a(new b(r2, r3));
    }

    @Override // com.huawei.hmf.tasks.Task
    public final Task<TResult> addOnCompleteListener(Activity r3, OnCompleteListener<TResult> r4) {
        d r0 = new d(TaskExecutors.uiThread(), r4);
        g.a(r3, r0);
        return a(r0);
    }

    @Override // com.huawei.hmf.tasks.Task
    public final Task<TResult> addOnCompleteListener(OnCompleteListener<TResult> r2) {
        return addOnCompleteListener(TaskExecutors.uiThread(), r2);
    }

    @Override // com.huawei.hmf.tasks.Task
    public final Task<TResult> addOnCompleteListener(Executor r2, OnCompleteListener<TResult> r3) {
        return a(new d(r2, r3));
    }

    @Override // com.huawei.hmf.tasks.Task
    public final Task<TResult> addOnFailureListener(Activity r3, OnFailureListener r4) {
        f r0 = new f(TaskExecutors.uiThread(), r4);
        g.a(r3, r0);
        return a(r0);
    }

    @Override // com.huawei.hmf.tasks.Task
    public final Task<TResult> addOnFailureListener(OnFailureListener r2) {
        return addOnFailureListener(TaskExecutors.uiThread(), r2);
    }

    @Override // com.huawei.hmf.tasks.Task
    public final Task<TResult> addOnFailureListener(Executor r2, OnFailureListener r3) {
        return a(new f(r2, r3));
    }

    @Override // com.huawei.hmf.tasks.Task
    public final Task<TResult> addOnSuccessListener(Activity r3, OnSuccessListener<TResult> r4) {
        h r0 = new h(TaskExecutors.uiThread(), r4);
        g.a(r3, r0);
        return a(r0);
    }

    @Override // com.huawei.hmf.tasks.Task
    public final Task<TResult> addOnSuccessListener(OnSuccessListener<TResult> r2) {
        return addOnSuccessListener(TaskExecutors.uiThread(), r2);
    }

    @Override // com.huawei.hmf.tasks.Task
    public final Task<TResult> addOnSuccessListener(Executor r2, OnSuccessListener<TResult> r3) {
        return a(new h(r2, r3));
    }

    @Override // com.huawei.hmf.tasks.Task
    public final <TContinuationResult> Task<TContinuationResult> continueWith(Continuation<TResult, TContinuationResult> r2) {
        return continueWith(TaskExecutors.uiThread(), r2);
    }

    @Override // com.huawei.hmf.tasks.Task
    public final <TContinuationResult> Task<TContinuationResult> continueWith(Executor r3, final Continuation<TResult, TContinuationResult> r4) {
        final i r0 = new i();
        addOnCompleteListener(r3, new AnonymousClass5(this, r0, r4));
        return r0;
    }

    @Override // com.huawei.hmf.tasks.Task
    public final <TContinuationResult> Task<TContinuationResult> continueWithTask(Continuation<TResult, Task<TContinuationResult>> r2) {
        return continueWithTask(TaskExecutors.uiThread(), r2);
    }

    @Override // com.huawei.hmf.tasks.Task
    public final <TContinuationResult> Task<TContinuationResult> continueWithTask(Executor r3, final Continuation<TResult, Task<TContinuationResult>> r4) {
        final i r0 = new i();
        addOnCompleteListener(r3, new AnonymousClass4(this, r4, r0));
        return r0;
    }

    @Override // com.huawei.hmf.tasks.Task
    public final Exception getException() {
        Object r0 = this.a;
        monitor-enter(r0);
        Exception r1 = this.e;     // Catch: Throwable -> L7
        monitor-exit(r0);     // Catch: Throwable -> L7
        return r1;
    L7:
        th = move-exception;
        throw th;
    }

    @Override // com.huawei.hmf.tasks.Task
    public final TResult getResult() {
        Object r0 = this.a;
        monitor-enter(r0);
    L11:
        th = move-exception;
        throw th;
    L5:
        if (this.e != null) goto L10;
        TResult r1 = this.d;     // Catch: Throwable -> L11
        monitor-exit(r0);     // Catch: Throwable -> L11
        return r1;
    L10:
        throw new RuntimeException(this.e);     // Catch: Throwable -> L11
    }

    @Override // com.huawei.hmf.tasks.Task
    public final <E extends Throwable> TResult getResultThrowException(Class<E> r3) throws Throwable {
        Object r0 = this.a;
        monitor-enter(r0);
        if (r3 == null) goto L11;
    L17:
        th = move-exception;
        throw th;
    L6:
        if (r3.isInstance(this.e) == false) goto L11;
        throw r3.cast(this.e);     // Catch: Throwable -> L17
    L11:
        if (this.e != null) goto L16;
        TResult r4 = this.d;     // Catch: Throwable -> L17
        monitor-exit(r0);     // Catch: Throwable -> L17
        return r4;
    L16:
        throw new RuntimeException(this.e);     // Catch: Throwable -> L17
    }

    @Override // com.huawei.hmf.tasks.Task
    public final boolean isCanceled() {
        return this.c;
    }

    @Override // com.huawei.hmf.tasks.Task
    public final boolean isComplete() {
        Object r0 = this.a;
        monitor-enter(r0);
        boolean r1 = this.b;     // Catch: Throwable -> L7
        monitor-exit(r0);     // Catch: Throwable -> L7
        return r1;
    L7:
        th = move-exception;
        throw th;
    }

    @Override // com.huawei.hmf.tasks.Task
    public final boolean isSuccessful() {
        Object r0 = this.a;
        monitor-enter(r0);
    L14:
        th = move-exception;
        throw th;
    L5:
        if (this.b == true) goto L7;
    L11:
        boolean r1 = false;
    L12:
        monitor-exit(r0);     // Catch: Throwable -> L14
        return r1;
    L7:
        if (isCanceled() == true) goto L11;
        if (this.e != null) goto L11;
        r1 = true;
        goto L12
    }

    @Override // com.huawei.hmf.tasks.Task
    public final <TContinuationResult> Task<TContinuationResult> onSuccessTask(SuccessContinuation<TResult, TContinuationResult> r2) {
        return onSuccessTask(TaskExecutors.uiThread(), r2);
    }

    @Override // com.huawei.hmf.tasks.Task
    public final <TContinuationResult> Task<TContinuationResult> onSuccessTask(Executor r3, final SuccessContinuation<TResult, TContinuationResult> r4) {
        final i r0 = new i();
        addOnSuccessListener(r3, new AnonymousClass1(this, r4, r0));
        addOnFailureListener(new AnonymousClass2(this, r0));
        addOnCanceledListener(new AnonymousClass3(this, r0));
        return r0;
    }
}
