package com.huawei.hmf.tasks.a;

import com.huawei.hmf.tasks.ExecuteResult;
import com.huawei.hmf.tasks.OnCompleteListener;
import com.huawei.hmf.tasks.Task;
import java.util.concurrent.Executor;

/* JADX INFO: loaded from: classes4.dex */
public final class d<TResult> implements ExecuteResult<TResult> {
    Executor a;
    private OnCompleteListener<TResult> b;
    private final Object c;

    d(Executor r2, OnCompleteListener<TResult> r3) {
        this.c = new Object();
        this.b = r3;
        this.a = r2;
    }

    static /* synthetic */ Object a(d r0) {
        return r0.c;
    }

    static /* synthetic */ OnCompleteListener b(d r0) {
        return r0.b;
    }

    @Override // com.huawei.hmf.tasks.ExecuteResult
    public final void cancel() {
        Object r0 = this.c;
        monitor-enter(r0);
        this.b = null;     // Catch: Throwable -> L8
        monitor-exit(r0);     // Catch: Throwable -> L8
        return;
    L8:
        th = move-exception;
        throw th;
    }

    @Override // com.huawei.hmf.tasks.ExecuteResult
    public final void onComplete(final Task<TResult> r3) {
        this.a.execute(new AnonymousClass1(this, r3));
    }
}
