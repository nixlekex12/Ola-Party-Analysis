package com.tradplus.ads.base.common;

/* JADX INFO: loaded from: classes4.dex */
public class ValidBoolean {
    private boolean mResult;
    private long mStartTime;
    private long mValidTime;

    public ValidBoolean(long r3) {
        this.mResult = false;
        this.mStartTime = 0;
        this.mValidTime = r3;
    }

    public synchronized boolean checkResult() {
        monitor-enter(this);
    L16:
        th = move-exception;
        throw th;
    L5:
        if (this.mResult == true) goto L8;
        monitor-exit(this);
        return false;
    L8:
        if ((System.currentTimeMillis() - this.mStartTime) <= this.mValidTime) goto L14;
        monitor-exit(this);
        return false;
    L14:
        monitor-exit(this);
        return true;
    }

    public synchronized void setResult(boolean r3) {
        monitor-enter(this);
        if (r3 == true) goto L18;
    L10:
        if (r3 == false) goto L12;
        this.mStartTime = System.currentTimeMillis();     // Catch: Throwable -> L8
    L13:
        this.mResult = r3;     // Catch: Throwable -> L8
        monitor-exit(this);
        return;
    L8:
        th = move-exception;
        throw th;
    L12:
        this.mStartTime = 0;     // Catch: Throwable -> L8
        goto L13
    L18:
        if (this.mResult == false) goto L10;
        monitor-exit(this);
    }
}
