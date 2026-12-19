package com.tp.adx.sdk.common.task;

import com.tp.adx.common.z;

/* JADX INFO: loaded from: classes4.dex */
public abstract class InnerWorker implements Runnable {
    public int a;
    public boolean mRunning;
    public int mType;
    public z mWorkerStatus;

    public InnerWorker() {
        this.mRunning = true;
        this.mType = 1;
        this.a = 0;
    }

    public int getID() {
        return this.a;
    }

    @Override // java.lang.Runnable
    public void run() {
        z r0 = this.mWorkerStatus;
        if (r0 == null) goto L5;
        r0.b(this);
    L5:
        work();
        z r1 = this.mWorkerStatus;
        if (r1 == null) goto L9;
        r1.a(this);
        return;
    }

    public void setStatusListener(z r1) {
        this.mWorkerStatus = r1;
    }

    public abstract void work();
}
