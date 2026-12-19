package com.tradplus.ads.base.common;

/* JADX INFO: loaded from: classes4.dex */
public class IntervalLock {
    private boolean mIsLocked;
    private long mLockExpireMillis;
    private long mLockTime;

    public IntervalLock(long r3) {
        this.mIsLocked = false;
        this.mLockTime = 0;
        this.mLockExpireMillis = r3;
    }

    public synchronized boolean isLocked() {
        monitor-enter(this);
    L11:
        th = move-exception;
        throw th;
    L4:
        if (this.mLockTime > 0) goto L6;
    L8:
        boolean r0 = this.mIsLocked;     // Catch: Throwable -> L11
        monitor-exit(this);
        return r0;
    L6:
        if (System.currentTimeMillis() <= (this.mLockTime + this.mLockExpireMillis)) goto L8;
        this.mLockTime = 0;     // Catch: Throwable -> L11
        this.mIsLocked = false;     // Catch: Throwable -> L11
        goto L8
    }

    public synchronized void setExpireSecond(long r4) {
        monitor-enter(this);
        if (r4 <= 3600) goto L13;
        r4 = 3600;
    L13:
        this.mLockExpireMillis = r4 * 1000;     // Catch: Throwable -> L10
        monitor-exit(this);
        return;
    L10:
        th = move-exception;
        throw th;
    }

    public synchronized void tryLock() {
        monitor-enter(this);
    L8:
        th = move-exception;
        throw th;
    L4:
        if (this.mIsLocked == true) goto L6;
        this.mLockTime = System.currentTimeMillis();     // Catch: Throwable -> L8
        this.mIsLocked = true;     // Catch: Throwable -> L8
    L6:
        monitor-exit(this);
    }
}
