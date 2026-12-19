package com.huawei.hmf.tasks.a;

import com.huawei.hmf.tasks.ExecuteResult;
import com.huawei.hmf.tasks.OnSuccessListener;
import com.huawei.hmf.tasks.Task;
import java.util.concurrent.Executor;

/* JADX INFO: loaded from: classes4.dex */
public final class h<TResult> implements ExecuteResult<TResult> {
    private OnSuccessListener<TResult> a;
    private Executor b;
    private final Object c;

    h(Executor r2, OnSuccessListener<TResult> r3) {
        this.c = new Object();
        this.a = r3;
        this.b = r2;
    }

    static /* synthetic */ Object a(h r0) {
        return r0.c;
    }

    static /* synthetic */ OnSuccessListener b(h r0) {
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
        if (r3.isSuccessful() == true) goto L5;
        return;
    L5:
        if (r3.isCanceled() == true) goto L9;
        this.b.execute(new AnonymousClass1(this, r3));
        return;
    }
}
