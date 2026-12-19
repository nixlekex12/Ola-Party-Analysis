package com.yy.pushsvc.executor;

import com.yy.pushsvc.util.PushLog;

/* JADX INFO: loaded from: classes10.dex */
public class SafeRunnable implements Runnable {
    private final Runnable mFinalRun;

    public SafeRunnable(Runnable r1) {
        this.mFinalRun = r1;
    }

    @Override // java.lang.Runnable
    public void run() {
        Runnable r0 = this.mFinalRun;     // Catch: Exception -> L6
        if (r0 == null) goto L11;
        r0.run();     // Catch: Exception -> L6
        return;
    L11:
        return;
    L6:
        e = move-exception;
        PushLog.inst().e("", "run fail", e);
    }
}
