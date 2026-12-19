package com.yy.pushsvc.executor;

import android.os.Handler;
import com.yy.base.taskexecutor.hook.b;
import com.yy.base.taskexecutor.hook.f;

/* JADX INFO: loaded from: classes10.dex */
public class DefaultQueueExecutor implements IPushExecutor {
    private final Handler mHandler;

    public DefaultQueueExecutor(String r4) {
        b r0 = new b("HAGO_PUSH_queue_" + r4, "\u200bcom.yy.pushsvc.executor.DefaultQueueExecutor", "com.yy.pushsvc.executor.DefaultQueueExecutor#<init>");
        f.h(r0, "\u200bcom.yy.pushsvc.executor.DefaultQueueExecutor").start();
        this.mHandler = new Handler(r0.getLooper());
    }

    @Override // com.yy.pushsvc.executor.IPushExecutor
    public void cancel(Runnable r2) {
        if (r2 != null) goto L4;
        return;
    L4:
        this.mHandler.removeCallbacks(r2);
    }

    @Override // java.util.concurrent.Executor
    public void execute(Runnable r2) {
        if (r2 != null) goto L4;
        return;
    L4:
        this.mHandler.post(r2);
    }

    @Override // com.yy.pushsvc.executor.IPushExecutor
    public void execute(Runnable r2, long r3) {
        if (r2 != null) goto L4;
        return;
    L4:
        this.mHandler.postDelayed(r2, r3);
    }
}
