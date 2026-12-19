package com.huawei.hmf.tasks.a;

import com.huawei.hmf.tasks.ExecuteResult;
import com.huawei.hmf.tasks.OnCanceledListener;
import com.huawei.hmf.tasks.Task;
import java.util.concurrent.Executor;

/* JADX INFO: loaded from: classes4.dex */
public final class b<TResult> implements ExecuteResult<TResult> {
    private OnCanceledListener a;
    private Executor b;
    private final Object c;

    b(Executor r2, OnCanceledListener r3) {
        this.c = new Object();
        this.a = r3;
        this.b = r2;
    }

    static /* synthetic */ Object a(b r0) {
        return r0.c;
    }

    static /* synthetic */ OnCanceledListener b(b r0) {
        return r0.a;
    }

    @Override // com.huawei.hmf.tasks.ExecuteResult
    public final void cancel() {
        Object r0 = this.c;
        monitor-enter(r0);
        this.a = null;     // Catch: Throwable -> L8
        monitor-exit(r0);     // Catch: Throwable -> L8
        return;
    L8:
        th = move-exception;
        throw th;
    }

    @Override // com.huawei.hmf.tasks.ExecuteResult
    public final void onComplete(Task<TResult> r2) {
        if (r2.isCanceled() == false) goto L6;
        this.b.execute(new AnonymousClass1(this));
        return;
    }
}
