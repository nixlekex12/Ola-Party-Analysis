package com.yy.pushsvc.executor;

import android.os.Handler;
import android.os.Looper;

/* JADX INFO: loaded from: classes10.dex */
public class DefaultMainExecutor implements IPushExecutor {
    private final Handler mHandler;

    public DefaultMainExecutor() {
        this.mHandler = new Handler(Looper.getMainLooper());
    }

    @Override // com.yy.pushsvc.executor.IPushExecutor
    public void cancel(Runnable r2) {
        this.mHandler.removeCallbacks(r2);
    }

    @Override // java.util.concurrent.Executor
    public void execute(Runnable r2) {
        this.mHandler.post(r2);
    }

    @Override // com.yy.pushsvc.executor.IPushExecutor
    public void execute(Runnable r2, long r3) {
        this.mHandler.postDelayed(r2, r3);
    }
}
