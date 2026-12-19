package com.huawei.hmf.tasks.a;

import com.huawei.hmf.tasks.OnCanceledListener;
import com.huawei.hmf.tasks.OnFailureListener;
import com.huawei.hmf.tasks.OnSuccessListener;
import java.util.concurrent.ExecutionException;

/* JADX INFO: loaded from: classes4.dex */
final class e<TResult> implements OnCanceledListener, OnFailureListener, OnSuccessListener<TResult> {
    private final Object a;
    private final int b;
    private final i<Void> c;
    private int d;
    private Exception e;
    private boolean f;

    e(int r2, i<Void> r3) {
        this.a = new Object();
        this.b = r2;
        this.c = r3;
    }

    private void a() {
        if (this.d >= this.b) goto L5;
        return;
    L5:
        if (this.e == null) goto L9;
        this.c.a(new ExecutionException("a task failed", this.e));
        return;
    L9:
        if (this.f == false) goto L12;
        this.c.a();
        return;
    L12:
        this.c.a(null);
    }

    @Override // com.huawei.hmf.tasks.OnCanceledListener
    public final void onCanceled() {
        Object r0 = this.a;
        monitor-enter(r0);
        this.d++;     // Catch: Throwable -> L7
        this.f = true;     // Catch: Throwable -> L7
        a();     // Catch: Throwable -> L7
        monitor-exit(r0);     // Catch: Throwable -> L7
        return;
    L7:
        th = move-exception;
        throw th;
    }

    @Override // com.huawei.hmf.tasks.OnFailureListener
    public final void onFailure(Exception r3) {
        Object r0 = this.a;
        monitor-enter(r0);
        this.d++;     // Catch: Throwable -> L7
        this.e = r3;     // Catch: Throwable -> L7
        a();     // Catch: Throwable -> L7
        monitor-exit(r0);     // Catch: Throwable -> L7
        return;
    L7:
        th = move-exception;
        throw th;
    }

    @Override // com.huawei.hmf.tasks.OnSuccessListener
    public final void onSuccess(TResult r2) {
        Object r3 = this.a;
        monitor-enter(r3);
        this.d++;     // Catch: Throwable -> L7
        a();     // Catch: Throwable -> L7
        monitor-exit(r3);     // Catch: Throwable -> L7
        return;
    L7:
        th = move-exception;
        throw th;
    }
}
