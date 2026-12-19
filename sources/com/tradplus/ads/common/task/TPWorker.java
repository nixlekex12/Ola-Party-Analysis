package com.tradplus.ads.common.task;

/* JADX INFO: loaded from: classes4.dex */
public abstract class TPWorker implements Runnable {
    protected boolean mRunning;
    protected int mType;
    private int mWorkID;
    protected WorkerListener mWorkerStatus;

    public TPWorker() {
        this.mRunning = true;
        this.mType = 1;
        this.mWorkID = 0;
    }

    public int getID() {
        return this.mWorkID;
    }

    @Override // java.lang.Runnable
    public void run() {
        WorkerListener r0 = this.mWorkerStatus;
        if (r0 == null) goto L5;
        r0.onWorkStart(this);
    L5:
        work();
        WorkerListener r1 = this.mWorkerStatus;
        if (r1 == null) goto L9;
        r1.onWorkFinished(this);
        return;
    }

    void setID(int r1) {
        this.mWorkID = r1;
    }

    public void setStatusListener(WorkerListener r1) {
        this.mWorkerStatus = r1;
    }

    public abstract void work();
}
