package com.huawei.hmf.tasks.a;

import com.huawei.hmf.tasks.ExecuteResult;
import com.huawei.hmf.tasks.OnFailureListener;
import com.huawei.hmf.tasks.Task;
import java.util.concurrent.Executor;

/* JADX INFO: loaded from: classes4.dex */
public final class f<TResult> implements ExecuteResult<TResult> {
    private OnFailureListener a;
    private Executor b;
    private final Object c;

    f(Executor r2, OnFailureListener r3) {
        this.c = new Object();
        this.a = r3;
        this.b = r2;
    }

    static /* synthetic */ Object a(f r0) {
        return r0.c;
    }

    static /* synthetic */ OnFailureListener b(f r0) {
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
    public final void onComplete(final Task<TResult> r3) {
        if (r3.isSuccessful() == false) goto L5;
        return;
    L5:
        if (r3.isCanceled() == true) goto L9;
        this.b.execute(new AnonymousClass1(this, r3));
        return;
    }
}
