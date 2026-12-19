package com.huawei.hmf.tasks;

import com.huawei.hmf.tasks.a.i;

/* JADX INFO: loaded from: classes4.dex */
public class TaskCompletionSource<TResult> {
    private final i<TResult> task;

    public TaskCompletionSource() {
        this.task = new i();
    }

    public TaskCompletionSource(CancellationToken r2) {
        this.task = new i();
        r2.register(new AnonymousClass1(this));
    }

    static /* synthetic */ i access$000(TaskCompletionSource r0) {
        return r0.task;
    }

    public Task<TResult> getTask() {
        return this.task;
    }

    public void setException(Exception r2) {
        this.task.a(r2);
    }

    public void setResult(TResult r2) {
        this.task.a(r2);
    }
}
